package source.ihm;

import source.Controleur;
import source.ihm.panel.*;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.Point;
import java.io.File;

import java.awt.image.BufferedImage;

import javax.swing.*;

public class FramePrincipale extends JFrame implements MouseWheelListener
{
	private Controleur ctrl;

	private PanelDiagramme panelDiagramme;
	private PanelInfos     panelInfos;
	private PanelModif     panelModif;
	private PanelXML       panelXML;

	private JSplitPane splitGauche;
	private JSplitPane splitDroite;

	private ToolBar     toolBar;
	private JScrollPane scroll;

	private static final double PIXELS_MAX = 200_000_000;

	public FramePrincipale(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new BorderLayout());

		this.setTitle("Générateur de diagrammes de classes UML");
		this.setSize(1250, 750);

		this.setLocationRelativeTo(null);

		this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		this.addWindowListener(new java.awt.event.WindowAdapter()
		{
			public void windowClosing(java.awt.event.WindowEvent e)
			{
				if (toolBar.confirmerAbandon()) System.exit(0);
			}
		});

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelDiagramme = new PanelDiagramme(this.ctrl, this);
		this.scroll         = new JScrollPane(this.panelDiagramme);
		this.panelInfos     = new PanelInfos(this);

		this.panelModif = new PanelModif(this.ctrl);
		this.panelXML   = new PanelXML(this, this.ctrl);

		this.toolBar = new ToolBar(this.ctrl, this);

