package source.ihm.panel;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.*;

/* Calcule le trajet des liens sur une grille : segments horizontaux ou verticaux, qui contournent
   les classes, ne se superposent pas et se croisent le moins possible.
   Ne connaît que des rectangles et des indices, aucun objet métier. */
public class TraceurLiens
{
	private static final int PAS       = 10; /* écart entre deux lignes de la grille, en pixels */
	private static final int MARGE     = 14; /* distance minimale entre un lien et une classe   */
	private static final int BORD      = 20; /* pas de lien sur la règle                        */
	private static final int NB_ESSAIS = 8;
	private static final int DUREE_MAX = 400; /* plus de nouvel essai après ce délai, en ms     */
	private static final int CASES_MAX = 4_000_000; /* taille maximale de la grille */
	private static final int VIDE_MAX = 400; /* espace vide gardé entre deux classes */

	private static final int COUT_PAS        = 10;
	private static final int COUT_VIRAGE     = 60;
	private static final int COUT_CROISEMENT = 600;
	private static final int COUT_VOISIN     = 12; /* longer un autre lien de trop près */
	private static final int COUT_SERRE      = 90; /* s'accrocher juste à côté d'un autre lien */

	/* Directions : 0 droite, 1 bas, 2 gauche, 3 haut. Paire : horizontale, impaire : verticale */
	private static final int[] DX = { 1, 0, -1, 0 };
	private static final int[] DY = { 0, 1, 0, -1 };

	private ArrayList<Rectangle> classes;
	private int[][]              liens;    /* { mère, fille, classe-association ou -1, 1 si héritage } */

	private int         nbCol, nbLig;
	private boolean[]   bloque;            /* case trop proche d'une classe                    */
	private int[][]     passage;           /* [0] liens horizontaux, [1] verticaux, par case   */
	private int[]       cout;
	private int[]       origine;
	private long        fin;               /* heure à laquelle on arrête de chercher */
	private int[]       cible;             /* coût d'arrivée + 1 par état, 0 si pas une arrivée */

	private int[]              etatsTouches;                       /* états modifiés par la recherche */
	private int                nbTouches;
	private ArrayList<Integer> cibles = new ArrayList<Integer>();  /* états mis dans cible            */

	private ArrayList<Point>[] chemins;    /* de la classe fille à la classe mère              */
	private Point[][]          trajets;    /* liens, puis pointillés des classes-associations  */

	/* ================================================= */
	/* Résultat                                          */
	/* ================================================= */

	/* Points du lien, de la classe mère à la classe fille. null si aucun passage */
	public Point[] getTrajet(int numLien) { return this.trajets[numLien]; }

	/* Points du pointillé, du lien à la classe-association */
	public Point[] getTrajetAssociation(int numLien) { return this.trajets[this.liens.length + numLien]; }

	public int getNbLiens() { return (this.liens == null) ? 0 : this.liens.length; }

	/* ================================================= */
	/* Calcul de tous les liens                          */
	/* ================================================= */

	public void calculer(ArrayList<Rectangle> classes, int[][] liens)
	{
		ArrayList<int[]> videsX = this.trouverVides(classes, true );
		ArrayList<int[]> videsY = this.trouverVides(classes, false);

		/* Les liens sont calculés comme si les grands espaces vides n'existaient pas */
		this.classes = new ArrayList<Rectangle>();
		for (Rectangle r : classes)
			this.classes.add(new Rectangle(this.sansVides(r.x, videsX), this.sansVides(r.y, videsY), r.width, r.height));

		this.liens   = liens;
		this.creerGrille();

		this.fin = System.currentTimeMillis() + DUREE_MAX;
		ArrayList<Integer> ordre     = this.ordreDepart();
		Point[][]          meilleur  = null;
		long               coutMin   = Long.MAX_VALUE;

		/* Le premier lien tracé a le meilleur passage : on recommence en commençant par ceux qui gênent */
		for (int essai = 0; essai < NB_ESSAIS && coutMin > 0; essai++)
		{
			if (essai > 0 && System.currentTimeMillis() > this.fin) break;

			ArrayList<Integer> genants = new ArrayList<Integer>();
			long               total   = this.tracerTout(ordre, genants);

			if (total < coutMin)
			{
				coutMin  = total;
				meilleur = this.trajets;
			}

			if (genants.isEmpty()) break;

			ordre.removeAll(genants);
			ordre.addAll(0, genants);
		}

		if (meilleur != null) this.trajets = meilleur;

		for (Point[] trajet : this.trajets)
			for (int k = 0; trajet != null && k < trajet.length; k++)
				trajet[k] = new Point(this.avecVides(trajet[k].x, videsX), this.avecVides(trajet[k].y, videsY));
	}

