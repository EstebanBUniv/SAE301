package source.ihm.panel;

import source.Controleur;
import source.ihm.FramePrincipale;
import java.util.*;

import javax.swing.*;

import java.awt.event.*;
import java.awt.*;


public class PanelDiagramme extends JPanel
{
	private Controleur ctrl;
	private ArrayList<Rectangle> rectangles;
	private int indiceSelectionne;
	private int decalageX, decalageY;
	private int zoom = 100;
	private FramePrincipale frameMere;

	public PanelDiagramme(Controleur ctrl, FramePrincipale frameMere)
	{
		this.ctrl              = ctrl;
		this.frameMere         = frameMere;
		this.rectangles        = new ArrayList<Rectangle>();
		this.indiceSelectionne = -1;
		this.zoom              = 100;

		this.setBackground(Color.WHITE);
		this.setPreferredSize(new Dimension(1500, 1000));

		GereSouris gs = new GereSouris();
		this.addMouseListener      (gs);
		this.addMouseMotionListener(gs);


		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/



		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/


		this.setVisible(true);


	}

	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		Graphics2D g2 = (Graphics2D) g.create();
		g2.scale( this.zoom / 100.0, this.zoom / 100.0 );

		FontMetrics fm = g2.getFontMetrics();

		this.rectangles.clear();
		
		// LIEN RELATION
		
		for (int nbRel = 0; nbRel < this.ctrl.getNbRelation(); nbRel++)
		{
			int tabCoords[] = this.ctrl.getPosRelation(nbRel);
			
			g2.drawLine(tabCoords[0], tabCoords[1], tabCoords[2], tabCoords[3]);
		}
		
		//

		for (int i = 0; i < this.ctrl.getNbClasses(); i++)
		{
			String            nom       = this.ctrl.getNomClasse(i);
			ArrayList<String> attributs = this.ctrl.getAttributs(i);
			ArrayList<String> methodes  = this.ctrl.getMethodes (i);

			int xDebut = this.ctrl.getPosXClasse(i);
			int yDebut = this.ctrl.getPosYClasse(i);
			int x      = xDebut;
			int y      = yDebut;

			int largeur = fm.stringWidth(nom);
			for (String a : attributs) largeur = Math.max(largeur, fm.stringWidth(a));
			for (String m : methodes ) largeur = Math.max(largeur, fm.stringWidth(m));
			largeur += 20;

			y += 15;
			g2.drawString(nom, x + 10, y);
			y += 5;
			g2.drawLine(x, y, x + largeur, y);

			y += 15;
			for (String a : attributs)
			{
				g2.drawString(a, x + 10, y);
				y += 20;
			}
			y -= 10;
			g2.drawLine(x, y, x + largeur, y);

			y += 15;
			for ( String m : methodes )
			{
				g2.drawString(m, x + 10, y);
				y += 20;
			}
			y -= 10;

			Rectangle r = new Rectangle(xDebut, yDebut, largeur, y - yDebut);
			this.rectangles.add( r );

			if (i == this.indiceSelectionne)
			{
				g2.setStroke(new BasicStroke(3));
				this.frameMere.setInfoClasse(this.indiceSelectionne);
			}
			g2.drawRect(r.x, r.y, r.width, r.height);
			g2.setStroke(new BasicStroke(1));
		}
		int maxX = 0;
		int maxY = 0;
		
		for (Rectangle r : this.rectangles)
		{
			maxX = Math.max(maxX, r.x + r.width );
			maxY = Math.max(maxY, r.y + r.height);
		}
		
		Dimension nouvelle = new Dimension((int)((maxX+50)*this.zoom/100.0),
		                                   (int)((maxY+50)*this.zoom/100.0));
		if (!nouvelle.equals(this.getPreferredSize()))
		{
			this.setPreferredSize(nouvelle);
			this.revalidate();
		}
		g2.dispose();
	}

	private class GereSouris extends MouseAdapter
	{
		public void mousePressed( MouseEvent e )
		{
			indiceSelectionne = -1;

			double facteur = zoom / 100.0;
			double x = e.getX() / facteur;
			double y = e.getY() / facteur;

			for (int i = 0; i < rectangles.size(); i++)
			{
				if ( rectangles.get(i).contains(x, y))
				{
					indiceSelectionne = i;
					decalageX = (int) x - ctrl.getPosXClasse(i);
					decalageY = (int) y - ctrl.getPosYClasse(i);
				}
			}

			repaint();
		}

		public void mouseDragged( MouseEvent e )
		{
			if ( indiceSelectionne == -1 ) return;

			double facteur = zoom / 100.0;
			int    nouvX   = (int) Math.round( e.getX() / facteur - decalageX );
			int    nouvY   = (int) Math.round( e.getY() / facteur - decalageY );
			repaint();

			ctrl.deplacerClasse(indiceSelectionne, nouvX, nouvY);
		}
	}

	public int getIndiceSelectionne() {return this.indiceSelectionne;}

	public void setZoom(int zoom)
	{
		this.zoom = zoom;
		this.setPreferredSize(new Dimension(1500 * zoom / 100, 1000 * zoom / 100));
		this.revalidate();
		repaint();
	}
}
