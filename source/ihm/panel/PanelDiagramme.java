package source.ihm.panel;

import source.Controleur;
import source.ihm.FramePrincipale;
import java.util.*;

import java.awt.geom.Line2D;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

import java.awt.image.BufferedImage;

public class PanelDiagramme extends JPanel
{
	private static final int TAILLE_POIGNEE = 10;
	
	private Controleur           ctrl;
	private ArrayList<Rectangle> rectangles;
	private int                  indiceSelectionne;
	private int                  decalageX, decalageY;
	private int                  zoom = 100;
	private FramePrincipale      frameMere;
	private int                  sourisX, sourisY;
	private boolean              deplacementVue = false;
	private ArrayList<Dimension> tailles = new ArrayList<Dimension>();
	private int                  relationSelectionnee = -1;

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

		this.addMouseWheelListener (gs);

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
		double facteur = this.zoom / 100.0;
		g2.scale(facteur, facteur);

		dessinerRegle(g2);

		FontMetrics fm = g2.getFontMetrics();

		this.rectangles.clear();
		
		
		
		for (int i = 0; i < this.ctrl.getNbClasses(); i++)
		{
			int xDebut = this.ctrl.getPosXClasse(i);
			int yDebut = this.ctrl.getPosYClasse(i);
			int y      = yDebut;
			int x      = xDebut;
			
			String            nom         = this.ctrl.getNomClasse(i);
			ArrayList<String> attributs   = this.ctrl.getAttributsClasse(i);
			ArrayList<String> methodes    = this.ctrl.getMethodes(i);
			ArrayList<String> stereotypes = this.ctrl.getStereotypesClasse(i);
			
			int largeur = fm.stringWidth(nom);
			for (String a : attributs) largeur = Math.max(largeur, fm.stringWidth(a));
			for (String m : methodes)  largeur = Math.max(largeur, fm.stringWidth(m));
			largeur += 20;
			if (this.getLargeurVoulue(i) > 0) largeur = Math.max(40, this.getLargeurVoulue(i));
			
			int hauteur = Math.max(20, 15 * stereotypes.size() + 30 + 20 * (attributs.size() + methodes.size()));
			boolean coupeEnHauteur = false;

			if (this.getHauteurVoulue(i) > 0)
			{
				int hauteurVoulue = Math.max(15 * stereotypes.size() + 35, this.getHauteurVoulue(i));
				coupeEnHauteur    = hauteurVoulue < hauteur;
				hauteur           = hauteurVoulue;
			}

			Shape ancienClip = g2.getClip();
			g2.clipRect(xDebut, yDebut, largeur + 1, (coupeEnHauteur ? hauteur - 15 : hauteur) + 1);

			
			for (int nbStere = 0; nbStere < stereotypes.size(); nbStere++)
			{
				y+=15;
				g2.drawString(this.couper(" <<" + stereotypes.get(nbStere) + ">>", fm, largeur - 20), x + 10, y);
			}
			
			for (int nbPred = 0; nbPred < this.ctrl.getPredefinisClasse(i).size(); nbPred++)
			{
				nom += " {" + this.ctrl.getPredefinisClasse(i).get(nbPred) + "}";
			}
			

			y+=15;
			g2.drawString(this.couper(nom, fm, largeur - 20), x + 10, y);
			y += 5;
			g2.drawLine(x, y, x + largeur, y);

			y += 15;
			for (String a : attributs)
			{
				g2.drawString(this.couper(a, fm, largeur - 20), x + 10, y);
				y += 20;
			}
			y -= 10;
			g2.drawLine(x, y, x + largeur, y);

			y += 15;
			for (String m : methodes)
			{
				g2.drawString(this.couper(m, fm, largeur - 20), x + 10, y);
				y += 20;
			}
			y -= 10;
			
			g2.setClip(ancienClip);

			if (coupeEnHauteur)
				g2.drawString("...", x + 10, yDebut + hauteur - 4);
			
			Rectangle r = new Rectangle(xDebut, yDebut, largeur, hauteur);
			this.rectangles.add(r);

			if (i == this.indiceSelectionne)
			{
				g2.setStroke(new BasicStroke(3));
				g2.fillRect(r.x + r.width - 6, r.y + r.height - 6, 6, 6);
			}
			g2.drawRect(r.x, r.y, r.width, r.height);
			g2.setStroke(new BasicStroke(1));
		}