	/* Espaces sans aucune classe : { position, longueur à retirer } */
	private ArrayList<int[]> trouverVides(ArrayList<Rectangle> classes, boolean horizontal)
	{
		ArrayList<int[]> vides = new ArrayList<int[]>();
		ArrayList<int[]> bords = new ArrayList<int[]>();
		int              fin   = 0;

		for (Rectangle r : classes)
			bords.add(horizontal ? new int[] { r.x, r.x + r.width } : new int[] { r.y, r.y + r.height });

		bords.sort(Comparator.comparingInt(b -> b[0]));

		for (int[] b : bords)
		{
			if (b[0] - fin > VIDE_MAX)
				vides.add(new int[] { fin + VIDE_MAX / 2, (b[0] - fin - VIDE_MAX) / PAS * PAS });

			fin = Math.max(fin, b[1]);
		}

		return vides;
	}

	private int sansVides(int position, ArrayList<int[]> vides)
	{
		int resultat = position;
		for (int[] v : vides) if (position > v[0]) resultat -= v[1];
		return resultat;
	}

	private int avecVides(int position, ArrayList<int[]> vides)
	{
		for (int[] v : vides) if (position > v[0]) position += v[1];
		return position;
	}

	private void creerGrille()
	{
		int xMax = 0;
		int yMax = 0;

		for (Rectangle r : this.classes)
		{
			xMax = Math.max(xMax, r.x + r.width );
			yMax = Math.max(yMax, r.y + r.height);
		}

		/* Le diagramme n'est pas limité, seulement la grille : au-delà, les liens ont un trajet simple */
		int lignes = yMax / PAS + 15;
		this.nbCol = Math.min(xMax / PAS + 15, CASES_MAX / Math.min(lignes, 2000));
		this.nbLig = Math.min(lignes, CASES_MAX / this.nbCol);
		this.bloque  = new boolean[this.nbCol * this.nbLig];
		this.cout    = new int[this.bloque.length * 4];
		this.origine = new int[this.bloque.length * 4];
		this.cible   = new int[this.bloque.length * 4];

		this.etatsTouches = new int[this.bloque.length * 4];
		this.nbTouches    = 0;
		Arrays.fill(this.cout, Integer.MAX_VALUE);

		this.bloquer(new Rectangle(0, 0, BORD - 1, this.nbLig * PAS));
		this.bloquer(new Rectangle(0, 0, this.nbCol * PAS, BORD - 1));

		for (Rectangle r : this.classes)
			this.bloquer(new Rectangle(r.x - MARGE + 1, r.y - MARGE + 1, r.width + 2 * MARGE - 2, r.height + 2 * MARGE - 2));

		for (int i = 0; i < this.liens.length; i++)
			if (this.estBoucle(i))
			{
				Point[] p = this.calculerBoucle(i);
				this.bloquer(new Rectangle(p[0].x - 8, p[4].y - 8, p[2].x - p[0].x + 16, p[2].y - p[4].y + 16));
			}
	}

	private void bloquer(Rectangle r)
	{
		for (int y = Math.max(0, (r.y + PAS - 1) / PAS); y < this.nbLig && y * PAS <= r.y + r.height; y++)
			for (int x = Math.max(0, (r.x + PAS - 1) / PAS); x < this.nbCol && x * PAS <= r.x + r.width; x++)
				this.bloque[y * this.nbCol + x] = true;
	}

	/* Héritages d'abord (ils partagent leur flèche), puis du plus court au plus long */
	private ArrayList<Integer> ordreDepart()
	{
		ArrayList<Integer> ordre = new ArrayList<Integer>();

		for (int i = 0; i < this.liens.length; i++)
			if (!this.estBoucle(i) && this.estDansGrille(this.liens[i][0]) && this.estDansGrille(this.liens[i][1])) ordre.add(i);

		ordre.sort(Comparator.comparingInt(i -> this.distance(i) - 100000 * this.liens[i][3]));
		return ordre;
	}

