package source.metier.classe;

public class Attribut
{
	
	/* ATTRIBUTS  */
	private String nom;
	private String accessibilite;
	private String type;
	private boolean estStatique;
	private boolean estConstant;
	private String valeurInit;
	private String multiplicite;
	private String stereotype;
	private boolean estVisible;
	
	
	/* METHODES  */
	public Attribut( String nom, String accessibilite, String type, boolean estStatique, boolean estConstant, String valeurInit, String multiplicite, String stereotype)
	{
		this.nom           = nom;
		this.accessibilite = accessibilite;
		this.type          = type;
		this.estStatique   = estStatique;
		this.estConstant   = estConstant;
		this.valeurInit    = valeurInit;
		this.multiplicite  = multiplicite;
		this.stereotype    = stereotype;
		this.estVisible    = true;
	}
	
	public String  getNom()           { return this.nom;           }
	public String  getAccessibilite() { return this.accessibilite; }
	public String  getType()          { return this.type;          }
	public boolean getEstStatique()   { return this.estStatique;   }
	public boolean getEstConstant()   { return this.estConstant;   }
	public String  getValeurInit()    { return this.valeurInit;    }
	public String  getMultiplicite()  { return this.multiplicite;  }
	public String  getStereotype()    { return this.stereotype;    }
	public boolean getEstVisible()    { return this.estVisible;    }
	
	public void  setNom(String nom)                     { this.nom           = nom;           }
	public void  setAccessibilite(String accessibilite) { this.accessibilite = accessibilite; }
	public void  setType(String type)                   { this.type          = type;          }
	public void  setStatique(boolean statique)          { this.estStatique   = statique;      }
	public void  setConstant(boolean constant)          { this.estConstant   = constant;      }
	public void  setMultiplicite(String multiplicite)   { this.multiplicite  = multiplicite;  }
	public void  setStereotype(String stereotype)       { this.stereotype    = stereotype;    }
	public void  setEstVisible(boolean estVisible)      { this.estVisible    = estVisible;    }
	
	public String toString()
	{
		
		String sRet = "";
		
		switch ( accessibilite )
		{
			case "private" ->   { sRet+="-";break;}
			case "public" ->    { sRet+="+";break;}
			case "protected" -> { sRet+="#";break;}
			default ->          { sRet+="-";break;}
		}
		
		
		sRet += " "
			 + (estStatique ? "static " : "")
			 + (estConstant ? "{gelé} "  : "")
			 + type + " " + nom;

		if ( valeurInit   != null ) sRet += " = " + valeurInit;
		if ( multiplicite != null ) sRet += " [" + multiplicite + "]";

		return sRet;
	}
}
