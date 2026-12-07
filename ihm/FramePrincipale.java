// Frame principale


import java.awt.BorderLayout;
import javax.swing.*;

import panel.*;


public class FramePrincipale extends JFrame
{

	private PanelDiagramme panelDiagramme;
	private PanelInfos     panelInfos;
	private PanelModif     panelModif;
	private PanelStyle     panelStyle;
	private PanelXML       panelXML;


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
		this.panelInfos     = new PanelInfos();
		this.panelModif     = new PanelModif();
		this.panelStyle     = new PanelStyle();
		this.panelXML       = new PanelXML();

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(this.panelDiagramme, BorderLayout.CENTER);
		this.add(this.panelInfos    , BorderLayout.SOUTH );
		this.add(this.panelModif    , BorderLayout.EAST  );
		this.add(this.panelStyle    , BorderLayout.NORTH );
		this.add(this.panelXML      , BorderLayout.WEST  );

		this.setVisible(true);
	}

	public static void main(String[] args) {
		new FramePrincipale();
	}
}
