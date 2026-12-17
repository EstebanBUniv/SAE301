package source.ihm.panel;

import source.Controleur;
import source.ihm.FramePrincipale;
import java.util.*;

import java.awt.font.FontRenderContext;
import java.awt.geom.Line2D;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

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
	private int typeMembre = 0;     /* 0 attribut, 1 méthode       */
	private int numMembre  = -1;    /* membre surligné, -1 si aucun */

	private TraceurLiens         traceur    = new TraceurLiens();
	private String               etatTrace  = "";    /* classes et liens du dernier calcul */
	private ArrayList<Rectangle> rectTraces = new ArrayList<Rectangle>();
	private ArrayList<Rectangle> etiquettes = new ArrayList<Rectangle>();
	private Point[][]            trajets;
	private boolean              enGlisse   = false; /* une classe est en cours de déplacement */
	private boolean              enExport   = false; /* l'image du PDF est en cours de dessin */
	private FontMetrics          metriques;

	public PanelDiagramme(Controleur ctrl, FramePrincipale frameMere)
	{
		this.ctrl              = ctrl;
		this.frameMere         = frameMere;
		this.rectangles        = new ArrayList<Rectangle>();
		this.indiceSelectionne = -1;
		this.zoom              = 100;

		this.setBackground(Color.WHITE);
		this.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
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
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setRenderingHint( RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON );
		if (!this.enExport) this.dessinerRegle(g2);

		g2.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
		FontMetrics fm = this.getMetriques();

		this.rectangles.clear();



		for (int i = 0; i < this.ctrl.getNbClasses(); i++)
		{
			int xDebut = this.ctrl.getPosXClasse(i);
			int yDebut = this.ctrl.getPosYClasse(i);
			int y      = yDebut;
			int x      = xDebut;

			String              nom                  = this.getTitre(i);
			ArrayList<String>   attributs            = this.ctrl.getAttributsClasse(i);
			ArrayList<String>   methodes             = this.ctrl.getMethodes(i);
			ArrayList<String>   stereotypes          = this.ctrl.getStereotypesClasse(i);
			ArrayList<Boolean>  soulignesAttributs    = this.ctrl.getSoulignementAttributsClasse(i);
			ArrayList<Boolean>  soulignesMethodes     = this.ctrl.getSoulignementMethodesClasse(i);

			int largeur = this.getLargeurClasse(i);

			int hauteur = Math.max(20, 15 * stereotypes.size() + 30 + 20 * (attributs.size() + methodes.size()));
			boolean coupeEnHauteur = false;

			// Fond blanc pour éviter que les classes superposées soient transparentes
			g2.setColor(Color.WHITE);
			g2.fillRect(xDebut, yDebut, largeur, hauteur);
			g2.setColor(this.getForeground());

			if (this.getHauteurVoulue(i) > 0)
			{
				int hauteurVoulue = Math.max(15 * stereotypes.size() + 35, this.getHauteurVoulue(i));
				coupeEnHauteur    = hauteurVoulue < hauteur;
				hauteur           = hauteurVoulue;
			}

			Shape ancienClip = g2.getClip();
			g2.clipRect(xDebut, yDebut, largeur + 1, (coupeEnHauteur ? hauteur - 15 : hauteur) + 1);


			Font anciennePolice = g2.getFont();
			Font policeStereotype = anciennePolice.deriveFont(Font.ITALIC, 11f);
			g2.setFont(policeStereotype);

			FontMetrics fmStereotype = g2.getFontMetrics();

			for (int nbStere = 0; nbStere < stereotypes.size(); nbStere++)
			{
				y += 15;

				String texte = this.couper(
					" <<" + stereotypes.get(nbStere) + ">>",
					fmStereotype,
					largeur - 20
				);

				int largeurTexte = fmStereotype.stringWidth(texte);
				int xStereotype = x + (largeur - largeurTexte) / 2;

				g2.drawString(texte, xStereotype, y);
			}

			g2.setFont(anciennePolice);

			y+=15;
			anciennePolice = g2.getFont();
			Font policeTitre = anciennePolice.deriveFont(Font.BOLD);

			g2.setFont(policeTitre);

			String titre = this.couper(nom, g2.getFontMetrics(), largeur - 20);
			int largeurTitre = g2.getFontMetrics().stringWidth(titre);
			int xTitre = x + (largeur - largeurTitre) / 2;

			g2.drawString(titre, xTitre, y);

			g2.setFont(anciennePolice);
			y += 5;
			g2.drawLine(x, y, x + largeur, y);

			y += 15;
			for (int j = 0; j < attributs.size(); j++)
			{
				if (this.estSurligne(i, 0, j)) this.surligner(g2, x, y, largeur);

				this.dessinerMembre(
					g2,
					this.couper(attributs.get(j), fm, largeur - 20),
					x + 10,
					y,
					j < soulignesAttributs.size() && soulignesAttributs.get(j)
				);

				y += 20;
			}
			y -= 10;
			g2.drawLine(x, y, x + largeur, y);

			y += 15;
			for (int j = 0; j < methodes.size(); j++)
			{
				if (this.estSurligne(i, 1, j)) this.surligner(g2, x, y, largeur);

				this.dessinerMembre(
					g2,
					this.couper(methodes.get(j), fm, largeur - 20),
					x + 10,
					y,
					j < soulignesMethodes.size() && soulignesMethodes.get(j)
				);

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

		this.calculerLiens();

		// Calculer chaque trajet une seule fois pour ce redessin
		this.trajets = new Point[this.ctrl.getNbRelation()][];

		for (int i = 0; i < this.trajets.length; i++)
			this.trajets[i] = this.getTrajet(i);

		this.etiquettes.clear();

		// Dessiner les liens non sélectionnés
		for (int nbRel = 0; nbRel < this.ctrl.getNbRelation(); nbRel++)
			if (nbRel != this.relationSelectionnee)
				this.dessinerLien(g2, nbRel);

		// Dessiner le lien sélectionné en dernier
		if (this.relationSelectionnee >= 0
			&& this.relationSelectionnee < this.ctrl.getNbRelation())
			this.dessinerLien(g2, this.relationSelectionnee);

		this.mettreAJourTaillePreferee();
		g2.dispose();
	}

	/* Largeur des textes à 100 % : une classe garde la même taille à tous les zooms,
	   donc les liens ne sont pas recalculés quand on zoome */
	private FontMetrics getMetriques()
	{
		if (this.metriques == null)
		{
			Graphics2D g = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB).createGraphics();
			g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
			this.metriques = g.getFontMetrics(this.getFont());
			g.dispose();
		}
		return this.metriques;
	}

	/* Un membre de portée classe est souligné, sans son symbole de visibilité */
	private void dessinerMembre(Graphics2D g2, String texte, int x, int y, boolean souligne)
	{
		FontMetrics fm = this.getMetriques();

		g2.drawString(texte, x, y);

		if (souligne)
		{
		    g2.drawLine(
		        x + fm.stringWidth(texte.substring(0, Math.min(2, texte.length()))),
		        y + 2,
		        x + fm.stringWidth(texte),
		        y + 2
		    );
		}
	}

	private void mettreAJourTaillePreferee()
	{
		int maxX = 1500;
		int maxY = 1000;

		for (Rectangle r : this.rectangles)
		{
			maxX = Math.max(maxX, r.x + r.width + 150);
			maxY = Math.max(maxY, r.y + r.height + 150);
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

			int[] membreClique = null;
			for (int i = rectangles.size() - 1; i >= 0; i--) // on parcours a l'envers pour recuperer la classe la plus "haute" du panel ( celle dessiné en dernier)
			{
				if (rectangles.get(i).contains(x, y) || surPoignee(rectangles.get(i), x, y))
				{
					indiceSelectionne = i;
					redimension       = surPoignee(rectangles.get(i), x, y);

					if (redimension) break;

					decalageX = (int) Math.round(x - ctrl.getPosXClasse(i));
					decalageY = (int) Math.round(y - ctrl.getPosYClasse(i));

					int nbStereo  = ctrl.getStereotypesClasse(i).size();
					int nbAttr    = ctrl.getAttributsClasse(i).size();
					int ligneAttr = (int) (y - ctrl.getPosYClasse(i) - 15 * nbStereo - 20) / 20;
					int ligneMeth = (int) (y - ctrl.getPosYClasse(i) - 15 * nbStereo - 25 - 20 * nbAttr) / 20;

					if (y < ctrl.getPosYClasse(i) + 15 * nbStereo + 20) break;

					if (ligneAttr >= 0 && ligneAttr < nbAttr)
						membreClique = new int[] { 0, ctrl.getNumMembreAffiche(i, true, ligneAttr) };
					else if (ligneMeth >= 0)
						membreClique = new int[] { 1, ctrl.getNumMembreAffiche(i, false, ligneMeth) };

					break;
				}
			}

			if (indiceSelectionne == -1)
			{
				/* Lien le plus proche du clic, à 5 pixels au plus, pointillé compris */
				double distanceMin = 5;
				int    nbLiens     = Math.min(ctrl.getNbRelation(), traceur.getNbLiens());

				for (int k = 0; k < nbLiens; k++)
					for (Point[] p : new Point[][] { getTrajet(k), traceur.getTrajetAssociation(k) })
						for (int s = 0; p != null && s < p.length - 1; s++)
						{
							double distance = Line2D.ptSegDist(p[s].x, p[s].y, p[s + 1].x, p[s + 1].y, x, y);
							if (distance > distanceMin) continue;

							distanceMin          = distance;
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
			enGlisse = indiceSelectionne != -1;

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
			enGlisse = false;
			repaint();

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
		if (this.getLargeurVoulue(indice) > 0) return Math.max(40, this.getLargeurVoulue(indice));

		FontMetrics fm      = this.getMetriques();

		/* Le titre est dessiné en gras : on le mesure en gras, avec 2 pixels de marge pour les arrondis du zoom */
		Font        gras    = this.getFont().deriveFont(Font.BOLD);
		int         largeur = 2 + (int) Math.ceil(gras.getStringBounds(this.getTitre(indice),
		                          new FontRenderContext(null, true, true)).getWidth());

		for (String s : this.ctrl.getStereotypesClasse(indice)) largeur = Math.max(largeur, fm.stringWidth(" <<" + s + ">>"));
		for (String a : this.ctrl.getAttributsClasse  (indice)) largeur = Math.max(largeur, fm.stringWidth(a));
		for (String m : this.ctrl.getMethodes         (indice)) largeur = Math.max(largeur, fm.stringWidth(m));

		return largeur + 20;
	}

	private String getTitre(int indice)
	{
		ArrayList<String> predefinis = this.ctrl.getPredefinisClasse(indice);
		return this.ctrl.getNomClasse(indice) + (predefinis.isEmpty() ? "" : " {" + String.join(", ", predefinis) + "}");
	}

	public int getHauteurClasse(int indice)
	{
		if (this.getHauteurVoulue(indice) > 0) return this.getHauteurVoulue(indice);
		return 30 + 15 * this.ctrl.getStereotypesClasse(indice).size()
		          + 20 * (this.ctrl.getAttributsClasse(indice).size()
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
		int max = 0;

		for (int i = 0; i < this.ctrl.getNbClasses(); i++)
			max = Math.max(max, this.getLargeurClasse(i));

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

	/* Recalcule tous les trajets, seulement si une classe ou un lien a changé et pas pendant un glisser */
	private void calculerLiens()
	{
		int[][] liens = new int[this.ctrl.getNbRelation()][];
		for (int i = 0; i < liens.length; i++)
			liens[i] = new int[] { this.ctrl.getIndiceClasseMereRelation(i), this.ctrl.getIndiceClasseFilleRelation(i),
			                       this.ctrl.getIndiceClasseAssociationRelation(i),
			                       "heritage".equals(this.ctrl.getTypeRel(i)) ? 1 : 0 };

		String etat = this.rectangles + Arrays.deepToString(liens);
		if (etat.equals(this.etatTrace)) return;
		if (this.enGlisse && this.rectTraces.size() == this.rectangles.size() && this.traceur.getNbLiens() == liens.length) return;

		this.rectTraces = new ArrayList<Rectangle>(this.rectangles);
		this.traceur.calculer(this.rectTraces, liens);
		this.etatTrace = etat;
	}

	/* Trajet calculé, ou trajet simple si l'une des deux classes est en train de bouger */
	private Point[] getTrajet(int numRel)
	{
		int mere  = this.ctrl.getIndiceClasseMereRelation (numRel);
		int fille = this.ctrl.getIndiceClasseFilleRelation(numRel);
		if (mere < 0 || fille < 0 || numRel >= this.traceur.getNbLiens()) return null;

		Point[] trajet = this.traceur.getTrajet(numRel);

		if (trajet != null && this.estEnPlace(mere) && this.estEnPlace(fille)) return trajet;

		if (mere != fille) return this.calculerTrajetSimple(this.rectangles.get(mere), this.rectangles.get(fille));

		/* Boucle au coin bas droit de la classe */
		Rectangle r = this.rectangles.get(mere);
		int       x = r.x + r.width, y = r.y + r.height;

		return new Point[] { new Point(x - 20, y), new Point(x - 20, y + 40), 
		       new Point(x + 40, y + 40), new Point(x + 40, y - 12), new Point(x, y - 12) };
	}

	private boolean estEnPlace(int indice)
	{
		return this.rectangles.get(indice).equals(this.rectTraces.get(indice));
	}

	/* Deux angles droits, sans tenir compte des autres classes */
	private Point[] calculerTrajetSimple(Rectangle r1, Rectangle r2)
	{
		/* Partie commune aux deux classes, en hauteur et en largeur */
		int haut   = Math.max(r1.y, r2.y);
		int bas    = Math.min(r1.y + r1.height, r2.y + r2.height);
		int gauche = Math.max(r1.x, r2.x);
		int droite = Math.min(r1.x + r1.width, r2.x + r2.width);

		if (haut < bas && gauche < droite) return null; /* classes superposées */

		if (gauche - droite > haut - bas)
		{
			int x1 = (r1.x < r2.x) ? r1.x + r1.width : r1.x;
			int x2 = (r1.x < r2.x) ? r2.x            : r2.x + r2.width;
			int y1 = (haut < bas) ? (haut + bas) / 2 : (int) r1.getCenterY();
			int y2 = (haut < bas) ? (haut + bas) / 2 : (int) r2.getCenterY();
			int xm = (x1 + x2) / 2;

			return new Point[] { new Point(x1, y1), new Point(xm, y1), new Point(xm, y2), new Point(x2, y2) };
		}

		int y1 = (r1.y < r2.y) ? r1.y + r1.height : r1.y;
		int y2 = (r1.y < r2.y) ? r2.y             : r2.y + r2.height;
		int x1 = (gauche < droite) ? (gauche + droite) / 2 : (int) r1.getCenterX();
		int x2 = (gauche < droite) ? (gauche + droite) / 2 : (int) r2.getCenterX();
		int ym = (y1 + y2) / 2;

		return new Point[] { new Point(x1, y1), new Point(x1, ym), new Point(x2, ym), new Point(x2, y2) };
	}

	private void dessinerLien(Graphics2D g2, int numRel)
	{
		Point[] p = this.getTrajet(numRel);
		if (p == null) return;

		float  epaisseur  = (numRel == this.relationSelectionnee) ? 3f : 1f;
		Stroke plein      = new BasicStroke(epaisseur);
		Stroke pointilles = new BasicStroke(epaisseur, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[]{5f, 5f}, 0f);
		int    n          = p.length - 1;
		String type       = this.ctrl.getTypeRel(numRel);

		g2.setStroke("implementation".equals(type) ? pointilles : plein);
		this.dessinerTrajet(g2, p);
		g2.setStroke(plein);

		if ("association".equals(type))
		{
			switch (this.ctrl.getSensRelation(numRel))
			{
				case "versMere"  -> this.dessinerFlecheOuverte(g2, p[1]    , p[0]);
				case "versFille" -> this.dessinerFlecheOuverte(g2, p[n - 1], p[n]);
			}

			this.dessinerEtiquette(g2, this.ctrl.getMultipliciteMereRelation (numRel), p[0], p[1]);
			this.dessinerEtiquette(g2, this.ctrl.getMultipliciteFilleRelation(numRel), p[n], p[n - 1]);
			this.dessinerEtiquette(g2, this.ctrl.getRoleMereRelation         (numRel), p[0], p[1]);
			this.dessinerEtiquette(g2, this.ctrl.getRoleFilleRelation        (numRel), p[n], p[n - 1]);
		}
		else this.dessinerFlechePleine(g2, p[1], p[0]);

		/* Classe-association */
		Point[] asso   = this.traceur.getTrajetAssociation(numRel);
		int     indice = this.ctrl.getIndiceClasseAssociationRelation(numRel);

		/* Classe en train de bouger : pointillé simple, depuis le milieu du lien */
		if (indice != -1 && (!this.estEnPlace(indice) || p != this.traceur.getTrajet(numRel)))
		{
			Point a = p[n / 2], b = p[n / 2 + 1];
			asso = this.calculerTrajetSimple(new Rectangle((a.x + b.x) / 2, (a.y + b.y) / 2, 1, 1), this.rectangles.get(indice));
		}

		if (asso != null && indice != -1)
		{
			g2.setStroke(pointilles);
			this.dessinerTrajet(g2, asso);
		}
		g2.setStroke(new BasicStroke(1));
	}

	private void dessinerTrajet(Graphics2D g2, Point[] p)
	{
		for (int i = 0; i < p.length - 1; i++)
			g2.drawLine(p[i].x, p[i].y, p[i + 1].x, p[i + 1].y);
	}

	/* Ecrit texte à côté du lien, près de bord, à la première place libre */
	private void dessinerEtiquette(Graphics2D g2, String texte, Point bord, Point angle)
	{
		if (texte == null) return;

		int     largeur    = this.getMetriques().stringWidth(texte);
		boolean horizontal = bord.y == angle.y;
		int     sensX      = (angle.x < bord.x) ? -1 : 1;
		int     sensY      = (angle.y < bord.y) ? -1 : 1;

		Rectangle choix    = null;
		int       scoreMin = Integer.MAX_VALUE;

		for (int i = 0; i < 18 && scoreMin > 0; i++)
		{
			int cote = 14 * (i / 2 % 3); /* on s'écarte du lien...        */
			int loin = 25 * (i / 6);     /* ... puis on s'éloigne du bord */
			int x, y; /* coin haut gauche du texte */

			if (horizontal)
			{
				x = (sensX > 0) ? bord.x + 15 + loin : bord.x - 15 - loin - largeur;
				y = (i % 2 == 0) ? bord.y - 16 - cote : bord.y + 3 + cote;
			}
			else
			{
				x = (i % 2 == 0) ? bord.x + 8 : bord.x - 8 - largeur;
				y = (sensY > 0) ? bord.y + 13 + cote + loin : bord.y - 27 - cote - loin;
			}

			Rectangle place = new Rectangle(x, y, largeur, 13);
			int       score = this.compterGenes(place);
			if (score < scoreMin)
			{
				scoreMin = score;
				choix    = place;
			}
		}

		this.etiquettes.add(choix);
		g2.drawString(texte, choix.x, choix.y + 11);
	}

	/* Nombre de textes, de classes et de liens touchés par ce rectangle */
	private int compterGenes(Rectangle place)
	{
		int nb = 0;

		for (Rectangle r : this.etiquettes)
		    if (r.intersects(place))
		        nb += 10;

		for (Rectangle r : this.rectangles)
		    if (r.intersects(place))
		        nb += 10;

		// Utiliser les trajets déjà calculés au début du dessin
		for (int i = 0; i < this.trajets.length; i++)
		{
		    for (Point[] p : new Point[][] {
		        this.trajets[i],
		        this.traceur.getTrajetAssociation(i)
		    })
		    {
		        for (int k = 0; p != null && k < p.length - 1; k++)
		        {
		            if (place.intersectsLine(
		                p[k].x, p[k].y,
		                p[k + 1].x, p[k + 1].y))
		                nb++;
		        }
		    }
		}

		return (place.x < 0 || place.y < 0) ? nb + 10 : nb;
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

	/* Choisit le membre à surligner dans la classe sélectionnée */
	public void montrerMembre(int type, int num)
	{
		this.typeMembre = type;
		this.numMembre  = num;
		this.repaint();
	}

	private boolean estSurligne(int numClasse, int type, int ligne)
	{
		return numClasse == this.indiceSelectionne && type == this.typeMembre && this.numMembre != -1
			&& this.ctrl.getNumMembreAffiche(numClasse, type == 0, ligne) == this.numMembre;
	}

	private void surligner(Graphics2D g2, int x, int y, int largeur)
	{
		g2.setColor(new Color(204, 224, 247));
		g2.fillRect(x + 1, y - 14, largeur - 1, 19);
		g2.setColor(this.getForeground());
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

	public void supprimerTaille(int indice)
	{
		if (indice >= 0 && indice < this.tailles.size())
			this.tailles.remove(indice);
	}

	/*-------------------------------------------------*/
	/* Export : image de l'ensemble du diagramme       */
	/*-------------------------------------------------*/

	private static final int MARGE_EXPORT = 20;

	/* Taille du diagramme entier à 100 %, marges comprises : { largeur, hauteur } */
	public int[] getTailleDiagramme()
	{
		int       ancienZoom       = this.zoom;
		int       ancienneRelation = this.relationSelectionnee;
		Dimension ancienneTaille   = this.getPreferredSize();

		/* Sans sélection, comme dans genererBande, pour que les textes soient placés au même endroit */
		this.zoom                 = 100;
		this.relationSelectionnee = -1;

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

		/* Rôles et multiplicités */
		for (Rectangle r : this.etiquettes)
		{
			largeur = Math.max(largeur, r.x + r.width);
			hauteur = Math.max(hauteur, r.y + r.height);
		}

		for (int i = 0; i < this.ctrl.getNbRelation(); i++)
			for (Point[] trajet : new Point[][] { this.getTrajet(i), this.traceur.getTrajetAssociation(i) })
				for (int k = 0; trajet != null && k < trajet.length; k++)
				{
					largeur = Math.max(largeur, trajet[k].x);
					hauteur = Math.max(hauteur, trajet[k].y);
				}

		this.zoom                 = ancienZoom;
		this.relationSelectionnee = ancienneRelation;
		this.setPreferredSize(ancienneTaille);
		this.revalidate();
		this.repaint();

		return new int[] { largeur + 2 * MARGE_EXPORT, hauteur + 2 * MARGE_EXPORT };
	}

	/* Image du diagramme entier, à 100 % multiplié par echelle, sans la sélection */
	/* Pixels d'une bande horizontale du diagramme, à partir de la ligne y de l'image, sans la sélection */
	public int[] genererBande(int y, int largeur, int hauteur, double echelle)
	{
		int       ancienZoom        = this.zoom;
		int       ancienneSelection = this.indiceSelectionne;
		int       ancienneRelation  = this.relationSelectionnee;
		Dimension ancienneTaille    = this.getPreferredSize();

		this.zoom                 = 100;
		this.indiceSelectionne    = -1;
		this.relationSelectionnee = -1;
		this.enExport             = true;

		BufferedImage image = new BufferedImage(largeur, hauteur, BufferedImage.TYPE_INT_RGB);
		Graphics2D    g     = image.createGraphics();

		g.setColor(Color.WHITE);
		g.fillRect(0, 0, largeur, hauteur);

		g.setColor(this.getForeground());
		g.setFont(this.getFont());

		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,      RenderingHints.VALUE_ANTIALIAS_ON);
		g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g.translate(0, -y);
		g.scale(echelle, echelle);
		g.translate(MARGE_EXPORT, MARGE_EXPORT);

		this.paintComponent(g);
		g.dispose();

		this.zoom                 = ancienZoom;
		this.indiceSelectionne    = ancienneSelection;
		this.relationSelectionnee = ancienneRelation;
		this.enExport             = false;
		this.setPreferredSize(ancienneTaille);
		this.revalidate();
		this.repaint();

		return ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
	}

	private void dessinerRegle(Graphics2D g2)
	{
		final int ECART = 100; // Écart entre deux graduations en pixels (à 100 % de zoom)
		double facteur = this.zoom / 100.0;
		int largeurTotale = (int) Math.ceil(this.getWidth() / facteur);
		int hauteurTotale = (int) Math.ceil(this.getHeight()/ facteur);

		/* On ne dessine que les graduations visibles */
		Rectangle visible = g2.getClipBounds();
		int debutX = 0;
		int debutY = ECART;

		if (visible != null)
		{
			debutX        = Math.max(0, visible.x / ECART - 1) * ECART;
			debutY        = Math.max(1, visible.y / ECART - 1) * ECART;
			largeurTotale = Math.min(largeurTotale, visible.x + visible.width );
			hauteurTotale = Math.min(hauteurTotale, visible.y + visible.height);
		}

		Graphics2D gRegle = (Graphics2D) g2.create();
		gRegle.setColor(Color.BLACK);
		gRegle.setFont(gRegle.getFont().deriveFont(10f));
		gRegle.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

		// Ligne de base de la règle horizontale
		gRegle.drawLine(0, 15, largeurTotale, 15);

		for (int x = debutX; x <= largeurTotale; x += ECART)
		{
			int hauteurTrait = (x % (ECART * 5) == 0) ? 12 : 7;
			gRegle.drawLine(x, 15 - hauteurTrait, x, 15);
			gRegle.drawString(String.valueOf(x), x + 2, 11);
		}
		// Ligne de base de la règle verticale
		gRegle.drawLine(15, 0, 15, hauteurTotale);
		for (int y = debutY; y <= hauteurTotale; y += ECART)
		{
			int largeurTrait = (y % (ECART * 5) == 0) ? 12 : 7;
			gRegle.drawLine(15 - largeurTrait, y, 15, y);

			// Nombre écrit à la verticale, pour tenir à gauche du trait
			String     texte  = String.valueOf(y);
			Graphics2D gTexte = (Graphics2D) gRegle.create();
			gTexte.translate(11, y + 2 + gRegle.getFontMetrics().stringWidth(texte));
			gTexte.rotate(-Math.PI / 2);
			gTexte.drawString(texte, 0, 0);
			gTexte.dispose();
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
}
