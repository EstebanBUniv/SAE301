package source.metier.classe;

import java.util.*;

public class Attribut
{
	/* ATTRIBUTS  */
	private String            nom;
	private String            visibilite;
	private String            type;
	private boolean           estStatique;
	private boolean           estConstant;
	private String            valeurInit;
	private String            multiplicite;
	private ArrayList<String> stereotype;
	private boolean           estVisible;


	/* METHODES  */
	public Attribut( String nom, String visibilite, String type, boolean estStatique, boolean estConstant, String valeurInit, String multiplicite, ArrayList<String> stereotype)
	{
		this.nom          = nom;
		this.visibilite   = visibilite;
		this.type         = type;
		this.estStatique  = estStatique;
		this.estConstant  = estConstant;
		this.valeurInit   = valeurInit;
		this.multiplicite = multiplicite;
		this.stereotype   = (stereotype != null) ? stereotype : new ArrayList<String>();
		this.estVisible   = true;
	}
	
	public Attribut(String nom)
	{
		this(nom, "public", "int",false,false,null,null,null);
	}

	public String            getNom()          { return this.nom;          }
	public String            getVisibilite()   { return this.visibilite;   }
	public String            getType()         { return this.type;         }
	public boolean           getEstStatique()  { return this.estStatique;  }
	public boolean           getEstConstant()  { return this.estConstant;  }
	public String            getValeurInit()   { return this.valeurInit;   }
	public String            getMultiplicite() { return this.multiplicite; }
	public ArrayList<String> getStereotype()   { return this.stereotype;   }
	public boolean           getEstVisible()   { return this.estVisible;   }

	public void setNom(String nom)                   { this.nom          = nom;          }
	public void setVisibilite(String visibilite)     { this.visibilite   = visibilite;   }
	public void setType(String type)                 { this.type         = type;         }
	public void setStatique(boolean statique)        { this.estStatique  = statique;     }
	public void setConstant(boolean constant)        { this.estConstant  = constant;     }
	public void setValeurInit(String valeurInit)     { this.valeurInit   = valeurInit;   }
	public void setMultiplicite(String multiplicite) { this.multiplicite = multiplicite; }
	public void addStereotype(String stereotype)     { this.stereotype.add(stereotype);  }
	public void setEstVisible(boolean estVisible)    { this.estVisible   = estVisible;   }
	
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
		String sRet = "";

		if      ( "public"   .equals(visibilite) ) sRet += "+";
		else if ( "protected".equals(visibilite) ) sRet += "#";
		else if ( "package"  .equals(visibilite) ) sRet += "~";
		else                                       sRet += "-";

		sRet += " "
		     + (estStatique ? "static " : "")
		     + (estConstant ? "{gelé} " : "")
		     + type + " " + nom;

		if ( valeurInit   != null ) sRet += " = " + valeurInit;
		if ( multiplicite != null ) sRet += " [" + multiplicite + "]";

		return sRet;
	}
}
