package source.ihm.panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.Label;
import java.awt.event.ActionEvent;


public class PanelDiagramme extends JPanel implements ActionListener
{
	public PanelDiagramme()
	{
		this.setLayout(new BorderLayout());



		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/
//Test

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(new Label("PanelDiagramme"));

		this.setVisible(true);
	}

	public void actionPerformed( ActionEvent e )
	{

	}
}
