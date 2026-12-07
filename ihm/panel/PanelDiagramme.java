package panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.Label;
import java.awt.event.ActionEvent;


public class PanelDiagramme extends JPanel implements ActionListener
{
	public PanelDiagramme()
	{




		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/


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
