package source.metier.classe;

import java.util.*;

/* L'héritage et les implémentations ne sont pas stockés ici :          */
/* comme dans la DTD, ils sont uniquement décrits par des Relation.      */

public class Classe
{
	/* Position minimale : une classe peut être collée à la règle du diagramme (trait à 15), mais pas dessus */
	private static final int POS_MIN = 17;

	/* ATTRIBUTS  */
	private String              nom;
	private String              visibilite;
	private int                 coordX, coordY;
	private boolean             afficheAttributs;
	private boolean             afficheMethodes;
	private ArrayList<Attribut> attributs;
	private ArrayList<String>   stereotype;
	private ArrayList<String>   predefini;
	private ArrayList<Methode>  methodes;

	/* METHODES  */

	/* Paramètres dans l'ordre de la DTD : attributs XML puis éléments fils */
	public Classe( String nom, String visibilite, int x, int y, boolean afficheAttributs, boolean afficheMethodes,
	               ArrayList<Attribut> attributs, ArrayList<String> stereotype, ArrayList<String> predefini,
	               ArrayList<Methode> methodes )
	{
		this.nom              = nom;
		this.visibilite       = visibilite;
		this.setPosX(x);
		this.setPosY(y);
		this.afficheAttributs = afficheAttributs;
		this.afficheMethodes  = afficheMethodes;
		this.attributs        = (attributs  != null) ? attributs  : new ArrayList<Attribut>();
		this.stereotype       = (stereotype != null) ? stereotype : new ArrayList<String>();
		this.predefini        = (predefini  != null) ? predefini  : new ArrayList<String>();
		this.methodes         = (methodes   != null) ? methodes   : new ArrayList<Methode>();
	}

	/* Valeurs par défaut de la DTD */
	public Classe(String nom)
	{
		this(nom, "public", 0, 0, true, true, null, null, null, null);
	}

	public String              getNom()              { return this.nom;              }
	public String              getVisibilite()       { return this.visibilite;       }
	public int                 getPosX()             { return this.coordX;           }
	public int                 getPosY()             { return this.coordY;           }
	public boolean             getAfficheAttributs() { return this.afficheAttributs; }
	public boolean             getAfficheMethodes()  { return this.afficheMethodes;  }
	public ArrayList<Attribut> getAttributs()        { return this.attributs;        }
	public ArrayList<String>   getStereotype()       { return this.stereotype;       }
	public ArrayList<String>   getPredefini()        { return this.predefini;        }
	public ArrayList<Methode>  getMethodes()         { return this.methodes;         }
	public int                 getNbAttributs()      { return this.attributs.size(); }
	public int                 getNbMethodes()       { return this.methodes.size();  }
	public Attribut            getAttribut(int i)    { return this.attributs.get(i); }
	public Methode             getMethode(int i)     { return this.methodes.get(i);  }


	public void setNom(String nom)                          { this.nom              = nom;              }
	public void setVisibilite(String visibilite)            { this.visibilite       = visibilite;       }
	public void setPosX(int x)                              { this.coordX           = Math.max(POS_MIN, x); }
	public void setPosY(int y)                              { this.coordY           = Math.max(POS_MIN, y); }
	public void setAfficheAttributs(boolean affiche)        { this.afficheAttributs = affiche;          }
	public void setAfficheMethodes(boolean affiche)         { this.afficheMethodes  = affiche;          }
	public void setAttributs(ArrayList<Attribut> attributs) { this.attributs        = attributs;        }
	public void setMethodes(ArrayList<Methode> methodes)    { this.methodes         = methodes;         }

	public void ajouterAttribut(String nomAttribut)
	{
		this.attributs.add(new Attribut(nomAttribut));
	}

	public void supprimerAttribut(int numAttribut)
	{
		this.attributs.remove(numAttribut);
	}

	public void ajouterMethode(String nomMethode)
	{
		this.methodes.add(new Methode(nomMethode));
	}

	public void supprimerMethode(int numMethode)
	{
		this.methodes.remove(numMethode);
	}

	public void ajouterStereotype(String nom)
	{
		if (!this.stereotype.contains(nom.trim())) this.stereotype.add(nom.trim());
	}

	public void supprimerStereotype(int stereotype)
	{
		this.stereotype.remove(stereotype);
	}

	public void ajouterPredefini(String nom)
	{
		if (!this.predefini.contains(nom.trim())) this.predefini.add(nom.trim());
	}

	public void supprimerPredefini(int predefini)
	{
		this.predefini.remove(predefini);
	}

	public String toString()
	{
		String sRet = "===== " + visibilite + " " + nom + " =====\n";

		sRet += "Position : (" + coordX + ", " + coordY + ")\n";
		sRet += "Stéréotypes : " + stereotype + "   Prédéfinis : " + predefini + "\n";

		sRet += "Attributs" + (afficheAttributs ? "" : " (masqués)") + " :\n";
		if ( attributs.isEmpty() ) sRet += "   aucun\n";
		else for ( Attribut a : attributs ) sRet += "   " + a + "\n";

		sRet += "Méthodes" + (afficheMethodes ? "" : " (masquées)") + " :\n";
		if ( methodes.isEmpty() ) sRet += "   aucune\n";
		else for ( Methode m : methodes ) sRet += "   " + m + "\n";

		return sRet;
	}
}
