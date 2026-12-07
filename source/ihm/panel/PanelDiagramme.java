package source.ihm.panel;

import source.Controleur;
import source.metier.classe.*;
import java.util.*;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.awt.event.ActionEvent;
import java.awt.*;


public class PanelDiagramme extends JPanel implements ActionListener
{
	private Controleur ctrl;
	private ArrayList<Classe> tabClasse;

	private int zoom = 100;

	public PanelDiagramme(Controleur ctrl)
	{
		this.ctrl = ctrl;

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
		Graphics2D g2 = (Graphics2D) g.create();
		g2.scale(this.zoom / 100.0, this.zoom / 100.0);
		int cpt = 0;

		if (this.tabClasse != null)
		{
			for ( Classe c : this.tabClasse )
			{
				cpt = 0;
				g2.drawRect( c.getPosX(), c.getPosY(), 250, 100 + 15 * (c.getNbAttributs() + c.getNbMethodes()));
				g2.drawLine( c.getPosX(), c.getPosY() + 20,c.getPosX()+ 250, c.getPosY() + 20);
				g2.drawString( c.getNom(), c.getPosX() + 10, c.getPosY() + 15 );
				ArrayList<Attribut> tabAtribut = c.getAttributs();
				for(Attribut a : tabAtribut)
				{
					g2.drawString( a.toString(), c.getPosX() + 10, c.getPosY() + 30 + cpt );
					cpt += 20;
				}
				cpt+= 20;
				g2.drawLine( c.getPosX(), c.getPosY() + cpt,c.getPosX()+ 250, c.getPosY() + cpt);

				ArrayList<Methode> tabMethode = c.getMethodes();
				for (Methode m : tabMethode)
				{
					g2.drawString( m.toString(), c.getPosX() + 10, c.getPosY() + 30 + cpt );
					cpt += 20;
				}
			}
		}
	}

	public void actionPerformed( ActionEvent e )
	{

	}

	public void setFile(String nom)
	{
		this.tabClasse = this.ctrl.getClasse(nom);
		this.repaint();
	}

	public void setZoom(int zoom)
	{
		this.zoom = zoom;
		repaint();
	}
}
