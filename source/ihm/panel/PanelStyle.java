package source.ihm.panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.Label;
import java.awt.event.ActionEvent;


public class PanelStyle extends JPanel implements ActionListener
{
	private JButton    btnGras;
	private JButton    btnSouligner;
	private JButton    btnItalique;
	private JTextField txtTaille;
	private JButton    btnRetour;
	private JButton    btnRetourner;

	public PanelStyle()
	{
		/*
		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		/*this.btnGras      = new JButton("G");
		this.btnSouligner = new JButton("S");
		this.btnItalique  = new JButton("I");
		this.txtTaille    = new JTextField(5);
		this.btnRetour    = new JButton("Retour");      //TODO Mettre des icones de flèche pour les boutons retour et retourner
		this.btnRetourner = new JButton("Retourner"); */


		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		/*this.add(this.btnGras);
		this.add(this.btnSouligner);
		this.add(this.btnItalique);
		this.add(new Label("Taille :"));
		this.add(this.txtTaille);
		this.add(this.btnRetour);
		this.add(this.btnRetourner); */

        this.setVisible(true);
	}
    public void actionPerformed(ActionEvent e)
	{
		/*if ( e.getSource() == this.btnGras )
		{
			// Code à exécuter lorsque le bouton "G" est cliqué
		}
		if ( e.getSource() == this.btnSouligner )
		{
			// Code à exécuter lorsque le bouton "S" est cliqué
		}
		if ( e.getSource() == this.btnItalique )
		{
			// Code à exécuter lorsque le bouton "I" est cliqué
		}
		if ( e.getSource() == this.btnRetour )
		{
			// Code à exécuter lorsque le bouton "Retour" est cliqué
		}
		if ( e.getSource() == this.btnRetourner )
		{
			// Code à exécuter lorsque le bouton "Retourner" est cliqué
		}
		if ( e.getSource() == this.txtTaille )
		{
			// Code à exécuter lorsque le champ de texte "Taille" est modifié
		} */
	}
}
