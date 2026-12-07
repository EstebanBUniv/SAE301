package source.ihm.panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.Label;
import java.awt.event.ActionEvent;


public class PanelStyle extends JPanel implements ActionListener
{

	public PanelStyle()
	{
		this.setLayout(new BorderLayout());


		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/


		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(new Label("PanelStyle"));

        this.setVisible(true);
	}
    public void actionPerformed(ActionEvent e) {
        // Code à exécuter lorsque l'événement se produit
    }
}
