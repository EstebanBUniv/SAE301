package source.ihm.panel;

import source.Controleur;
import source.metier.classe.*;
import java.util.*;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.*;


public class PanelDiagramme extends JPanel implements ActionListener
{
	private ArrayList<Classe> tabClasse;


	public PanelDiagramme(ArrayList<Classe> tabClasse)
	{
		this.tabClasse = tabClasse;
		this.setBackground( Color.WHITE );
		this.setPreferredSize( new Dimension( 1500, 1000 ) );


		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/
		
		

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/


		this.setVisible(true);
		
		
	}
	
	protected void paintComponent( Graphics g )
	{
		super.paintComponent( g );
		Graphics2D g2 = (Graphics2D) g;
		int cpt = 0;

		for ( Classe c : this.tabClasse )
		{
			g2.drawRect( c.getPosX(), c.getPosY(), 250, 100 + 10 * c.getNbAttributs());
			g2.drawLine( c.getPosX(), c.getPosY() + 20,c.getPosX()+ 250, c.getPosY() + 20);
			g2.drawString( c.getNom(), c.getPosX() + 10, c.getPosY() + 15 );
			ArrayList<Attribut> tabAtribut = c.getAttributs();
			for(Attribut a : tabAtribut)
			{
				g2.drawString( a.toString(), c.getPosX() + 20, c.getPosY() + 30 + cpt );
				cpt += 20;
			}
			cpt = 0;
		}
	}

	public void actionPerformed( ActionEvent e )
	{

	}
}