	private boolean estDansGrille(int numClasse)
	{
		if (numClasse < 0) return false;

		Rectangle r = this.classes.get(numClasse);
		return r.x / PAS + r.width / PAS + 10 < this.nbCol && r.y / PAS + r.height / PAS + 10 < this.nbLig;
	}

	/* Lien d'une classe vers elle-même */
	private boolean estBoucle(int numLien)
	{
		return this.liens[numLien][0] == this.liens[numLien][1] && this.liens[numLien][0] >= 0;
	}

	private int distance(int numLien)
	{
		Rectangle a = this.classes.get(this.liens[numLien][0]);
		Rectangle b = this.classes.get(this.liens[numLien][1]);

		return (int) (Math.abs(a.getCenterX() - b.getCenterX()) + Math.abs(a.getCenterY() - b.getCenterY()));
	}

	/* Trace les liens dans cet ordre. Renvoie le coût total, 0 si aucun croisement.
	   Remplit genants avec les liens qui croisent ou qui n'ont pas trouvé de passage */
	@SuppressWarnings("unchecked")
	private long tracerTout(ArrayList<Integer> ordre, ArrayList<Integer> genants)
	{
		int  n     = this.liens.length;
		long total = 0;

		this.passage = new int[2][this.bloque.length];
		this.chemins = new ArrayList[n];
		this.trajets = new Point[2 * n][];

		for (int i : ordre)
		{
			if (System.currentTimeMillis() > this.fin + 15_000) break; /* les liens restants auront un trajet simple */
			int nb = this.tracerLien(i);
			if (nb != 0) genants.add(i);
			total += (nb < 0) ? 1000 : nb;
		}

		for (int i = 0; i < n; i++)
		{
			boolean boucle = this.estBoucle(i);
			if (boucle) this.trajets[i] = this.calculerBoucle(i);

			if ((boucle || this.chemins[i] != null) && this.estDansGrille(this.liens[i][2]))
			{
				int nb = this.tracerAssociation(i);
				total += (nb < 0) ? 1000 : nb;
			}
		}

		return total;
	}

	/* ================================================= */
	/* Calcul d'un lien                                  */
	/* ================================================= */

	/* Renvoie le nombre de croisements, -1 si aucun passage */
	private int tracerLien(int numLien)
	{
		int     mere      = this.liens[numLien][0];
		boolean rejoindre = false;
		this.viderCibles();

		/* Flèche commune : un héritage s'arrête dès qu'il rejoint un autre héritage de la même mère */
		if (this.liens[numLien][3] == 1)
			for (int i = 0; i < this.liens.length; i++)
				if (this.chemins[i] != null && this.liens[i][3] == 1 && this.liens[i][0] == mere)
				{
					rejoindre = true;
					for (int k = 1; k < this.chemins[i].size() - 1; k++)
					{
						int c = this.getCase(this.chemins[i].get(k));
						if (this.bloque[c] || this.passage[0][c] + this.passage[1][c] != 1) continue;

						for (int d = 0; d < 4; d++) this.ajouterCible(c * 4 + d, 1);
					}
				}

		if (!rejoindre) this.ajouterPorts(mere, true, null);

		PriorityQueue<Long> file = this.nouvelleRecherche();
		this.ajouterPorts(this.liens[numLien][1], false, file);

		ArrayList<Point> chemin = this.chercher(file);
		if (chemin == null) return -1;

		chemin.add(0, this.getBord(this.liens[numLien][1], chemin.get(0)));

		int nbCroisements = this.occuper(chemin);
		if (!rejoindre)
		{
			chemin.add(this.getBord(mere, chemin.get(chemin.size() - 1)));
		}
		else
		{
			/* La fin du trajet est celle du lien rejoint */
			Point jonction = chemin.get(chemin.size() - 1);
			for (int i = 0; i < this.liens.length; i++)
				if (this.chemins[i] != null && this.liens[i][3] == 1 && this.liens[i][0] == mere)
				{
					int k = this.chemins[i].indexOf(jonction);
					if (k == -1) continue;

					chemin.addAll(this.chemins[i].subList(k + 1, this.chemins[i].size()));
					break;
				}
		}

		this.chemins[numLien] = chemin;

		ArrayList<Point> inverse = new ArrayList<Point>(chemin);
		Collections.reverse(inverse);
		this.trajets[numLien] = this.simplifier(inverse);
		return nbCroisements;
	}

