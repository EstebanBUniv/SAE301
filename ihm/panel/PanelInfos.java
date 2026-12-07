package panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.Label;
import java.awt.event.ActionEvent;


public class PanelInfos extends JPanel implements ActionListener
{
	public PanelInfos()
	{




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
