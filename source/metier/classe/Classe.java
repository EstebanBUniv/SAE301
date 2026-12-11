package source.metier.classe;

import java.util.*;

public class Classe
{
	/* ATTRIBUTS  */
	private String              nom;
	private String              visibilite;
	private ArrayList<Attribut> attributs;
	private ArrayList<Methode>  methodes;
	private Classe              herite;
	private ArrayList<Classe>   implemente;
	private ArrayList<String>   stereotype;
	private ArrayList<String>   predefini;
	private int                 coordX, coordY;

	/* METHODES  */
	public Classe( String nom, String visibilite, ArrayList<Attribut> attributs,
	ArrayList<Methode> methodes, Classe herite, ArrayList<Classe> implemente,
	ArrayList<String> stereotype, ArrayList<String> predefini, int x, int y )
	{
		this.nom        = nom;
		this.visibilite = visibilite;
		this.attributs  = (attributs  != null) ? attributs  : new ArrayList<Attribut>();
		this.methodes   = (methodes   != null) ? methodes   : new ArrayList<Methode>();
		this.herite     = herite;
		this.implemente = (implemente != null) ? implemente : new ArrayList<Classe>();
		this.stereotype = (stereotype != null) ? stereotype : new ArrayList<String>();
		this.predefini  = (predefini  != null) ? predefini  : new ArrayList<String>();
		this.coordX     = x;
		this.coordY     = y;
	}

	public Classe(String nom)
	{
		this(nom, "public", null, null, null, null, null, null, 0, 0);
	}

	public String              getNom()           { return this.nom;              }
	public String              getVisibilite()    { return this.visibilite;       }
	public ArrayList<Attribut> getAttributs()     { return this.attributs;        }
	public ArrayList<Methode>  getMethodes()      { return this.methodes;         }
	public Classe              getHerite()        { return this.herite;           }
	public ArrayList<Classe>   getImplemente()    { return this.implemente;       }
	public ArrayList<String>   getStereotype()    { return this.stereotype;       }
	public ArrayList<String>   getPredefini()     { return this.predefini;        }
	public int                 getPosX()          { return this.coordX;           }
	public int                 getPosY()          { return this.coordY;           }
	public int                 getNbAttributs()   { return this.attributs.size(); }
	public int                 getNbMethodes()    { return this.methodes.size();  }
	public Attribut            getAttribut(int i) { return this.attributs.get(i); }
	public Methode             getMethode(int i)  { return this.methodes.get(i);  }


	public void setNom(String nom)                          { this.nom = nom;               }
	public void setVisibilite(String visibilite)            { this.visibilite = visibilite; }
	public void setAttributs(ArrayList<Attribut> attributs) { this.attributs = attributs;   }
	public void setMethodes(ArrayList<Methode> methodes)    { this.methodes = methodes;     }
	public void setHeriter(Classe classe)                   { this.herite = classe;         }
	public void addImplemente(Classe classe)                { this.implemente.add(classe);  }
	public void addStereotype(String stereotype)            { this.stereotype.add(stereotype); }
	public void addPredefini(String predefini)              { this.predefini.add(predefini);   }
	public void setPosX(int x)                              { this.coordX = x;              }
	public void setPosY(int y)                              { this.coordY = y;              }
	
	public void supprimerAttribut(int numAttribut)
	{
		this.attributs.remove(numAttribut);
	}
	
	public void supprimerMethode(int numAttribut)
	{
		this.methodes.remove(numAttribut);
	}
	
	public void supprimerHeritage()
	{
		this.herite = null;
	}
	
	public void ajouterMethode(String nomMethode)
	{
		this.methodes.add(new Methode(nomMethode));
	}
	
	public void ajouterAttribut(String nomAttribut)
	{
		this.attributs.add(new Attribut(nomAttribut));
	}
	
	public void ajouterStereotype(String nom)
	{
		this.stereotype.add(nom);
	}
	
	public void supprimerStereotype(int stereotype)
	{
		this.stereotype.remove(stereotype);
	}
	
	public String toString()
	{
		String sRet = "===== " + visibilite + " " + nom;

		if ( herite != null ) sRet += " extends " + herite.getNom();

		if ( !implemente.isEmpty() )
		{
			sRet += " implements ";
			for ( int cpt = 0; cpt < implemente.size(); cpt++ )
			{
				if ( cpt > 0 ) sRet += ", ";
				sRet += implemente.get(cpt).getNom();
			}
		}

		sRet += " =====\n";
		sRet += "Position : (" + coordX + ", " + coordY + ")\n";
		sRet += "Stéréotypes : " + stereotype + "   Prédéfinis : " + predefini + "\n";

		sRet += "Attributs :\n";
		if ( attributs.isEmpty() ) sRet += "   aucun\n";
		else for ( Attribut a : attributs ) sRet += "   " + a + "\n";

		sRet += "Méthodes :\n";
		if ( methodes.isEmpty() ) sRet += "   aucune\n";
		else for ( Methode m : methodes ) sRet += "   " + m + "\n";

		return sRet;
	}
}
