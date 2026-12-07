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

	private int zoom = 100;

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

		if ( this.tabClasse == null ) return;

		Graphics2D g2 = (Graphics2D) g.create();
		g2.scale( this.zoom / 100.0, this.zoom / 100.0 );

		FontMetrics fm = g2.getFontMetrics();

		this.rectangles.clear();

		for ( Classe c : this.tabClasse )
		{
			int x = c.getPosX();
			int y = c.getPosY();

			int largeur = fm.stringWidth( c.getNom() );

			for ( Attribut a : c.getAttributs() ) largeur = Math.max( largeur, fm.stringWidth( a.toString() ) );

			for ( Methode m : c.getMethodes() ) largeur = Math.max( largeur, fm.stringWidth( m.toString() ) );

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

			Rectangle r = new Rectangle( x, c.getPosY(), largeur, y - c.getPosY() );
			this.rectangles.put( c, r );

			if ( c == this.classeSelectionnee ) g2.setColor( Color.BLUE );

			g2.drawRect( r.x, r.y, r.width, r.height );
			g2.setColor( Color.BLACK );
		}

		g2.dispose();
	}

	private class GereSouris extends MouseAdapter
	{
		public void mousePressed( MouseEvent e )
		{
			classeSelectionnee = null;

			double facteur = zoom / 100.0;
			double x = e.getX() / facteur;
			double y = e.getY() / facteur;

			for ( Classe c : tabClasse )
			{
				Rectangle r = rectangles.get( c );
				if ( r != null && r.contains( x, y ) )
				{
					classeSelectionnee = c;
					decalageX = (int) x - c.getPosX();
					decalageY = (int) y - c.getPosY();
				}
			}

			repaint();
		}

		public void mouseDragged( MouseEvent e )
		{
			if ( classeSelectionnee == null ) return;

			double facteur = zoom / 100.0;
			classeSelectionnee.setPosX( (int) Math.round( e.getX() / facteur - decalageX ) );
			classeSelectionnee.setPosY( (int) Math.round( e.getY() / facteur - decalageY ) );
			repaint();
		}
	}

	public Classe getClasseSelectionnee() { return this.classeSelectionnee; }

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
