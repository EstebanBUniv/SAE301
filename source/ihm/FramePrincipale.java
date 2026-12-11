package source.ihm;

import source.Controleur;
import source.ihm.panel.*;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

import org.apache.pdfbox.pdmodel.graphics.image.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.swing.*;

public class FramePrincipale extends JFrame implements MouseWheelListener
{
	private Controleur ctrl;

	private PanelDiagramme panelDiagramme;
	private PanelInfos     panelInfos;
	private PanelModif     panelModif;
	private PanelStyle     panelStyle;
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
		this.panelStyle = new PanelStyle();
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
		this.add(this.panelStyle , BorderLayout.NORTH );

		this.panelModif.setVisible(false);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.scroll.setWheelScrollingEnabled(false);
		this.scroll.addMouseWheelListener(this);

		this.setVisible(true);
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
	
	public void exporterPDF(String chemin)
	{
		BufferedImage img = this.panelDiagramme.creerImage();

		try (PDDocument doc = new PDDocument())
		{
			PDPage page = new PDPage(new PDRectangle(img.getWidth(), img.getHeight()));
			doc.addPage(page);

			PDImageXObject image = LosslessFactory.createFromImage(doc, img);
			try (PDPageContentStream contenu = new PDPageContentStream(doc, page))
			{
				contenu.drawImage(image, 0, 0);
			}

			doc.save(new File(chemin));
		}
		catch (IOException e)
		{
			JOptionPane.showMessageDialog(this, "Erreur lors de l'export PDF : " + e.getMessage());
		}
	}
}
