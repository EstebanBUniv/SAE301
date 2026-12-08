package source.metier.classe;

import java.util.*;

public class Classe
{
	/* ATTRIBUTS  */
	private String nom;
	private String accessibilite;
	private ArrayList<Attribut> attributs;
	private ArrayList<Methode> methodes;
	private String type;
	private Classe herite;
	private ArrayList<Classe> implemente;
	private String stereotype;
	private int coordX, coordY;

	/* METHODES  */
	public Classe( String nom, String accessibilite, ArrayList<Attribut> attributs,
	ArrayList<Methode> methodes, String type, Classe herite, ArrayList<Classe> implemente,
	String stereotype, int x, int y )
	{
		this.nom           = nom;
		this.accessibilite = accessibilite;
		this.attributs     = attributs;
		this.methodes      = methodes;
		this.type          = type;
		this.herite        = herite;
		this.implemente    = implemente;
		this.stereotype    = stereotype;
		this.coordX        = x;
		this.coordY        = y;
	}

	public String              getNom()           { return this.nom;              }
	public String              getAccessibilite() { return this.accessibilite;    }
	public ArrayList<Attribut> getAttributs()     { return this.attributs;        }
	public ArrayList<Methode>  getMethodes()      { return this.methodes;         }
	public String              getType()          { return this.type;             }
	public Classe              getHerite()        { return this.herite;           }
	public ArrayList<Classe>   getImplemente()    { return this.implemente;       }
	public String              getStereotype()    { return this.stereotype;       }
	public int                 getPosX()          { return this.coordX;           }
	public int                 getPosY()          { return this.coordY;           }
	public int                 getNbAttributs()   { return this.attributs.size(); }
	public int                 getNbMethodes()    { return this.methodes.size();  }
	public Attribut            getAttribut(int i) { return this.attributs.get(i); }
	public Methode             getMethode(int i)  { return this.methodes.get(i);  }


	public void setNom(String nom)                          { this.nom = nom;                     }
	public void setAccessibilite(String accessibilite)      { this.accessibilite = accessibilite; }
	public void setAttributs(ArrayList<Attribut> attributs) { this.attributs = attributs;         }
	public void setMethodes(ArrayList<Methode> methodes)    { this.methodes = methodes;           }
	public void setType(String type)                        { this.type = type;                   }
	public void setHeriter(Classe classe)                   { this.herite = classe;               }
	public void addImplemente(Classe classe)                { this.implemente.add(classe);        }
	public void setStereotype(String stereotype)            { this.stereotype = stereotype;       }
	public void setPosX(int x)                              { this.coordX = x;                    }
	public void setPosY(int y)                              { this.coordY = y;                    }

	public String toString()
	{
		String sRet = "===== " + accessibilite + " " + type + " " + nom;

		if ( herite != null ) sRet += " extends " + herite.getNom();

		if ( implemente != null && !implemente.isEmpty() )
		{
			sRet += " implements ";
			for ( int cpt = 0; cpt < implemente.size(); cpt++ )
			{
				if ( cpt > 0 ) sRet += ", ";
				sRet += implemente.get(cpt).getNom();
			}
		}

		sRet += " =====\n";
		sRet += "Position : (" + coordX + ", " + coordY + ")   Stéréotype : " + stereotype + "\n";

		sRet += "Attributs :\n";
		if ( attributs == null || attributs.isEmpty() ) sRet += "   aucun\n";
		else for ( Attribut a : attributs ) sRet += "   " + a + "\n";

		sRet += "Méthodes :\n";
		if ( methodes == null || methodes.isEmpty() ) sRet += "   aucune\n";
		else for ( Methode m : methodes ) sRet += "   " + m + "\n";

		return sRet;
	}

}