	/* Pointillé entre le lien et sa classe-association */
	private int tracerAssociation(int numLien)
	{
		ArrayList<Point>    lien   = this.chemins[numLien];
		Point[]             boucle = this.estBoucle(numLien) ? this.trajets[numLien] : null;
		PriorityQueue<Long> file   = this.nouvelleRecherche();

		this.viderCibles();
		this.ajouterPorts(this.liens[numLien][2], true, null);

		if (boucle != null) this.ajouterDepartsBoucle(boucle, file);

		/* Départ : un point du lien sans virage ni croisement, le plus près possible du milieu */
		for (int k = 1; boucle == null && k < lien.size() - 1; k++)
		{
			int c = this.getCase(lien.get(k));
			if (this.bloque[c] || this.passage[0][c] + this.passage[1][c] != 1) continue;

			for (int d = 0; d < 4; d++)
				if (this.passage[d & 1][c] == 0)
					this.proposer(file, c * 4 + d, Math.abs(2 * k - lien.size()) * COUT_PAS, -1);
		}

		ArrayList<Point> chemin = this.chercher(file);
		if (chemin == null) return -1;

		int nbCroisements = this.occuper(chemin);
		if (boucle == null) nbCroisements--; /* le point de départ touche forcément le lien */
		else
		{
			Point p = chemin.get(0);
			chemin.add(0, new Point(Math.min(p.x, boucle[2].x), Math.min(p.y, boucle[2].y)));
		}

		chemin.add(this.getBord(this.liens[numLien][2], chemin.get(chemin.size() - 1)));
		this.trajets[this.liens.length + numLien] = this.simplifier(chemin);
		return Math.max(0, nbCroisements);
	}

	/* Départs possibles du pointillé : à droite et en dessous de la boucle */
	private void ajouterDepartsBoucle(Point[] boucle, PriorityQueue<Long> file)
	{
		int droite = (boucle[2].x + 8) / PAS + 1;
		int bas    = (boucle[2].y + 8) / PAS + 1;

		for (int y = boucle[3].y / PAS + 1; y * PAS < boucle[2].y; y++)
			this.ajouterPort(droite, y, 0, 0, false, file);

		for (int x = boucle[1].x / PAS + 1; x * PAS < boucle[2].x; x++)
			this.ajouterPort(x, bas, 1, 0, false, file);
	}

	/* Boucle en bas à droite de la classe. Plus grande si la classe en a déjà une */
	private Point[] calculerBoucle(int numLien)
	{
		Rectangle r    = this.classes.get(this.liens[numLien][0]);
		int       rang = 0;

		for (int i = 0; i < numLien; i++)
			if (this.liens[i][0] == this.liens[numLien][0] && this.liens[i][1] == this.liens[numLien][0]) rang++;

		int x = r.x + r.width;
		int y = r.y + r.height;
		int e = 10 * rang;

		/* La boucle reste accrochée à la classe, même petite */
		int xBas    = Math.max(r.x + 4, x - 20 - e);
		int yDroite = Math.max(r.y + 4, y - 12 - e);

		return new Point[] { new Point(xBas      , y      ), new Point(xBas, y + 40 + e), new Point(x + 40 + e, y + 40 + e),
		                     new Point(x + 40 + e, yDroite), new Point(x   , yDroite   ) };
	}

	/* ================================================= */
	/* Points d'accroche sur le bord des classes         */
	/* ================================================= */

	/* Ajoute toutes les accroches libres de la classe, en arrivée ou en départ. Le milieu des côtés est préféré */
	private void ajouterPorts(int numClasse, boolean arrivee, PriorityQueue<Long> file)
	{
		Rectangle r = this.classes.get(numClasse);

		int haut   = Math.floorDiv(r.y - MARGE, PAS);
		int gauche = Math.floorDiv(r.x - MARGE, PAS);
		int bas    = (r.y + r.height + MARGE + PAS - 1) / PAS;
		int droite = (r.x + r.width  + MARGE + PAS - 1) / PAS;

		for (int x = (r.x + 8 + PAS - 1) / PAS; x * PAS <= r.x + r.width - 8; x++)
		{
			int ecart = (int) Math.abs(x * PAS - r.getCenterX()) / PAS * 3;
			this.ajouterPort(x, haut, 3, ecart, arrivee, file);
			this.ajouterPort(x, bas , 1, ecart, arrivee, file);
		}

		for (int y = (r.y + 8 + PAS - 1) / PAS; y * PAS <= r.y + r.height - 8; y++)
		{
			int ecart = (int) Math.abs(y * PAS - r.getCenterY()) / PAS * 3;
			this.ajouterPort(gauche, y, 2, ecart, arrivee, file);
			this.ajouterPort(droite, y, 0, ecart, arrivee, file);
		}
	}

