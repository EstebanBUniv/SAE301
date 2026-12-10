package source.metier.classe;

import java.util.*;

public class Methode
{
	/* ATTRIBUTS */
	private String              nom;
	private String              visibilite;
	private boolean             estConstructeur, estStatique, estAbstraite;
	private String              typeRenvoi;
	private ArrayList<Attribut> arguments;
	private ArrayList<String>   stereotype;
	private boolean             estVisible;

	/* METHODES  */
	public Methode( String nom, String visibilite, boolean estConstructeur, boolean estStatique, boolean estAbstraite, String typeRenvoi, ArrayList<Attribut> arguments, ArrayList<String> stereotype)
	{
		this.nom             = nom;
		this.visibilite      = visibilite;
		this.estConstructeur = estConstructeur;
		this.estStatique     = estStatique;
		this.estAbstraite    = estAbstraite;
		this.typeRenvoi      = typeRenvoi;
		this.arguments       = (arguments  != null) ? arguments  : new ArrayList<Attribut>();
		this.stereotype      = (stereotype != null) ? stereotype : new ArrayList<String>();
		this.estVisible      = true;
	}
	
	public Methode (String nom)
	{
		this(nom, "public", false, false, false, "void",null,null);
	}

	public String              getNom()             { return this.nom;              }
	public String              getVisibilite()      { return this.visibilite;       }
	public boolean             getEstConstructeur() { return this.estConstructeur;  }
	public boolean             getEstStatique()     { return this.estStatique;      }
	public boolean             getEstAbstraite()    { return this.estAbstraite;     }
	public String              getTypeRenvoi()      { return this.typeRenvoi;       }
	public ArrayList<Attribut> getArguments()       { return this.arguments;        }
	public int                 getNbArguments()     { return this.arguments.size(); }
	public ArrayList<String>   getStereotype()      { return this.stereotype;       }
	public boolean             getEstVisible()      { return this.estVisible;       }


	public void setNom            ( String nom )                    { this.nom             = nom;             }
	public void setVisibilite     ( String visibilite )             { this.visibilite      = visibilite;      }
	public void setEstConstructeur( boolean estConstructeur )       { this.estConstructeur = estConstructeur; }
	public void setEstStatique    ( boolean estStatique )           { this.estStatique     = estStatique;     }
	public void setEstAbstraite   ( boolean estAbstraite )          { this.estAbstraite    = estAbstraite;    }
	public void setTypeRenvoi     ( String typeRenvoi )             { this.typeRenvoi      = typeRenvoi;      }
	public void setArguments      ( ArrayList<Attribut> arguments ) { this.arguments       = arguments;       }
	public void addArgument       ( Attribut argument )             { this.arguments.add(argument);           }
	public void addStereotype     ( String stereotype )             { this.stereotype.add(stereotype);        }
	public void setEstVisible     ( boolean estVisible )            { this.estVisible      = estVisible;      }
	
	public void ajouterStereotype(String nom)
	{
		this.stereotype.add(nom);
	}
	
	public void supprimerStereotype(int stereotype)
	{
		this.stereotype.remove(stereotype);
	}
	
	public void supprimerAttribut(int numAttribut)
	{
		this.arguments.remove(numAttribut);
	}
	
	public void ajouterAttribut(String nomAttribut)
	{
		this.arguments.add(new Attribut(nomAttribut));
	}
	
	public String toString()
	{
		String  sArgs     = "";
		boolean argMasque = false;

		for ( Attribut a : arguments )
		{
			if ( !a.getEstVisible() )
			{
				argMasque = true;
				continue;
			}
			if ( !sArgs.isEmpty() ) sArgs += ", ";
			sArgs += a.getType() + " " + a.getNom();
		}
		if ( argMasque ) sArgs += sArgs.isEmpty() ? "..." : ", ...";

		String sRet = "";

		if      ( "public"   .equals(visibilite) ) sRet += "+";
		else if ( "protected".equals(visibilite) ) sRet += "#";
		else if ( "package"  .equals(visibilite) ) sRet += "~";
		else                                       sRet += "-";

		return sRet + " "
		     + (estStatique     ? "static "   : "")
		     + (estAbstraite    ? "abstract " : "")
		     + (estConstructeur ? ""          : typeRenvoi + " ")
		     + nom + "(" + sArgs + ")";
	}
}
