package source.metier.classe;

import java.util.*;

public class Methode
{
	/* ATTRIBUTS */
	private String nom;
	private String accessibilite;
	private boolean estConstructeur, estStatique, estAbstraite;
	private String typeRenvoi;
	private ArrayList<Attribut> arguments;
	private String stereotype;
	private boolean estVisible;
	
	/* METHODES  */
	public Methode( String nom, String accessibilite, boolean estConstructeur, boolean estStatique, boolean estAbstraite, String typeRenvoi, ArrayList<Attribut> arguments, String stereotype)
	{
		this.nom             = nom;
		this.accessibilite   = accessibilite;
		this.estConstructeur = estConstructeur;
		this.estStatique     = estStatique;
		this.estAbstraite    = estAbstraite;
		this.typeRenvoi      = typeRenvoi;
		this.arguments       = arguments;
		this.stereotype      = stereotype;
		this.estVisible      = true;
	}	
		
	public String              getNom()             { return this.nom;              }
	public String              getAccessibilite()   { return this.accessibilite;    }
	public boolean             getEstConstructeur() { return this.estConstructeur;  }
	public boolean             getEstStatique()     { return this.estStatique;      }
	public boolean             getEstAbstraite()    { return this.estAbstraite;     }
	public String              getTypeRenvoi()      { return this.typeRenvoi;       }
	public ArrayList<Attribut> getArguments()       { return this.arguments;        }
	public int                 getNbArguments()     { return this.arguments.size(); }
	public String              getStereotype()      { return this.stereotype;       }
	public boolean             getEstVisible()      { return this.estVisible;       }
	
	
	public void setNom            ( String nom )                    { this.nom             = nom;             }
	public void setAccessibilite  ( String accessibilite )          { this.accessibilite   = accessibilite;   }
	public void setEstConstructeur( boolean estConstructeur )       { this.estConstructeur = estConstructeur; }
	public void setEstStatique    ( boolean estStatique )           { this.estStatique     = estStatique;     }
	public void setEstAbstraite   ( boolean estAbstraite )          { this.estAbstraite    = estAbstraite;    }
	public void setTypeRenvoi     ( String typeRenvoi )             { this.typeRenvoi      = typeRenvoi;      }
	public void setArguments      ( ArrayList<Attribut> arguments ) { this.arguments       = arguments;       }
	public void setStereotype     (String stereotype)               { this.stereotype      = stereotype;      }
	public void setEstVisible     (boolean estVisible)              { this.estVisible      = estVisible;      }
	
	public String toString()
	{
		String sArgs = "";

		if ( arguments != null )
			for ( int cpt = 0; cpt < arguments.size(); cpt++ )
			{
				if ( cpt > 0 ) sArgs += ", ";
				sArgs += arguments.get(cpt).getType() + " " + arguments.get(cpt).getNom();
			}
		String sRet="";
		switch ( accessibilite )
		{
			case "private" ->   { sRet+="-";break;}
			case "public" ->    { sRet+="+";break;}
			case "protected" -> { sRet+="#";break;}
			default ->          { sRet+="-";break;}
		}
		
		return sRet + " "
			 + (estStatique     ? "static "   : "")
			 + (estAbstraite    ? "abstract " : "")
			 + (estConstructeur ? ""          : typeRenvoi + " ")
			 + nom + "(" + sArgs + ")";
	}
}
