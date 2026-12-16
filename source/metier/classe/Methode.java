package source.metier.classe;

import java.util.*;

public class Methode
{
	/* ATTRIBUTS */
	private String              nom;
	private String              visibilite;
	private String              portee;
	private boolean             estVisible;
	private String              typeRenvoi;
	private ArrayList<Attribut> arguments;
	private ArrayList<String>   stereotype;
	private ArrayList<String>   predefini;

	/* METHODES  */

	/* Paramètres dans l'ordre de la DTD : attributs XML puis éléments fils */
	public Methode( String nom, String visibilite, String portee, boolean estVisible, String typeRenvoi,
	                ArrayList<Attribut> arguments, ArrayList<String> stereotype, ArrayList<String> predefini )
	{
		this.nom        = nom;
		this.visibilite = visibilite;
		this.portee     = portee;
		this.estVisible = estVisible;
		this.typeRenvoi = typeRenvoi;
		this.arguments  = (arguments  != null) ? arguments  : new ArrayList<Attribut>();
		this.stereotype = (stereotype != null) ? stereotype : new ArrayList<String>();
		this.predefini  = (predefini  != null) ? predefini  : new ArrayList<String>();
	}

	/* Valeurs par défaut de la DTD */
	public Methode(String nom)
	{
		this(nom, "public", "instance", true, "void", null, null, null);
	}

	public String              getNom()             { return this.nom;                            }
	public String              getVisibilite()      { return this.visibilite;                     }
	public String              getPortee()          { return this.portee;                         }
	public boolean             getEstVisible()      { return this.estVisible;                     }
	public String              getTypeRenvoi()      { return this.typeRenvoi;                     }
	public ArrayList<Attribut> getArguments()       { return this.arguments;                      }
	public int                 getNbArguments()     { return this.arguments.size();               }
	public ArrayList<String>   getStereotype()      { return this.stereotype;                     }
	public ArrayList<String>   getPredefini()       { return this.predefini;                      }
	public boolean             getEstConstructeur() { return this.stereotype.contains("create");  }
	public boolean             getEstStatique()     { return "classe".equals(this.portee);        }
	public boolean             getEstAbstraite()    { return this.predefini.contains("abstract"); }


	public void setNom       ( String nom )                    { this.nom        = nom;        }
	public void setVisibilite( String visibilite )             { this.visibilite = visibilite; }
	public void setPortee    ( String portee )                 { this.portee     = portee;     }
	public void setEstVisible( boolean estVisible )            { this.estVisible = estVisible; }
	public void setTypeRenvoi( String typeRenvoi )             { this.typeRenvoi = typeRenvoi; }
	public void setArguments ( ArrayList<Attribut> arguments ) { this.arguments  = arguments;  }

	public void ajouterAttribut(String nomAttribut)
	{
		this.arguments.add(new Attribut(nomAttribut));
	}

	public void supprimerAttribut(int numAttribut)
	{
		this.arguments.remove(numAttribut);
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

	/* Visibilité, nom et paramètres : tout ce qui précède le type de retour */
	public String getSignature()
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
			sArgs += a.getNom() + ": " + a.getType();
		}
		if ( argMasque ) sArgs += sArgs.isEmpty() ? "..." : ", ...";

		String sRet = "";

		if      ( "public"   .equals(visibilite) ) sRet += "+";
		else if ( "protected".equals(visibilite) ) sRet += "#";
		else if ( "package"  .equals(visibilite) ) sRet += "~";
		else                                       sRet += "-";

		sRet += " " + nom + "(" + sArgs + ")";

		return sRet;
	}

	public String toString()
	{
		return this.toString(0);
	}

	/* Complète avec des espaces jusqu'à largeur, pour aligner les types de retour */
	public String toString(int largeur)
	{
		String sRet = this.getSignature();

		if ( !this.getEstConstructeur() )
			sRet += " ".repeat(Math.max(0, largeur - sRet.length())) + " : " + typeRenvoi;

		if ( !predefini.isEmpty() ) sRet += " {" + String.join(", ", predefini) + "}";

		for (String s : stereotype)
			sRet += " <<" + s + ">>";

		return sRet;
	}
}
