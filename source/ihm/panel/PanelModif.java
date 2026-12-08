package source.ihm.panel;

import javax.swing.*;

import source.Controleur;
import source.ihm.panel.edition.PanelAttribut;
import source.ihm.panel.edition.PanelClasse;
import source.ihm.panel.edition.PanelMethode;
import source.ihm.panel.edition.PanelStereotype;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.GridLayout;


public class PanelModif extends JPanel implements ActionListener
{
	private PanelClasse     panelClasse;
	private PanelAttribut   panelAttribut;
	private PanelMethode    panelMethode;
	private PanelStereotype panelStereotype;

	private Controleur ctrl;

	public PanelModif(Controleur ctrl)
	{

		this.setLayout(new GridLayout(4, 1));

		this.ctrl = ctrl;

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelClasse     = new PanelClasse(this.ctrl);
		this.panelAttribut   = new PanelAttribut(this.ctrl);
		this.panelMethode    = new PanelMethode(this.ctrl);
		this.panelStereotype = new PanelStereotype();

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(this.panelClasse);
		this.add(this.panelAttribut);
		this.add(this.panelMethode);
		this.add(this.panelStereotype);


		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.setVisible(true);
	}

	public void actionPerformed( ActionEvent e )
	{

	}

	public void setText(int indiceClasseSelectionne)
	{
		this.panelClasse.setText(indiceClasseSelectionne);
		this.panelMethode.setText(indiceClasseSelectionne);
		this.panelAttribut.setText(indiceClasseSelectionne);
	}
}
