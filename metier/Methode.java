import java.util.*;

public class Methode
{
	/* ATTRIBUTS */
	private String nom;
	private String accessibilite;
	private boolean estConstructeur, estStatique, estAbstraite;
	private String typeRenvoi;
	private ArrayList<Attribut> arguments;
	
	/* METHODES  */
	public Methode( String nom, String accessibilite, boolean estConstructeur, boolean estStatique, boolean estAbstraite, String typeRenvoi, ArrayList<Attribut> arguments)
	{
		this.nom             = nom;
		this.accessibilite   = accessibilite;
		this.estConstructeur = estConstructeur;
		this.estStatique     = estStatique;
		this.estAbstraite    = estAbstraite;
		this.typeRenvoi      = typeRenvoi;
		this.arguments       = arguments;
	}	
		
	public String              getNom()             { return this.nom;             }
	public String              getAccessibilite()   { return this.accessibilite;   }
	public boolean             getEstConstructeur() { return this.estConstructeur; }
	public boolean             getEstStatique()     { return this.estStatique;     }
	public boolean             getEstAbstraite()    { return this.estAbstraite;    }
	public String              getTypeRenvoi()      { return this.typeRenvoi;      }
	public ArrayList<Attribut> getArguments()       { return this.arguments;       }
	
	public String toString()
	{
		return accessibilite + " "
			 + (estStatique ? "static " : "")
			 + (estAbstraite ? "abstract " : "")
			 + (estConstructeur ? nom : typeRenvoi + " " + nom)
			 + "(" + arguments + ")";
	}
}