		this.splitGauche = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, this.panelXML, this.scroll);
		this.splitDroite = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, this.splitGauche, this.panelModif);

		this.splitGauche.setContinuousLayout(true);
		this.splitDroite.setContinuousLayout(true);

		this.splitGauche.setResizeWeight(0.0);
		this.splitDroite.setResizeWeight(1.0);

		this.panelXML  .setMinimumSize(new Dimension(40, 0));
		this.scroll    .setMinimumSize(new Dimension(200, 0));
		this.panelModif.setMinimumSize(new Dimension(150, 0));

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.setJMenuBar(this.toolBar);

		this.add(this.splitDroite, BorderLayout.CENTER);
		this.add(this.panelInfos , BorderLayout.SOUTH );

		this.panelModif.setVisible(false);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.scroll.setWheelScrollingEnabled(false);
		this.scroll.addMouseWheelListener(this);

		this.setVisible(true);
		this.splitDroite.setDividerLocation(
			this.splitDroite.getWidth() - this.panelModif.getPreferredSize().width
		);
		this.majTitre();
	}

	public void mouseWheelMoved(MouseWheelEvent e)
	{
		this.modifierZoom(-10 * e.getWheelRotation());
		e.consume();
	}

	/*-------------------------*/
	/* Sélection               */
	/*-------------------------*/

	public void setInfoClasse(int indice)
	{
		boolean selection = indice >= 0 && indice < this.ctrl.getNbClasses();

		if (selection)
		{

			this.panelInfos.setCoord(this.ctrl.getPosXClasse(indice), this.ctrl.getPosYClasse(indice));

			this.panelModif.setText(indice);
			this.montrerMembre(0, -1); /* nouvelle classe : aucun membre surligné */
		}

		if (selection && !this.panelModif.isVisible())
		{
			this.panelModif.setVisible(true);
			this.splitDroite.setDividerLocation(this.splitDroite.getWidth() - this.panelModif.getPreferredSize().width);
		}
		else if (!selection)
		{
			this.panelModif.deselectionner();
			this.panelInfos.setCoord(0, 0);
			this.panelModif.setVisible(false);
		}

		this.majIhm();
	}

	public void majCoordClasse(int indice)
	{
		if (indice < 0 || indice >= this.ctrl.getNbClasses()) return;

		this.panelInfos.setCoord(this.ctrl.getPosXClasse(indice), this.ctrl.getPosYClasse(indice));
	}

	/*-------------------------*/
	/* Zoom                    */
	/*-------------------------*/

	public void setZoom(int zoom)
	{
		this.panelDiagramme.setZoom(zoom);
	}

	public void setVisibiliteModif(boolean value)
	{
		this.panelModif.setVisible(value);
	}

	public void modifierZoom(int valeur)
	{
		this.panelInfos.modifierZoom(valeur);
	}

	/*-------------------------*/
	/* Divers                  */
	/*-------------------------*/

	public void majIhm()
	{
		this.panelXML.rafraichir();
		this.panelInfos.activerCoord (this.getIndiceSelectionne() != -1);
		this.panelInfos.setNbClasses (this.ctrl.getNbClasses ());
		this.panelInfos.setNbMethodes(this.ctrl.getNbMethodes());
		this.majTitre();
		this.revalidate();
		this.repaint();
	}

	public void majTitre()
	{
		String chemin = this.getFichier();
		String nomFichier = chemin == null ? "Nouveau diagramme" : new File(chemin).getName();
		String modifie = this.ctrl.getEstModifie() ? " *" : "";
		this.setTitle("Générateur de diagrammes de classes UML — " + nomFichier + modifie);
	}

	public void basculerVueXML()
	{
		this.panelXML.basculerVueXML();
	}

	public int getClasseSelectionnee()
	{
		return this.panelDiagramme.getIndiceSelectionne();
	}

	public void selectionnerClasse(int indice)
	{
		if (indice < 0 || indice >= this.ctrl.getNbClasses()) return;

		this.panelDiagramme.setIndiceSelectionne(indice);
		this.setInfoClasse(indice);

		int zoom = this.panelDiagramme.getZoom();
		int x = this.ctrl.getPosXClasse(indice) * zoom / 100;
		int y = this.ctrl.getPosYClasse(indice) * zoom / 100;
		Rectangle zoneClasse = new Rectangle(x, y,
			Math.max(1, this.panelDiagramme.getLargeurClasse(indice) * zoom / 100),
			Math.max(1, this.panelDiagramme.getHauteurClasse(indice) * zoom / 100));
		/* La vue doit déjà contenir la classe pour pouvoir défiler jusqu'à elle */
		Rectangle vue = new Rectangle(this.panelDiagramme.getPreferredSize());
		this.panelDiagramme.setPreferredSize(vue.union(zoneClasse).getSize());
		this.panelDiagramme.revalidate();
		this.validate();
		this.panelDiagramme.scrollRectToVisible(zoneClasse);
	}

	public void deselectionnerClasse()
	{
		this.panelDiagramme.setIndiceSelectionne(-1);
		this.setInfoClasse(-1);
	}

	public String getFichier()
	{
		if (this.toolBar != null)
			return this.toolBar.getFichier();
		return null;
	}

	public void positionnerAutomatiquement()
	{
		Cursor curseurPrecedent = this.getCursor();
		this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
		try
		{
			this.ctrl.positionnerSansCroisement(this.panelDiagramme.getLargeurMax() + 80,
			                                    this.panelDiagramme.getHauteurMax() + 80);
			this.majCoordClasse(this.getIndiceSelectionne());
		}
		finally
		{
			this.setCursor(curseurPrecedent);
		}
	}

	public void majTaillePanelXML()
	{
		this.splitGauche.setDividerLocation(this.panelXML.getPreferredSize().width);
	}

	public int getIndiceSelectionne()
	{
		return this.panelDiagramme.getIndiceSelectionne();
	}

	public void deplacerClasse(int x, int y)
	{
		int indice = this.panelDiagramme.getIndiceSelectionne();
		if (indice == -1) return;

		this.ctrl.deplacerClasse(indice, x, y);
		this.majCoordClasse(indice);
		this.ctrl.sauvegarde();
	}

	/* Exporte le diagramme entier en PDF.                                */
	/* L'IHM dessine l'image, le contrôleur la fait écrire par le métier. */
	public String exporterPDF(String nomFichier)
	{
		int[] taille = this.panelDiagramme.getTailleDiagramme();
		// 4 fois plus fin que l'écran (288 points par pouce), moins si le diagramme est immense
		double echelle = Math.min(4, Math.sqrt(PIXELS_MAX / ((double) taille[0] * taille[1])));
		int    largeur = (int) (taille[0] * echelle);
		int    hauteur = (int) (taille[1] * echelle);

		return this.ctrl.exporterPDF(nomFichier, largeur, hauteur, taille[0], taille[1],
				                     (y, h) -> this.panelDiagramme.genererBande(y, largeur, h, echelle));
	}

	public void reinitialiserVue()
	{
		this.panelDiagramme.reinitialiserTailles();
		this.panelXML.recharger();
		this.scroll.getViewport().setViewPosition(new Point(0, 0));
	}

	public int getLargeurMax() { return this.panelDiagramme.getLargeurMax(); }
	public int getHauteurMax() { return this.panelDiagramme.getHauteurMax(); }

	public boolean aUnBrouillon() { return this.panelXML.aUnBrouillon(); }
	
	public int getRelationSelectionnee()
	{
		return this.panelDiagramme.getRelationSelectionnee();
	}
	
	public void supprimerTaille(int indice)
	{
		this.panelDiagramme.supprimerTaille(indice);
	}

	public void selectionnerRelation(int numRel)
	{
		this.setInfoClasse(this.ctrl.getIndiceClasseMereRelation(numRel));
		this.panelModif.selectionnerRelation(numRel);
	}

	public void supprimerClasse()
	{
		int numRel = this.panelDiagramme.getRelationSelectionnee();

		if (numRel == -1)
		{
			this.panelModif.supprimerClasse();
			return;
		}

		this.deselectionnerClasse();
		this.ctrl.supprimerRelation(numRel);
	}

	public void montrerMembre(int type, int num)
	{
		this.panelDiagramme.montrerMembre(type, num);
	}

	public void selectionnerMembre(int type, int num)
	{
		this.panelModif.selectionnerMembre(type, num);
	}

	public void majZoom(int zoom)
	{
		this.panelInfos.setZoom(zoom);
	}
}
