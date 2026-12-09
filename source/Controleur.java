package source;

import source.metier.classe.*;
import source.ihm.*;
import source.ihm.FramePrincipale;
import source.metier.lectureEcriture.Lecture;
import source.metier.lectureEcriture.Ecriture;
import java.util.*;

public class Controleur
{
	private FramePrincipale frm;
	private ArrayList<Classe> tabClasse;
	private ArrayList<Relation> tabRelation;

	public Controleur()
	{
		this.frm         = new FramePrincipale(this);
		this.tabClasse   = new ArrayList<Classe>();
		this.tabRelation = new ArrayList<Relation>();
	}

	/* ============================================ */
	/*Méthodes pour récupérer les infos de Classe : */
	/* ============================================ */

	public int    getNbClasses ()                  { return this.tabClasse.size(); }

	public String            getNomClasse          (int numClasse) { return this.tabClasse.get(numClasse).getNom();           }
	public String            getAccessibiliteClasse(int numClasse) { return this.tabClasse.get(numClasse).getAccessibilite(); }
	public String            getTypeClasse         (int numClasse) { return this.tabClasse.get(numClasse).getType();          }
	public ArrayList<Classe> getInterface          (int numClasse) { return this.tabClasse.get(numClasse).getImplemente();    }
	public int               getNbInterfaces       ()              { return this.tabClasse.size();                            }
	public Classe            getClasseHeriter      (int numClasse) { return this.tabClasse.get(numClasse).getHerite();        }
	public String            getStereotype         (int numClasse) { return this.tabClasse.get(numClasse).getStereotype();    }
	public int               getPosXClasse         (int numClasse) { return this.tabClasse.get(numClasse).getPosX();          }
	public int               getPosYClasse         (int numClasse) { return this.tabClasse.get(numClasse).getPosY();          }

	public Classe getClasseParNom (String nom)
	{
		for (Classe classe : this.tabClasse)
		{
			if (classe.getNom().equals(nom)) return classe;
		}

		return null;
	}

	/* ============================================ */
	/*Méthodes pour attribuer des valeurs de Classe : */
	/* ============================================ */

	public void setNomClasse          (int numClasse, String nom)           { this.tabClasse.get(numClasse).setNom(nom);                     this.frm.majIhm(); }
	public void setAccessibiliteClasse(int numClasse, String accessibilite) { this.tabClasse.get(numClasse).setAccessibilite(accessibilite); this.frm.majIhm(); }
	public void setTypeClasse         (int numClasse, String type)          { this.tabClasse.get(numClasse).setType(type);                   this.frm.majIhm(); }
	public void setInterface          (int numClasse, Classe classe)        { this.tabClasse.get(numClasse).addImplemente(classe);           this.frm.majIhm(); }
	public void setStereotype         (int numClasse, String stereotype)    { this.tabClasse.get(numClasse).setStereotype(stereotype);       this.frm.majIhm(); }
	public void setPosXClasse         (int numClasse, int posX)             { this.tabClasse.get(numClasse).setPosX(posX);                   this.frm.majIhm(); }
	public void setPosYClasse         (int numClasse, int posY)             { this.tabClasse.get(numClasse).setPosY(posY);                   this.frm.majIhm(); }

	public void setClasseHeriter(int numClasse, Classe mere)
	{
		if (numClasse < 0 || numClasse >= this.tabClasse.size() || mere == null)
		return;

		Classe fille = this.tabClasse.get(numClasse);

		// Refuse un héritage circulaire.
		for (Classe c = mere; c != null; c = c.getHerite())
		{
			if (c == fille) return;
		}

		for (int i = this.tabRelation.size() - 1; i >= 0; i--)
		{
			Relation r = this.tabRelation.get(i);

			if ("heritage".equals(r.getTypeRel()) && r.getClasseFille() == fille)
			{
				this.tabRelation.remove(i);
			}
		}

		fille.setHeriter(mere);
		this.tabRelation.add(new Relation(mere, fille, null, null, "heritage"));
		this.frm.majIhm();
	}