		// Dessine les liaisons entre les classes
		for (int nbRel = 0; nbRel < this.ctrl.getNbRelation(); nbRel++)
		{
			g2.setStroke(nbRel == this.relationSelectionnee ? new BasicStroke(3) : new BasicStroke(1));
			
			int iMere  = this.ctrl.getIndiceClasseMereRelation (nbRel);
			int iFille = this.ctrl.getIndiceClasseFilleRelation(nbRel);

			if (iMere < 0 || iFille < 0) continue;

			Rectangle r1 = this.rectangles.get(iMere);
			Rectangle r2 = this.rectangles.get(iFille);

			// Association d'une classe vers elle-même
			if (iMere == iFille)
			{
				this.dessinerReflexive(g2, r1, nbRel);
				continue;
			}

			if (r1 != null && r2 != null)
			{
				Point[] points = calculerExtremites(r1, r2);
				if (points != null)
				{
					String typeRel = this.ctrl.getTypeRel(nbRel);

					if ("association".equals(typeRel))
					{
						g2.drawLine(
							points[0].x, points[0].y,
							points[1].x, points[1].y
						);
						
						switch (this.ctrl.getSensRelation(nbRel))
						{
							case "versMere"  -> dessinerFlecheOuverte(g2, points[1], points[0]);
							case "versFille" -> dessinerFlecheOuverte(g2, points[0], points[1]);
						}
						

						// Multiplicité côté classe mère : 20 % après le début
						if (this.ctrl.getMultipliciteMereRelation(nbRel) != null)
						{
							int x = (int) (points[0].x * 0.8 + points[1].x * 0.2);
							int y = (int) (points[0].y * 0.8 + points[1].y * 0.2);

							g2.drawString(
								this.ctrl.getMultipliciteMereRelation(nbRel),
								x,
								y
							);
						}

						// Multiplicité côté classe fille : 20 % avant la fin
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
						
						String roleMere  = this.ctrl.getRoleMereRelation (nbRel);
						String roleFille = this.ctrl.getRoleFilleRelation(nbRel);

						if (roleMere  != null) g2.drawString(roleMere,  (int) (points[0].x * 0.8 + points[1].x * 0.2), (int) (points[0].y * 0.9 + points[1].y * 0.1) + 15);
						if (roleFille != null) g2.drawString(roleFille, (int) (points[0].x * 0.2 + points[1].x * 0.8), (int) (points[0].y * 0.1 + points[1].y * 0.9) + 15);

						int iAsso = this.ctrl.getIndiceClasseAssociationRelation(nbRel);
						if (iAsso >= 0)
						{
							Rectangle rAsso = this.rectangles.get(iAsso);
							int mx = (points[0].x + points[1].x) / 2;
							int my = (points[0].y + points[1].y) / 2;
							int ax = Math.max(rAsso.x, Math.min(mx, rAsso.x + rAsso.width ));
							int ay = Math.max(rAsso.y, Math.min(my, rAsso.y + rAsso.height));

							Stroke ancienStroke = g2.getStroke();
							g2.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[]{5f, 5f}, 0f));
							g2.drawLine(mx, my, ax, ay);
							g2.setStroke(ancienStroke);
						}
					}
					else
					{
						if ("heritage".equals(typeRel))
						{
							g2.drawLine(
								points[0].x, points[0].y,
								points[1].x, points[1].y
							);
						}
						else if ("implementation".equals(typeRel))
						{
							Stroke ancienStroke = g2.getStroke();

							g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_BUTT,
									BasicStroke.JOIN_MITER, 10f, new float[]{5f, 5f}, 0f));

							g2.drawLine(
								points[0].x, points[0].y,
								points[1].x, points[1].y
							);

							g2.setStroke(ancienStroke);
						}

