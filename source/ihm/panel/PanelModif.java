package source.ihm.panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.GridLayout;


public class PanelModif extends JPanel implements ActionListener
{
	private PanelClasse     panelClasse;
	private PanelAttribut   panelAttribut;
	private PanelMethode    panelMethode;
	private PanelStereotype panelStereotype;

	public PanelModif()
	{

		this.setLayout(new GridLayout(4, 1));


		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelClasse     = new PanelClasse();
		this.panelAttribut   = new PanelAttribut();
		this.panelMethode    = new PanelMethode();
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
}