	/* sortie : direction qui s'éloigne de la classe */
	private void ajouterPort(int x, int y, int sortie, int ecart, boolean arrivee, PriorityQueue<Long> file)
	{
		if (x < 0 || y < 0 || x >= this.nbCol || y >= this.nbLig) return;

		int c = y * this.nbCol + x;
		if (this.bloque[c] || this.passage[0][c] + this.passage[1][c] != 0) return;

		/* Deux liens accrochés trop près mélangeraient leurs rôles et multiplicités */
		for (int k = -3; k <= 3; k++)
		{
			int vx = x + k * Math.abs(DY[sortie]);
			int vy = y + k * Math.abs(DX[sortie]);
			if (vx >= 0 && vy >= 0 && vx < this.nbCol && vy < this.nbLig && this.passage[sortie & 1][vy * this.nbCol + vx] > 0)
			{
				ecart += COUT_SERRE;
				break;
			}
		}

		if (arrivee) this.ajouterCible(c * 4 + (sortie + 2) % 4, ecart + 1);
		else         this.proposer(file, c * 4 + sortie, ecart, -1);
	}

	/* Point du bord de la classe en face de p */
	private Point getBord(int numClasse, Point p)
	{
		Rectangle r = this.classes.get(numClasse);
		return new Point(Math.max(r.x, Math.min(p.x, r.x + r.width)), Math.max(r.y, Math.min(p.y, r.y + r.height)));
	}

	/* ================================================= */
	/* Recherche du trajet le moins cher (A*)            */
	/* ================================================= */

	private PriorityQueue<Long> nouvelleRecherche()
	{
		while (this.nbTouches > 0) this.cout[this.etatsTouches[--this.nbTouches]] = Integer.MAX_VALUE;
		return new PriorityQueue<Long>();
	}

	/* Un état = une case et la direction dans laquelle on la traverse */
	private void proposer(PriorityQueue<Long> file, int etat, int nouveauCout, int precedent)
	{
		if (nouveauCout >= this.cout[etat]) return;

		if (this.cout[etat] == Integer.MAX_VALUE) this.etatsTouches[this.nbTouches++] = etat;

		this.cout   [etat] = nouveauCout;
		this.origine[etat] = precedent;

		file.add(((long) (nouveauCout + this.estimer(etat / 4)) << 32) | etat);
	}

	private int xMinCible, xMaxCible, yMinCible, yMaxCible;

	/* Coût minimal pour atteindre la zone d'arrivée */
	private int estimer(int c)
	{
		int x = c % this.nbCol;
		int y = c / this.nbCol;

		return COUT_PAS * (Math.max(0, Math.max(this.xMinCible - x, x - this.xMaxCible))
		                 + Math.max(0, Math.max(this.yMinCible - y, y - this.yMaxCible)));
	}

	private void calculerZoneCible()
	{
		this.xMinCible = this.yMinCible = Integer.MAX_VALUE;
		this.xMaxCible = this.yMaxCible = -1;

		for (int e : this.cibles)
		{
			int x = e / 4 % this.nbCol;
			int y = e / 4 / this.nbCol;

			this.xMinCible = Math.min(this.xMinCible, x);
			this.xMaxCible = Math.max(this.xMaxCible, x);
			this.yMinCible = Math.min(this.yMinCible, y);
			this.yMaxCible = Math.max(this.yMaxCible, y);
		}
	}

