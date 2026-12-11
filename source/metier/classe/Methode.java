package source.metier.classe;

import java.util.*;

public class Methode
{
	/* ATTRIBUTS */
	private String              nom;
	private String              visibilite;
	private String              typeRenvoi;
	private ArrayList<Attribut> arguments;
	private ArrayList<String>   stereotype;
	private ArrayList<String>   predefini;
	private boolean             estVisible;

	/* METHODES  */
	public Methode( String nom, String visibilite, String typeRenvoi, ArrayList<Attribut> arguments, ArrayList<String> stereotype, ArrayList<String> predefini)
	{
		this.nom        = nom;
		this.visibilite = visibilite;
		this.typeRenvoi = typeRenvoi;
		this.arguments  = (arguments  != null) ? arguments  : new ArrayList<Attribut>();
		this.stereotype = (stereotype != null) ? stereotype : new ArrayList<String>();
		this.predefini  = (predefini  != null) ? predefini  : new ArrayList<String>();
		this.estVisible = true;
	}

	public Methode(String nom)
	{
		this(nom, "public", "void", null, null, null);
	}

	public String              getNom()             { return this.nom;                         }
	public String              getVisibilite()      { return this.visibilite;                  }
	public String              getTypeRenvoi()      { return this.typeRenvoi;                  }
	public ArrayList<Attribut> getArguments()       { return this.arguments;                   }
	public int                 getNbArguments()     { return this.arguments.size();            }
	public ArrayList<String>   getStereotype()      { return this.stereotype;                  }
	public ArrayList<String>   getPredefini()       { return this.predefini;                   }
	public boolean             getEstVisible()      { return this.estVisible;                  }
	public boolean             getEstConstructeur() { return this.stereotype.contains("create"); }
	public boolean             getEstStatique()     { return this.predefini.contains("static");  }
	public boolean             getEstAbstraite()    { return this.predefini.contains("abstract"); }


	public void setNom       ( String nom )                    { this.nom        = nom;        }
	public void setVisibilite( String visibilite )             { this.visibilite = visibilite; }
	public void setTypeRenvoi( String typeRenvoi )             { this.typeRenvoi = typeRenvoi; }
	public void setArguments ( ArrayList<Attribut> arguments ) { this.arguments  = arguments;  }
	public void setEstVisible( boolean estVisible )            { this.estVisible = estVisible; }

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
		this.stereotype.add(nom);
	}

	public void supprimerStereotype(int stereotype)
	{
		this.stereotype.remove(stereotype);
	}

	public void ajouterPredefini(String nom)
	{
		this.predefini.add(nom);
	}

	public void supprimerPredefini(int predefini)
	{
		this.predefini.remove(predefini);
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

		for (String s : stereotype)
			sRet += "«" + s + "» ";

		if      ( "public"   .equals(visibilite) ) sRet += "+";
		else if ( "protected".equals(visibilite) ) sRet += "#";
		else if ( "package"  .equals(visibilite) ) sRet += "~";
		else                                       sRet += "-";

		sRet += " " + nom + "(" + sArgs + ")   :" + (this.getEstConstructeur() ? "" : typeRenvoi + " ");

		if ( !predefini.isEmpty() ) sRet += " {" + String.join(", ", predefini) + "}";

		return sRet;
	}
}
