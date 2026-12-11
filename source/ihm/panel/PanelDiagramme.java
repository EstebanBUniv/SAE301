package source.ihm.panel;

import source.Controleur;
import source.ihm.FramePrincipale;
import java.util.*;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

import java.awt.image.BufferedImage;

public class PanelDiagramme extends JPanel
{
	private Controleur ctrl;
	private ArrayList<Rectangle> rectangles;
	private int indiceSelectionne;
	private int decalageX, decalageY;
	private int zoom = 100;
	private FramePrincipale frameMere;
	private int decalageVueX = 0;
	private int decalageVueY = 0;
	private int sourisX, sourisY;
	private boolean deplacementVue = false;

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

		for (int i = 0; i < this.ctrl.getNbClasses(); i++)
		{
			String            nom       = this.ctrl.getNomClasse(i);
			ArrayList<String> attributs = this.ctrl.getAttributsClasse(i);
			ArrayList<String> methodes  = this.ctrl.getMethodes (i);

			int xDebut = this.ctrl.getPosXClasse(i);
			int yDebut = this.ctrl.getPosYClasse(i);
			int x      = xDebut;
			int y      = yDebut;

			int largeur = fm.stringWidth(nom);
			for (String a : attributs) largeur = Math.max(largeur, fm.stringWidth(a));
			for (String m : methodes ) largeur = Math.max(largeur, fm.stringWidth(m));
			largeur += 20;

			for ( int nbStere = 0; nbStere < this.ctrl.getStereotypesClasse(i).size(); nbStere++)
			{
				nom += " <<" + this.ctrl.getStereotypesClasse(i).get(nbStere) + ">>";
			}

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
				//this.frameMere.setInfoClasse(this.indiceSelectionne);
			}
			g2.drawRect(r.x, r.y, r.width, r.height);
			g2.setStroke(new BasicStroke(1));
		}

		// Dessine les liaisons entre les classes
		for (int nbRel = 0; nbRel < this.ctrl.getNbRelation(); nbRel++)
		{
			int[] tabCoords = this.ctrl.getPosRelation(nbRel);

			Rectangle r1 = null;
			Rectangle r2 = null;

			// Recherche des deux rectangles à partir de leurs coordonnées
			for (Rectangle r : this.rectangles)
			{
				if (r.x == tabCoords[0] && r.y == tabCoords[1])
				    r1 = r;

				if (r.x == tabCoords[2] && r.y == tabCoords[3])
				    r2 = r;
			}

			if (r1 != null && r2 != null)
			{
				Point[] points = calculerExtremites(r1, r2);
				if ( points != null )
				{
					if (this.ctrl.getTypeRel(nbRel).equals("multiplicite"))
					{
						// Multiplicité côté classe mère : 10 % après le début
						if (this.ctrl.getMultipliciteMereRelation(nbRel) != null)
						{
							int x = (int) (points[0].x * 0.9 + points[1].x * 0.1);
							int y = (int) (points[0].y * 0.9 + points[1].y * 0.1);

							g2.drawString(
								this.ctrl.getMultipliciteMereRelation(nbRel),
								x,
								y
							);

							g2.drawLine(
								points[0].x, points[0].y,
								points[1].x, points[1].y
							);

						}

						// Multiplicité côté classe fille : 10 % avant la fin
						if (this.ctrl.getMultipliciteFilleRelation(nbRel) != null)
						{
							int x = (int) (points[0].x * 0.1 + points[1].x * 0.9);
							int y = (int) (points[0].y * 0.1 + points[1].y * 0.9);

							g2.drawString(
								this.ctrl.getMultipliciteFilleRelation(nbRel),
								x,
								y
							);
						}
					}
					else
					{
						if ( this.ctrl.getTypeRel(nbRel).equals("heritage"))
						{
							g2.drawLine(
								points[0].x, points[0].y,
								points[1].x, points[1].y
							);
						}
						if ( this.ctrl.getTypeRel(nbRel).equals("implementation"))
						{
							Stroke ancienStroke = g2.getStroke();

							// Stroke pointillé
							g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_BUTT,
									BasicStroke.JOIN_MITER, 10f, new float[]{5f, 5f}, 0f));

							// Dessin
							g2.drawLine(
								points[0].x, points[0].y,
								points[1].x, points[1].y
							);
							// Restaurer le stroke précédent
							g2.setStroke(ancienStroke);
						}

						dessinerFlechePleine(g2, points[1], points[0]);
					}
				}
			}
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
					//frameMere.setInfoClasse(i);
					break;
				}
			}

			if (indiceSelectionne == -1)
			{
				deplacementVue = true;
				sourisX = e.getXOnScreen();
				sourisY = e.getYOnScreen();
			}

			frameMere.setInfoClasse(indiceSelectionne);
			repaint();
		}

		public void mouseDragged( MouseEvent e )
		{
			if ( indiceSelectionne != -1 )
			{
				double facteur = zoom / 100.0;
				int    nouvX   = (int) Math.round( e.getX() / facteur - decalageX );
				int    nouvY   = (int) Math.round( e.getY() / facteur - decalageY );

				repaint();
				ctrl.deplacerClasse(indiceSelectionne, nouvX, nouvY);
				frameMere.majCoordClasse(indiceSelectionne);

			}
			 else if (deplacementVue)
			{
				// Déplacement de la vue
				JScrollPane scroll = (JScrollPane) SwingUtilities.getAncestorOfClass(JScrollPane.class, PanelDiagramme.this);

				if (scroll != null)
				{
				    JViewport viewport = scroll.getViewport();
				    Point position = viewport.getViewPosition();

				    int dx = e.getXOnScreen() - sourisX;
				    int dy = e.getYOnScreen() - sourisY;

				    position.translate(-dx, -dy);

				    int maxX = Math.max(0,
				        getWidth() - viewport.getWidth());
				    int maxY = Math.max(0,
				        getHeight() - viewport.getHeight());

				    position.x = Math.max(0, Math.min(position.x, maxX));
				    position.y = Math.max(0, Math.min(position.y, maxY));

				    viewport.setViewPosition(position);

				    sourisX = e.getXOnScreen();
				    sourisY = e.getYOnScreen();
				}
			}
		}
	}

	public int getIndiceSelectionne() {return this.indiceSelectionne;}

	public int getZoom() { return this.zoom; }

	public int getLargeurClasse(int indice)
	{
		FontMetrics fm = this.getFontMetrics(this.getFont());
		int largeur = fm.stringWidth(this.ctrl.getNomClasse(indice));
		for (String attribut : this.ctrl.getAttributsClasse(indice))
			largeur = Math.max(largeur, fm.stringWidth(attribut));
		for (String methode : this.ctrl.getMethodes(indice))
			largeur = Math.max(largeur, fm.stringWidth(methode));
		return largeur + 20;
	}

	public int getHauteurClasse(int indice)
	{
		return 30 + 20 * (this.ctrl.getAttributsClasse(indice).size()
			+ this.ctrl.getMethodes(indice).size());
	}

	public void setZoom(int zoom)
	{
		this.zoom = zoom;
		this.setPreferredSize(new Dimension(1500 * zoom / 100, 1000 * zoom / 100));
		this.revalidate();
		repaint();
	}

	public int getLargeurMax()
	{
		FontMetrics fm  = this.getFontMetrics(this.getFont());
		int         max = 0;

		for (int i = 0; i < this.ctrl.getNbClasses(); i++)
		{
			int largeur = fm.stringWidth(this.ctrl.getNomClasse(i));
			for (String a : this.ctrl.getAttributsClasse(i)) largeur = Math.max(largeur, fm.stringWidth(a));
			for (String m : this.ctrl.getMethodes(i))        largeur = Math.max(largeur, fm.stringWidth(m));

			max = Math.max(max, largeur + 20);
		}
		return max;
	}

	public int getHauteurMax()
	{
		int max = 0;

		for (int i = 0; i < this.ctrl.getNbClasses(); i++)
		{
			int nbLignes = this.ctrl.getAttributsClasse(i).size()
			             + this.ctrl.getMethodes(i).size()
			             + this.ctrl.getStereotypesClasse(i).size();

			max = Math.max(max, 30 + 20 * nbLignes);
		}
		return max;
	}



	private Point[] calculerExtremites(Rectangle r1, Rectangle r2)
	{
		double cx1 = r1.getCenterX();
		double cy1 = r1.getCenterY();

		double cx2 = r2.getCenterX();
		double cy2 = r2.getCenterY();

		double dx = cx2 - cx1;
		double dy = cy2 - cy1;

		// Si les centres sont identiques, on ne peut pas
		// déterminer une direction de liaison.
		if (dx == 0 && dy == 0)
		    return null;

		// Détection de la superposition
		if (r1.intersects(r2))
		{
		    // Les rectangles se chevauchent :
		    // on ne dessine pas de liaison.
		    return null;
		}

		double t1 = 1.0 / Math.max(
		    Math.abs(dx) / (r1.width / 2.0),
		    Math.abs(dy) / (r1.height / 2.0)
		);

		double t2 = 1.0 / Math.max(
		    Math.abs(dx) / (r2.width / 2.0),
		    Math.abs(dy) / (r2.height / 2.0)
		);

		Point p1 = new Point(
		    (int) Math.round(cx1 + dx * t1),
		    (int) Math.round(cy1 + dy * t1)
		);

		Point p2 = new Point(
		    (int) Math.round(cx2 - dx * t2),
		    (int) Math.round(cy2 - dy * t2)
		);

		return new Point[] { p1, p2 };
	}
	private void dessinerFlechePleine(Graphics2D g2, Point debut, Point fin)
	{
		int taille = 12;
		int largeur = 6;

		double angle = Math.atan2(fin.y - debut.y, fin.x - debut.x);

		// Pointe de la flèche
		int xPointe = fin.x;
		int yPointe = fin.y;

		// Deux coins arrière du triangle
		int x1 = (int) (fin.x - taille * Math.cos(angle)
		                + largeur * Math.sin(angle));
		int y1 = (int) (fin.y - taille * Math.sin(angle)
		                - largeur * Math.cos(angle));

		int x2 = (int) (fin.x - taille * Math.cos(angle)
		                - largeur * Math.sin(angle));
		int y2 = (int) (fin.y - taille * Math.sin(angle)
		                + largeur * Math.cos(angle));

		Polygon fleche = new Polygon(
		    new int[] {xPointe, x1, x2},
		    new int[] {yPointe, y1, y2},
		    3
		);

		g2.setColor(Color.WHITE);
		g2.fillPolygon(fleche);
		g2.setColor(Color.BLACK);
		g2.drawPolygon(fleche);
	}

	public void setIndiceSelectionne(int indice)
	{
		this.indiceSelectionne = indice;
		this.repaint();
	}
	
		/*-------------------------------------------------*/
	/* Export : image de l'ensemble du diagramme       */
	/*-------------------------------------------------*/

	private static final int MARGE_EXPORT = 20;

	/* Taille du diagramme entier à 100 %, marges comprises : { largeur, hauteur } */
	public int[] getTailleDiagramme()
	{
		int       ancienZoom     = this.zoom;
		Dimension ancienneTaille = this.getPreferredSize();

		this.zoom = 100;

		// Un premier dessin dans une image vide sert à calculer les rectangles des classes
		BufferedImage essai = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
		Graphics2D    g     = essai.createGraphics();
		g.setFont(this.getFont());
		this.paintComponent(g);
		g.dispose();

		int largeur = 1;
		int hauteur = 1;

		for (Rectangle r : this.rectangles)
		{
			largeur = Math.max(largeur, r.x + r.width );
			hauteur = Math.max(hauteur, r.y + r.height);
		}

		// paintComponent a modifié la taille préférée : on remet celle de l'affichage
		this.zoom = ancienZoom;
		this.setPreferredSize(ancienneTaille);
		this.revalidate();
		this.repaint();

		return new int[] { largeur + 2 * MARGE_EXPORT, hauteur + 2 * MARGE_EXPORT };
	}

	/* Image du diagramme entier, à 100 % multiplié par echelle, sans la sélection */
	public BufferedImage genererImage(int echelle)
	{
		int[]     taille            = this.getTailleDiagramme();
		int       ancienZoom        = this.zoom;
		int       ancienneSelection = this.indiceSelectionne;
		Dimension ancienneTaille    = this.getPreferredSize();

		this.zoom              = 100;
		this.indiceSelectionne = -1;

		BufferedImage image = new BufferedImage(taille[0] * echelle, taille[1] * echelle, BufferedImage.TYPE_INT_RGB);
		Graphics2D    g     = image.createGraphics();

		g.setColor(Color.WHITE);
		g.fillRect(0, 0, image.getWidth(), image.getHeight());

		// paintComponent dessine avec la couleur et la police du Graphics reçu :
		// on lui donne les mêmes qu'à l'écran
		g.setColor(this.getForeground());
		g.setFont(this.getFont());

		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,      RenderingHints.VALUE_ANTIALIAS_ON);
		g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g.scale(echelle, echelle);
		g.translate(MARGE_EXPORT, MARGE_EXPORT);

		this.paintComponent(g);
		g.dispose();

		this.zoom              = ancienZoom;
		this.indiceSelectionne = ancienneSelection;
		this.setPreferredSize(ancienneTaille);
		this.revalidate();
		this.repaint();

		return image;
	}

}