	private ArrayList<Point> chercher(PriorityQueue<Long> departs)
	{
		this.calculerZoneCible();
		if (this.xMaxCible == -1) return null;

		/* Les départs ont été ajoutés avant de connaître l'arrivée : on refait leur estimation */
		PriorityQueue<Long> file = new PriorityQueue<Long>();
		for (long l : departs)
			file.add(((long) (this.cout[(int) l] + this.estimer((int) l / 4)) << 32) | (int) l);

		int coutFin = Integer.MAX_VALUE;
		int etatFin = -1;

		while (!file.isEmpty())
		{
			long l    = file.poll();
			int  etat = (int) l;
			int  c    = etat / 4;
			int  g    = this.cout[etat];

			if ((l >> 32) >= coutFin) break;
			if ((l >> 32) > g + this.estimer(c)) continue; /* remplacé par moins cher */

			if (this.cible[etat] > 0 && g + this.cible[etat] < coutFin)
			{
				coutFin = g + this.cible[etat];
				etatFin = etat;
			}

			boolean croise = this.passage[0][c] + this.passage[1][c] > 0 && this.origine[etat] != -1;

			for (int d = 0; d < 4; d++)
			{
				if (d == (etat + 2) % 4) continue;          /* pas de demi-tour       */
				if (d != etat % 4 && (croise || this.origine[etat] == -1)) continue; /* pas de virage ici */

				int x = c % this.nbCol + DX[d];
				int y = c / this.nbCol + DY[d];
				if (x < 0 || y < 0 || x >= this.nbCol || y >= this.nbLig) continue;

				int     suivante = y * this.nbCol + x;
				boolean arrivee  = this.cible[suivante * 4 + d] > 0;

				if (this.bloque[suivante]) continue;
				if (!arrivee && this.passage[d & 1][suivante] > 0) continue; /* superposition */

				int prix = g + COUT_PAS + (d != etat % 4 ? COUT_VIRAGE : 0);
				if (!arrivee && this.passage[1 - (d & 1)][suivante] > 0) prix += COUT_CROISEMENT;
				if (this.longeUnLien(x, y, d)) prix += COUT_VOISIN;

				this.proposer(file, suivante * 4 + d, prix, etat);
			}
		}

		if (etatFin == -1) return null;

		ArrayList<Point> chemin = new ArrayList<Point>();
		for (int e = etatFin; e != -1; e = this.origine[e])
			chemin.add(0, new Point(e / 4 % this.nbCol * PAS, e / 4 / this.nbCol * PAS));

		return chemin;
	}

	private void ajouterCible(int etat, int valeur)
	{
		this.cible[etat] = valeur;
		this.cibles.add(etat);
	}

	private void viderCibles()
	{
		for (int e : this.cibles) if (e < this.cible.length) this.cible[e] = 0;
		this.cibles.clear();
	}

	private boolean longeUnLien(int x, int y, int d)
	{
		int dx = DY[d];
		int dy = DX[d];

		for (int s = -1; s <= 1; s += 2)
		{
			int vx = x + s * dx;
			int vy = y + s * dy;
			if (vx >= 0 && vy >= 0 && vx < this.nbCol && vy < this.nbLig && this.passage[d & 1][vy * this.nbCol + vx] > 0) return true;
		}
		return false;
	}

	/* ================================================= */
	/* Outils                                            */
	/* ================================================= */

	private int getCase(Point p)
	{
		int x = Math.max(0, Math.min(this.nbCol - 1, p.x / PAS));
		int y = Math.max(0, Math.min(this.nbLig - 1, p.y / PAS));
		return y * this.nbCol + x;
	}

	/* Réserve les cases du trajet et renvoie le nombre de liens croisés */
	private int occuper(ArrayList<Point> chemin)
	{
		int nb = 0;

		for (int i = 0; i < chemin.size(); i++)
		{
			Point   p = chemin.get(i);
			int     c = this.getCase(p);
			boolean h = (i > 0 && chemin.get(i - 1).y == p.y) || (i < chemin.size() - 1 && chemin.get(i + 1).y == p.y);
			boolean v = (i > 0 && chemin.get(i - 1).x == p.x) || (i < chemin.size() - 1 && chemin.get(i + 1).x == p.x);

			if (i < chemin.size() - 1 && this.passage[0][c] + this.passage[1][c] > 0) nb++;

			if (h) this.passage[0][c]++;
			if (v) this.passage[1][c]++;
		}
		return nb;
	}

	/* Ne garde que le début, les virages et la fin */
	private Point[] simplifier(ArrayList<Point> chemin)
	{
		ArrayList<Point> lst = new ArrayList<Point>();

		for (Point p : chemin)
		{
			int n = lst.size();
			if (n > 0 && lst.get(n - 1).equals(p)) continue;

			if (n > 1 && ((lst.get(n - 2).x == lst.get(n - 1).x && lst.get(n - 1).x == p.x)
			           || (lst.get(n - 2).y == lst.get(n - 1).y && lst.get(n - 1).y == p.y)))
				lst.remove(n - 1);

			lst.add(p);
		}
		return lst.toArray(new Point[0]);
	}
}
