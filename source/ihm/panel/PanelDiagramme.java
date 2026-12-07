package source.ihm.panel;

import source.Controleur;
import source.metier.classe.*;
import java.util.*;

import javax.swing.*;

import java.io.File;
import java.awt.event.*;
import java.awt.*;


public class PanelDiagramme extends JPanel
{
	private Controleur ctrl;
	private ArrayList<Classe> tabClasse;
	private HashMap<Classe, Rectangle> rectangles;
	private Classe classeSelectionnee;
	private int decalageX, decalageY;


	public PanelDiagramme(Controleur ctrl)
	{
		this.ctrl = ctrl;

		this.tabClasse = new ArrayList<Classe>();
		this.rectangles = new HashMap<Classe, Rectangle>();
		GereSouris gs = new GereSouris();
		this.addMouseListener(gs);
		this.addMouseListener      ( gs );
		this.addMouseMotionListener( gs );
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
		Graphics2D  g2 = (Graphics2D) g;
		FontMetrics fm = g2.getFontMetrics();
		
		for ( Classe c : this.tabClasse )
		{
			int x = c.getPosX();
			int y = c.getPosY();

			int largeur = fm.stringWidth( c.getNom() );
			for ( Attribut a : c.getAttributs() ) largeur = Math.max( largeur, fm.stringWidth( a.toString() ) );
			for ( Methode  m : c.getMethodes()  ) largeur = Math.max( largeur, fm.stringWidth( m.toString() ) );
			largeur += 20;

			y += 15;
			g2.drawString( c.getNom(), x + 10, y );
			y += 5;
			g2.drawLine( x, y, x + largeur, y );

			y += 15;
			for ( Attribut a : c.getAttributs() )
			{
				g2.drawString( a.toString(), x + 10, y );
				y += 20;
			}
			y -= 10;
			g2.drawLine( x, y, x + largeur, y );

			y += 15;
			for ( Methode m : c.getMethodes() )
			{
				g2.drawString( m.toString(), x + 10, y );
				y += 20;
			}
			y -= 10;

			Rectangle r = new Rectangle( c.getPosX(), c.getPosY(), largeur, y - c.getPosY() );
			this.rectangles.put( c, r );

			if ( c == this.classeSelectionnee ) g2.setColor( Color.BLUE );
			g2.drawRect( r.x, r.y, r.width, r.height );
			g2.setColor( Color.BLACK );
		}
	}

	private class GereSouris extends MouseAdapter
	{
		public void mousePressed( MouseEvent e )
		{
			classeSelectionnee = null;

			for ( Classe c : tabClasse )
			{
				Rectangle r = rectangles.get( c );
				if ( r != null && r.contains( e.getPoint() ) )
				{
					classeSelectionnee = c;
					decalageX = e.getX() - c.getPosX();
					decalageY = e.getY() - c.getPosY();
				}
			}

			repaint();
		}
		
		public void mouseDragged( MouseEvent e )
		{
			if ( classeSelectionnee == null ) return;

			classeSelectionnee.setPosX( e.getX() - decalageX );
			classeSelectionnee.setPosY( e.getY() - decalageY );
			repaint();
		}
	}
	
	public Classe getClasseSelectionnee() { return this.classeSelectionnee; }

	public void setFile(String nom)
	{
		this.tabClasse = this.ctrl.getClasse(nom);
		this.repaint();
	}
}
