package source.ihm;

import source.Controleur;
import source.ihm.panel.*;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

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

	public FramePrincipale(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new BorderLayout());

		this.setTitle("Générateur de diagrammes de classes UML");
		this.setSize(1250, 750);

		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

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
			int nbMethodes=0;
			int nbClasses = this.ctrl.getNbClasses();

			this.panelInfos.setCoord(this.ctrl.getPosXClasse(indice), this.ctrl.getPosYClasse(indice));

			this.panelInfos.setNbClasses(nbClasses);
			for ( int i = 0; i < nbClasses; i++)
			{
				nbMethodes += this.ctrl.getNbMethodesClasse(i);
			}

			this.panelInfos.setNbMethodes(nbMethodes);
			this.panelModif.setText(indice);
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
			this.panelInfos.setNbClasses(this.ctrl.getNbClasses());
			int nbMethodes = 0;
			for (int i = 0; i < this.ctrl.getNbClasses(); i++)
				nbMethodes += this.ctrl.getNbMethodesClasse(i);
			this.panelInfos.setNbMethodes(nbMethodes);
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
		this.revalidate();
		this.repaint();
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
		this.ctrl.positionnerSansCroisement(this.panelDiagramme.getLargeurMax() + 80,
		                                    this.panelDiagramme.getHauteurMax() + 80);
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
		this.majIhm();
	}

	/* Exporte le diagramme entier en PDF.                                */
	/* L'IHM dessine l'image, le contrôleur la fait écrire par le métier. */
	public String exporterPDF(String nomFichier)
	{
		int[] taille = this.panelDiagramme.getTailleDiagramme();

		// Image deux fois plus fine pour un PDF net, sauf pour un très grand diagramme
		int echelle = (taille[0] * taille[1] <= 4_000_000) ? 2 : 1;

		BufferedImage image   = this.panelDiagramme.genererImage(echelle);
		int           largeur = image.getWidth();
		int           hauteur = image.getHeight();
		int[]         pixels  = image.getRGB(0, 0, largeur, hauteur, null, 0, largeur);

		return this.ctrl.exporterPDF(nomFichier, largeur, hauteur, pixels, taille[0], taille[1]);
	}
	
	public void reinitialiserTailles()
	{
		this.panelDiagramme.reinitialiserTailles();
	}
	
	public void selectionnerRelation(int numRel)
	{
		int mere  = this.ctrl.getIndiceClasseMereRelation (numRel);
		int fille = this.ctrl.getIndiceClasseFilleRelation(numRel);

		if (this.ctrl.getTypeRel(numRel).equals("association"))
		{
			this.setInfoClasse(mere);
			this.panelModif.selectionnerRelation(this.ctrl.getNomClasse(fille));
		}
		else
		{
			this.setInfoClasse(fille);
			this.panelModif.selectionnerRelation(this.ctrl.getNomClasse(mere));
		}
	}
	
	public void supprimerClasse()
	{
		if (this.panelModif != null)
			this.panelModif.supprimerClasse();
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
