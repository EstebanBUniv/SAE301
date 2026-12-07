package panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.Label;
import java.awt.event.ActionEvent;


public class PanelXML extends JPanel implements ActionListener
{

	public PanelXML()
	{




		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/


		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(new Label("PanelXML"));

		this.setVisible(true);
	}
    public void actionPerformed(ActionEvent e) {
        // Code à exécuter lorsque l'événement se produit
    }
}
