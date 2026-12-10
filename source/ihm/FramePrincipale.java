package source.ihm;

import source.Controleur;
import source.ihm.panel.*;

import java.awt.BorderLayout;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import javax.swing.*;

public class FramePrincipale extends JFrame implements MouseWheelListener
{
	private Controleur ctrl;

	private PanelDiagramme panelDiagramme;
	private PanelInfos     panelInfos;
	private PanelModif     panelModif;
	private PanelStyle     panelStyle;
	private PanelXML       panelXML;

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
		this.panelXML   = new PanelXML(this,this.ctrl);

		this.toolBar = new ToolBar(this.ctrl, this);

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.setJMenuBar(this.toolBar);

		this.add(this.scroll     , BorderLayout.CENTER);
		this.add(this.panelInfos , BorderLayout.SOUTH );
		this.add(this.panelModif , BorderLayout.EAST  );
		this.panelModif.setVisible(false);

		this.add(this.panelStyle , BorderLayout.NORTH );
		this.add(this.panelXML   , BorderLayout.WEST  );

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

	public void setInfoClasse(int indice)
	{
		boolean selection = indice >= 0 && indice < this.ctrl.getNbClasses();

		if (selection)
		{
			this.panelInfos.setCoord(this.ctrl.getPosXClasse(indice), this.ctrl.getPosYClasse(indice));
			this.panelModif.setText(indice);
		}

		this.panelModif.setVisible(selection);
		this.majIhm();
	}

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
		this.panelDiagramme.setIndiceSelectionne(indice);
		this.setInfoClasse(indice);
	}

	public String getFichier()
	{
		if (this.toolBar != null)
			return this.toolBar.getFichier();
		return null;
	}
}