	/* ====================================================== */
	/*Méthodes pour récupérer les infos d'Attribut de classe: */
	/* ====================================================== */

	private Attribut getAttribut(int numClasse, int numAttribut)
	{
		return this.tabClasse.get(numClasse).getAttribut(numAttribut);
	}

	public ArrayList<String> getAttributsClasse(int numClasse)
	{
		boolean toutAfficher = true;
		ArrayList<String> lst = new ArrayList<String>();
		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			if ( a.getEstVisible() )
				lst.add(a.toString());
			else
				toutAfficher = false;

		if (!toutAfficher)
			lst.add("...");

		return lst;
	}

	public ArrayList<String> getNomAttributsClasse(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			lst.add(a.getNom());
		return lst;
	}

	public String getNomAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getNom();
	}

	public String getTypeAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getType();
	}

	public String getAccessibiliteAttributsClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getAccessibilite();
	}

	public String getValeurInitAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getValeurInit();
	}

	public String getMultipliciteAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getMultiplicite();
	}

	public String getStereotypeAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getStereotype();
	}

	public boolean getEstVisibleAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getEstVisible();
	}

	public void setEstVisibleAttributClasse(boolean estVisible, int numClasse, int numAttribut)
	{
		this.getAttribut(numClasse, numAttribut).setEstVisible(estVisible);
		this.frm.majIhm();
	}

	/* ============================================= */
	/*Méthodes pour récupérer les infos de Méthode : */
	/* ============================================= */

	private Methode getMethode(int numClasse, int numMethode)
	{
		return this.tabClasse.get(numClasse).getMethode(numMethode);
	}

	public boolean getEstVisibleMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getEstVisible();
	}

	public void setEstVisibleMethode(boolean estVisible, int numClasse, int numMethode)
	{
		this.getMethode(numClasse, numMethode).setEstVisible(estVisible);
	}

	public String getNomMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getNom();
	}

	public String getAccessibiliteMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getAccessibilite();
	}

	public String getTypeRenvoiMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getTypeRenvoi();
	}

	public int getNbArgumentsMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getNbArguments();
	}

	public String getStereotypeMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getStereotype();
	}

	/* ========================================================= */
	/*Méthodes pour récupérer les infos de Attriut de méthode: */
	/* ========================================================= */

	public ArrayList<String> getNomsAttributsMethode(int numClasse, int numMethode)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Attribut a : this.getMethode(numClasse, numMethode).getArguments())
			lst.add(a.getNom());
		return lst;
	}

	public String getNomAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		return this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).getNom();
	}

	public boolean getEstVisibleAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		return this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).getEstVisible();
	}

	public void setEstVisibleAttributMethode(boolean estVisible, int numClasse, int numMethode, int numAttribut)
	{
		this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).setEstVisible(estVisible);
	}

	public String getTypeAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		return this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).getType();
	}


	/* ============================================== */
	/*Méthodes pour récupérer les infos de Relation : */
	/* ============================================== */

	public int getIndiceClasseMereRelation(int numRel)
	{
		return this.tabClasse.indexOf(this.tabRelation.get(numRel).getClasseMere());
	}

	public int getIndiceClasseFilleRelation(int numRel)
	{
		return this.tabClasse.indexOf(this.tabRelation.get(numRel).getClasseFille());
	}

	public String getMultipliciteMereRelation(int numRel)
	{
		return this.tabRelation.get(numRel).getMultipliciteClMere();
	}

	public String getMultipliciteFilleRelation(int numRel)
	{
		return this.tabRelation.get(numRel).getMultipliciteClFille();
	}

	public String getTypeRel(int numRel)
	{
		return this.tabRelation.get(numRel).getTypeRel();
	}




	// multiplicté
	// visibilité

	// LIEN RELATION
	public int getNbRelation() { return this.tabRelation.size(); }

	public int[] getPosRelation(int numRel)
	{
		Relation rel = this.tabRelation.get(numRel);

		Classe clMere = rel.getClasseMere();
		Classe clFille = rel.getClasseFille();

		int[] tab = new int[] { clMere.getPosX(), clMere.getPosY(),  clFille.getPosX(), clFille.getPosY() };

		return tab;
	}

	public String ajouterRelation(int indice, String nom, String implementation)
	{
		if (indice < 0 || indice >= this.tabClasse.size())
			return "Sélectionne d’abord une classe.";

		Classe source = this.tabClasse.get(indice);
		Classe cible  = null;

		for (Classe c : this.tabClasse)
		{
			if (c.getNom().equals(nom))
			{
				cible = c;
				break;
			}
		}

		if (cible == null)   return "Classe introuvable : " + nom;
		if (cible == source) return "Choisis une autre classe.";

		if (implementation.equals("interface"))
		{
			if (!"interface".equals(cible.getType()))
				return nom + " n’est pas une interface.";

			if (source.getImplemente().contains(cible))
				return "Cette interface est déjà implémentée.";

			this.setInterface(indice, cible);
			this.tabRelation.add(new Relation(cible, source, null, null, "implementation"));
		}
		else
		{
			this.tabRelation.add(new Relation(source, cible, "1", "1", "multiplicite"));
		}

		this.frm.repaint();
		return null;
	}


	public ArrayList<String> getMethodes(int numClasse)
	{
		boolean toutAfficher = true;
		ArrayList<String> lst = new ArrayList<String>();
		for (Methode m : this.tabClasse.get(numClasse).getMethodes())
			if ( m.getEstVisible() )
				lst.add(m.toString());
			else
				toutAfficher = false;

		if(!toutAfficher)
			lst.add("...");
		return lst;
	}

	public ArrayList<String> getNomInterface(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Classe c : this.tabClasse.get(numClasse).getImplemente())
			lst.add(c.getNom());
		return lst;
	}

	public ArrayList<String> getNomMultiplicite(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		String nomClasse = this.getNomClasse(numClasse);

		for (Relation r : this.tabRelation)
		{
			if (r.getTypeRel().equals("multiplicite") && (r.getClasseMere().getNom().equals(nomClasse) || r.getClasseFille().getNom().equals(nomClasse)))
				lst.add( r.getClasseMere().getNom().equals(nomClasse) ? r.getClasseFille().getNom() : r.getClasseMere().getNom() );
		}
		return lst;
	}

	public ArrayList<String> getNomMethodes(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Methode m : this.tabClasse.get(numClasse).getMethodes())
			lst.add(m.getNom());
		return lst;
	}

	public ArrayList<Classe> getClasse(String nomFichier)
	{
		return Lecture.lireXML(nomFichier);
	}

	public ArrayList<Relation> getRelation(String nomFichier)
	{
		return Lecture.lireXMLRelation(nomFichier, this.tabClasse);
	}

	public void ouvrirFichier(String nomFichier)
	{
		this.tabClasse = Lecture.lireXML(nomFichier);
		this.tabRelation = Lecture.lireXMLRelation(nomFichier, this.tabClasse);

		for (int numClasse = 0; numClasse < this.tabClasse.size(); numClasse++)
			for (int numAttribut = 0; numAttribut < this.tabClasse.get(numClasse).getNbAttributs(); numAttribut++)
				this.setEstVisibleAttributClasse(numAttribut < 3, numClasse, numAttribut);

				for (Relation r : this.tabRelation)
				{
					if ("heritage".equals(r.getTypeRel()) && r.getClasseFille() != null && r.getClasseMere() != null)
						r.getClasseFille().setHeriter(r.getClasseMere());
				}

		this.frm.majIhm();
	}

	public void deplacerClasse(int i, int x, int y)
	{
		this.tabClasse.get(i).setPosX(Math.max(0,x));
		this.tabClasse.get(i).setPosY(Math.max(0,y));
	}

	public void Enregistrer(String nomFichier)
	{
		Ecriture.ecrireXML(nomFichier, this.tabClasse, this.tabRelation);
	}

	public static void main(String[] args)
	{
		new Controleur();
	}
}
