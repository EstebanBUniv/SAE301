package source.ihm.panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.Label;
import java.awt.event.ActionEvent;


public class PanelInfos extends JPanel implements ActionListener
{
	public PanelInfos()
	{
		this.setLayout(new BorderLayout());



		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/


		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(new Label("PanelInfos"));

		this.setVisible(true);
	}

	public void actionPerformed( ActionEvent e )
	{

	}
}
