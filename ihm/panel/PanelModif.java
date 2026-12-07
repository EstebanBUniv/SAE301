package panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.Label;
import java.awt.event.ActionEvent;


public class PanelModif extends JPanel implements ActionListener
{
	public PanelModif()
	{




		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/


		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(new Label("PanelModif"));

		this.setVisible(true);
	}

	public void actionPerformed( ActionEvent e )
	{

	}
}