						dessinerFlechePleine(g2, points[1], points[0]);
					}
				}
			}
		}
		
		this.mettreAJourTaillePreferee();
		g2.dispose();
	}

	private void mettreAJourTaillePreferee()
	{
		int maxX = 1500;
		int maxY = 1000;

		for (Rectangle r : this.rectangles)
		{
			maxX = Math.max(maxX, r.x + r.width + 50);
			maxY = Math.max(maxY, r.y + r.height + 50);
		}

		double facteur = this.zoom / 100.0;
		Dimension nouvelle = new Dimension(
			(int) Math.round(maxX * facteur),
			(int) Math.round(maxY * facteur)
		);

		if (!nouvelle.equals(this.getPreferredSize()))
		{
			this.setPreferredSize(nouvelle);
			this.revalidate();
		}
	}

	private class GereSouris extends MouseAdapter
	{
		private boolean classeDeplacee = false;
		private boolean redimension    = false;
		
		public void mousePressed(MouseEvent e)
		{
			indiceSelectionne = -1;
			relationSelectionnee = -1;
			deplacementVue = false;

			double facteur = zoom / 100.0;
			double x = e.getX() / facteur;
			double y = e.getY() / facteur;
			
			redimension = false;

			for (int i = 0; i < rectangles.size(); i++)
			{
				if (surPoignee(rectangles.get(i), x, y))
				{
					indiceSelectionne = i;
					redimension       = true;
					frameMere.setInfoClasse(i);
					repaint();
					return;
				}
			}
			int[] membreClique = null;
			
			for (int i = 0; i < rectangles.size(); i++)
			{
				if (rectangles.get(i).contains(x, y))
				{
					indiceSelectionne = i;
					decalageX = (int) Math.round(x - ctrl.getPosXClasse(i));
					decalageY = (int) Math.round(y - ctrl.getPosYClasse(i));
					int nbStereo  = ctrl.getStereotypesClasse(i).size();
					int nbAttr    = ctrl.getAttributsClasse(i).size();
					int ligneAttr = (int) (y - ctrl.getPosYClasse(i) - 15 * nbStereo - 20) / 20;
					int ligneMeth = (int) (y - ctrl.getPosYClasse(i) - 15 * nbStereo - 25 - 20 * nbAttr) / 20;

					if (ligneAttr >= 0 && ligneAttr < nbAttr)
						membreClique = new int[] { 0, ctrl.getNumMembreAffiche(i, true,  ligneAttr) };
					else if (ligneMeth >= 0)
						membreClique = new int[] { 1, ctrl.getNumMembreAffiche(i, false, ligneMeth) };
					break;
				}
			}

			if (indiceSelectionne == -1)
			{
				for (int k = 0; k < ctrl.getNbRelation(); k++)
				{
					int m = ctrl.getIndiceClasseMereRelation(k), f = ctrl.getIndiceClasseFilleRelation(k);
					if (m < 0 || f < 0 || m == f) continue;

					Point[] p = calculerExtremites(rectangles.get(m), rectangles.get(f));
					if (p != null && Line2D.ptSegDist(p[0].x, p[0].y, p[1].x, p[1].y, x, y) <= 5)
						relationSelectionnee = k;
				}
				
				if (relationSelectionnee != -1)
				{
					frameMere.selectionnerRelation(relationSelectionnee);
					repaint();
					return;
				}
				
				deplacementVue = true;
				sourisX = e.getXOnScreen();
				sourisY = e.getYOnScreen();
			}

			frameMere.setInfoClasse(indiceSelectionne);
			
			if (membreClique != null && membreClique[1] != -1)
				frameMere.selectionnerMembre(membreClique[0], membreClique[1]);
			
			repaint();
		}

		public void mouseDragged(MouseEvent e)
		{
			if (redimension)
			{
				double    facteur = zoom / 100.0;
				Rectangle r       = rectangles.get(indiceSelectionne);

				int largeur = Math.max(0, (int) Math.round(e.getX() / facteur) - r.x);
				int hauteur = Math.max(0, (int) Math.round(e.getY() / facteur) - r.y);

				while (tailles.size() <= indiceSelectionne)
					tailles.add(null);

				tailles.set(indiceSelectionne, new Dimension(largeur, hauteur));
				mettreAJourTaillePreferee();
				repaint();
				return;
			}
			
			if (indiceSelectionne != -1)
			{
				double facteur = zoom / 100.0;
				int    nouvX   = (int) Math.round(e.getX() / facteur - decalageX);
				int    nouvY   = (int) Math.round(e.getY() / facteur - decalageY);

				ctrl.deplacerClasse(indiceSelectionne, nouvX, nouvY);
				classeDeplacee = true;
				frameMere.majCoordClasse(indiceSelectionne);
				mettreAJourTaillePreferee();
				repaint();
			}
			else if (deplacementVue)
			{
				JScrollPane scroll = (JScrollPane) SwingUtilities.getAncestorOfClass(JScrollPane.class, PanelDiagramme.this);

				if (scroll != null)
				{
					JViewport viewport = scroll.getViewport();
					Point position = viewport.getViewPosition();

					int dx = e.getXOnScreen() - sourisX;
					int dy = e.getYOnScreen() - sourisY;

					position.translate(-dx, -dy);

					int maxX = Math.max(0, getWidth() - viewport.getWidth());
					int maxY = Math.max(0, getHeight() - viewport.getHeight());

					position.x = Math.max(0, Math.min(position.x, maxX));
					position.y = Math.max(0, Math.min(position.y, maxY));

					viewport.setViewPosition(position);

					sourisX = e.getXOnScreen();
					sourisY = e.getYOnScreen();
				}
			}
		}

		// AJOUT : gestion du zoom à la molette centré sur la position du curseur
		public void mouseWheelMoved(MouseWheelEvent e)
		{
			int ancienZoom  = zoom;
			int pas         = 10; // Variation du zoom en % par cran de molette
			// Molette vers le haut (rotation < 0) => zoom avant ; vers le bas => zoom arrière
			int delta       = (e.getWheelRotation() < 0) ? pas : -pas;
			// Borne le zoom entre 25 % et 400 %
			int nouveauZoom = Math.max(25, Math.min(400, ancienZoom + delta));

			// Aucun changement si le zoom est déjà à sa limite min ou max
			if (nouveauZoom == ancienZoom)
				return;

			// Récupère le JScrollPane parent pour pouvoir déplacer la zone visible (viewport)
			JScrollPane scroll = (JScrollPane) SwingUtilities.getAncestorOfClass(
				JScrollPane.class, PanelDiagramme.this
			);

			double ancienFacteur = ancienZoom / 100.0;
			double sourisPanelX  = e.getX(); // Position X de la souris dans le panneau
			double sourisPanelY  = e.getY(); // Position Y de la souris dans le panneau

			// Convertit la position de la souris en coordonnée "monde" (échelle 100 %)
			// Ce point est la référence qui doit rester sous le curseur après le zoom
			double mondeX = sourisPanelX / ancienFacteur;
			double mondeY = sourisPanelY / ancienFacteur;

			// Calcule la position relative de la souris à l'intérieur de la zone visible (viewport)
			int vueX = 0;
			int vueY = 0;
			if (scroll != null)
			{
				Point posVue = scroll.getViewport().getViewPosition();
				vueX = (int) Math.round(sourisPanelX - posVue.x);
				vueY = (int) Math.round(sourisPanelY - posVue.y);
			}

			// Applique le nouveau zoom et recalcule la taille préférée du panneau
			zoom = nouveauZoom;
			mettreAJourTaillePreferee();

			if (scroll != null)
			{
				// Force la mise à jour des dimensions réelles du panneau avant de borner le défilement
				scroll.validate();
				JViewport viewport = scroll.getViewport();

				// Nouvelle position du point visé dans le panneau mis à l'échelle
				double nouveauFacteur = zoom / 100.0;
				double nouvPanelX     = mondeX * nouveauFacteur;
				double nouvPanelY     = mondeY * nouveauFacteur;

				// Nouvelle position de défilement pour garder le point sous (vueX, vueY)
				int nouvViewX = (int) Math.round(nouvPanelX - vueX);
				int nouvViewY = (int) Math.round(nouvPanelY - vueY);

				// Empêche de sortir des limites du panneau (évite les zones vides hors bornes)
				int maxX = Math.max(0, getWidth() - viewport.getWidth());
				int maxY = Math.max(0, getHeight() - viewport.getHeight());

				nouvViewX = Math.max(0, Math.min(nouvViewX, maxX));
				nouvViewY = Math.max(0, Math.min(nouvViewY, maxY));

				viewport.setViewPosition(new Point(nouvViewX, nouvViewY));
			}
			
			frameMere.majZoom(zoom);
			repaint();
		}
		
		public void mouseReleased(MouseEvent e)
		{
			if (classeDeplacee)
			{
				ctrl.sauvegarde();
				classeDeplacee = false;
			}

			deplacementVue = false;
			redimension    = false;
		}
		
		public void mouseMoved(MouseEvent e)
		{
			double facteur = zoom / 100.0;
			double x       = e.getX() / facteur;
			double y       = e.getY() / facteur;

			for (Rectangle r : rectangles)
			{
				if (surPoignee(r, x, y))
				{
					setCursor(Cursor.getPredefinedCursor(Cursor.SE_RESIZE_CURSOR));
					return;
				}
			}

			setCursor(Cursor.getDefaultCursor());
		}
	}

	public int getIndiceSelectionne() { return this.indiceSelectionne; }

	public int getZoom() { return this.zoom; }

	public int getLargeurClasse(int indice)
	{
		FontMetrics fm = this.getFontMetrics(this.getFont());
		int largeur = fm.stringWidth(this.ctrl.getNomClasse(indice));
		for (String attribut : this.ctrl.getAttributsClasse(indice))
			largeur = Math.max(largeur, fm.stringWidth(attribut));
		for (String methode : this.ctrl.getMethodes(indice))
			largeur = Math.max(largeur, fm.stringWidth(methode));
		if (this.getLargeurVoulue(indice) > 0) return Math.max(40, this.getLargeurVoulue(indice));
		return largeur + 20;
	}

	public int getHauteurClasse(int indice)
	{
		if (this.getHauteurVoulue(indice) > 0) return this.getHauteurVoulue(indice);
		return 30 + 20 * (this.ctrl.getAttributsClasse(indice).size()
			+ this.ctrl.getMethodes(indice).size());
	}

	public void setZoom(int zoom)
	{
		this.zoom = Math.max(25, Math.min(400,zoom));
		mettreAJourTaillePreferee();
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

		if (dx == 0 && dy == 0)
			return null;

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

		int xPointe = fin.x;
		int yPointe = fin.y;

		int x1 = (int) (fin.x - taille * Math.cos(angle) + largeur * Math.sin(angle));
		int y1 = (int) (fin.y - taille * Math.sin(angle) - largeur * Math.cos(angle));

		int x2 = (int) (fin.x - taille * Math.cos(angle) - largeur * Math.sin(angle));
		int y2 = (int) (fin.y - taille * Math.sin(angle) + largeur * Math.cos(angle));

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
	
	private void dessinerFlecheOuverte(Graphics2D g2, Point debut, Point fin)
	{
		int taille = 12;
		int largeur = 6;

		double angle = Math.atan2(fin.y - debut.y, fin.x - debut.x);

		int xPointe = fin.x;
		int yPointe = fin.y;

		int x1 = (int) (fin.x - taille * Math.cos(angle) + largeur * Math.sin(angle));
		int y1 = (int) (fin.y - taille * Math.sin(angle) - largeur * Math.cos(angle));

		int x2 = (int) (fin.x - taille * Math.cos(angle) - largeur * Math.sin(angle));
		int y2 = (int) (fin.y - taille * Math.sin(angle) + largeur * Math.cos(angle));

		
		g2.setColor(Color.BLACK);
		g2.drawLine(xPointe, yPointe, x1, y1);
		g2.drawLine(xPointe, yPointe, x2, y2);		
		
	}

	public int getRelationSelectionnee() { return this.relationSelectionnee; }

	public void setIndiceSelectionne(int indice)
	{
		this.indiceSelectionne = indice;
		this.relationSelectionnee = -1;
		this.repaint();
	}
	
	private boolean surPoignee(Rectangle r, double x, double y)
	{
		return x >= r.x + r.width  - TAILLE_POIGNEE && x <= r.x + r.width  + 2
		    && y >= r.y + r.height - TAILLE_POIGNEE && y <= r.y + r.height + 2;
	}

	private int getLargeurVoulue(int indice)
	{
		if (indice >= this.tailles.size() || this.tailles.get(indice) == null) return 0;
		return this.tailles.get(indice).width;
	}

	private int getHauteurVoulue(int indice)
	{
		if (indice >= this.tailles.size() || this.tailles.get(indice) == null) return 0;
		return this.tailles.get(indice).height;
	}

	public void reinitialiserTailles()
	{
		this.tailles.clear();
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

		BufferedImage essai = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
		Graphics2D    g     = essai.createGraphics();
		g.setFont(this.getFont());
		this.paintComponent(g);
		g.dispose();

		int largeur = 1;
		int hauteur = 1;

		for (Rectangle r : this.rectangles)
		{
			largeur = Math.max(largeur, r.x + r.width);
			hauteur = Math.max(hauteur, r.y + r.height);
		}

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
		this.relationSelectionnee = -1;

		BufferedImage image = new BufferedImage(taille[0] * echelle, taille[1] * echelle, BufferedImage.TYPE_INT_RGB);
		Graphics2D    g     = image.createGraphics();

		g.setColor(Color.WHITE);
		g.fillRect(0, 0, image.getWidth(), image.getHeight());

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

	private void dessinerRegle(Graphics2D g2)
	{
		final int ECART = 100; // Écart entre deux graduations en pixels (à 100 % de zoom)
		double facteur = this.zoom / 100.0;
		int largeurTotale = (int) Math.ceil(this.getWidth() / facteur);
		int hauteurTotale = (int) Math.ceil(this.getHeight()/ facteur);

		Graphics2D gRegle = (Graphics2D) g2.create();
		gRegle.setColor(Color.BLACK);
		gRegle.setFont(gRegle.getFont().deriveFont(10f));

		// Ligne de base de la règle horizontale
		gRegle.drawLine(0, 15, largeurTotale, 15);

		for (int x = 0; x <= largeurTotale; x += ECART) // Ajouter les traits tout les ECART pixels
		{
			int hauteurTrait = (x % (ECART * 5) == 0) ? 12 : 7;
			gRegle.drawLine(x, 15 - hauteurTrait, x, 15);
			gRegle.drawString(String.valueOf(x), x + 2, 11);
		}
		// Ligne de base de la règle verticale 
		gRegle.drawLine(15, 0, 15, hauteurTotale);
		for (int y = ECART; y <= hauteurTotale; y += ECART) // Ajouter les traits tout les ECART pixels
		{
			int largeurTrait = (y % (ECART * 5) == 0) ? 12 : 7;
			gRegle.drawLine(15 - largeurTrait, y, 15, y);
			gRegle.drawString(String.valueOf(y), 18, y + 4);
		}

		gRegle.dispose();
	}
	
	private String couper(String texte, FontMetrics fm, int largeurMax)
	{
		if (fm.stringWidth(texte) <= largeurMax) return texte;

		while (texte.length() > 0 && fm.stringWidth(texte + "...") > largeurMax)
			texte = texte.substring(0, texte.length() - 1);

		return texte + "...";
	}
	
	private void dessinerReflexive(Graphics2D g2, Rectangle r, int nbRel)
	{
		int xDepart  = r.x + r.width - 30; // départ sur le bord haut
		int yArrivee = r.y + 30;           // arrivée sur le bord droit
		int xLoin    = r.x + r.width + 30;
		int yLoin    = r.y - 30;

		g2.drawLine(xDepart, r.y,      xDepart,       yLoin   );
		g2.drawLine(xDepart, yLoin,    xLoin,         yLoin   );
		g2.drawLine(xLoin,   yLoin,    xLoin,         yArrivee);
		g2.drawLine(xLoin,   yArrivee, r.x + r.width, yArrivee);

		String multMere  = this.ctrl.getMultipliciteMereRelation (nbRel);
		String multFille = this.ctrl.getMultipliciteFilleRelation(nbRel);

		if (multMere  != null) g2.drawString(multMere,  xDepart + 4,       r.y - 4     );
		if (multFille != null) g2.drawString(multFille, r.x + r.width + 4, yArrivee - 4);
	}
}
