package source.metier.classe;

import java.util.*;

public class Attribut
{
	/* ATTRIBUTS  */
	private String            nom;
	private String            visibilite;
	private String            type;
	private String            valeurInit;
	private String            multiplicite;
	private ArrayList<String> stereotype;
	private ArrayList<String> predefini;
	private boolean           estVisible;
	private String            portee;


	/* METHODES  */
	public Attribut( String nom, String visibilite, String type, String valeurInit, String multiplicite, ArrayList<String> stereotype, ArrayList<String> predefini)
	{
		this.nom          = nom;
		this.visibilite   = visibilite;
		this.type         = type;
		this.valeurInit   = valeurInit;
		this.multiplicite = multiplicite;
		this.stereotype   = (stereotype != null) ? stereotype : new ArrayList<String>();
		this.predefini    = (predefini  != null) ? predefini  : new ArrayList<String>();
		this.estVisible   = true;
	}

	public Attribut(String nom)
	{
		this(nom, "public", "int", null, null, null, null);
	}

	public String            getNom()          { return this.nom;          }
	public String            getVisibilite()   { return this.visibilite;   }
	public String            getType()         { return this.type;         }
	public String            getValeurInit()   { return this.valeurInit;   }
	public String            getMultiplicite() { return this.multiplicite; }
	public ArrayList<String> getStereotype()   { return this.stereotype;   }
	public ArrayList<String> getPredefini()    { return this.predefini;    }
	public boolean           getEstVisible()   { return this.estVisible;   }

	public void setNom(String nom)                   { this.nom          = nom;          }
	public void setVisibilite(String visibilite)     { this.visibilite   = visibilite;   }
	public void setType(String type)                 { this.type         = type;         }
	public void setValeurInit(String valeurInit)     { this.valeurInit   = valeurInit;   }
	public void setMultiplicite(String multiplicite) { this.multiplicite = multiplicite; }
	public void setEstVisible(boolean estVisible)    { this.estVisible   = estVisible;   }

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
		String sRet = "";

		for (String s : stereotype)
			sRet += "«" + s + "» ";

		if      ( "public"   .equals(visibilite) ) sRet += "+";
		else if ( "protected".equals(visibilite) ) sRet += "#";
		else if ( "package"  .equals(visibilite) ) sRet += "~";
		else                                       sRet += "-";

		String nomAffiche = predefini.contains("gelé") ? nom.toUpperCase() : nom;

		sRet += " " + type + " " + nomAffiche;

		if ( valeurInit   != null ) sRet += " = " + valeurInit;
		if ( multiplicite != null ) sRet += " [" + multiplicite + "]";

		if ( !predefini.isEmpty() ) sRet += " {" + String.join(", ", predefini) + "}";

		return sRet;
	}
}
