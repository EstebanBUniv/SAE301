package source.ihm.panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.*;


public class PanelDiagramme extends JPanel implements ActionListener
{
	public PanelDiagramme()
	{
		this.setBackground( Color.WHITE );
		this.setPreferredSize( new Dimension( 1500, 1000 ) );


		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/
		
		

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(new Label("PanelDiagramme"));

		this.setVisible(true);
		
		
	}
	
	protected void paintComponent( Graphics g )
		{
			super.paintComponent( g );
			Graphics2D g2 = (Graphics2D) g;

			// test : un rectangle avec un texte
			g2.drawRect( 50, 50, 150, 100 );
			g2.drawString( "Test", 60, 70 );
		}

	public void actionPerformed( ActionEvent e )
	{

	}
}
