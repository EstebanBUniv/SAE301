package source.ihm.panel;

import javax.swing.*;

import source.Controleur;
import source.ihm.panel.edition.PanelAttribut;
import source.ihm.panel.edition.PanelClasse;
import source.ihm.panel.edition.PanelMethode;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;


public class PanelModif extends JPanel implements ActionListener
{
	private PanelClasse     panelClasse;
	private PanelAttribut   panelAttribut;
	private PanelMethode    panelMethode;

	private Controleur ctrl;

	public PanelModif(Controleur ctrl)
	{

		this.setLayout(new GridLayout(3, 1));

		this.ctrl = ctrl;

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelClasse     = new PanelClasse(this.ctrl);
		this.panelAttribut   = new PanelAttribut(this.ctrl);
		this.panelMethode    = new PanelMethode(this.ctrl);

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(this.panelClasse);
		this.add(this.panelAttribut);
		this.add(this.panelMethode);


		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.setVisible(true);
		this.deselectionner();
	}

	public void actionPerformed( ActionEvent e )
	{

	}

	public void setText(int indiceClasseSelectionne)
	{
		this.panelClasse.setText(indiceClasseSelectionne);
		this.panelMethode.setText(indiceClasseSelectionne);
		this.panelAttribut.setText(indiceClasseSelectionne);

		boolean selection = indiceClasseSelectionne >= 0;
		this.setPanelEnabled(this.panelAttribut, selection);
		this.setPanelEnabled(this.panelMethode, selection);
		this.revalidate();
		this.repaint();
	}

	public void deselectionner()
	{
		this.setText(-1);
	}

	private void setPanelEnabled(Container conteneur, boolean actif)
	{
		conteneur.setEnabled(actif);
		for (Component composant : conteneur.getComponents())
		{
			composant.setEnabled(actif);
			if (composant instanceof Container)
				this.setPanelEnabled((Container) composant, actif);
		}
	}
}
