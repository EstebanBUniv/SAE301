// Frame principale


import java.awt.BorderLayout;
import javax.swing.*;

import panel.PanelDiagramme;


public class FramePrincipale extends JFrame
{

	private PanelDiagramme panelDiagramme;

	public FramePrincipale()
	{

		this.setLayout(new BorderLayout());


		this.setTitle("Générateur de diagrammes de classes UML");
		this.setSize(1250, 750);


		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelDiagramme = new PanelDiagramme();

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(this.panelDiagramme);

		this.setVisible(true);
	}

	public static void main(String[] args) {
		new FramePrincipale();
	}
}
