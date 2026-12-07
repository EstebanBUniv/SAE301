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
	
	
	/* METHODES  */
	public Attribut( String nom, String accessibilite, String type, boolean estStatique, boolean estConstant, String valeurInit, String multiplicite)
	{
		this.nom           = nom;
		this.accessibilite = accessibilite;
		this.type          = type;
		this.estStatique   = estStatique;
		this.estConstant   = estConstant;
		this.valeurInit    = valeurInit;
		this.multiplicite  = multiplicite;
	}
	
	public String getNom()           { return this.nom;           }
	public String getAccessibilite() { return this.accessibilite; }
	public String getType()          { return this.type;          }
	public boolean getEstStatique()  { return this.estStatique;   }
	public boolean getEstConstant()  { return this.estConstant;   }
	public String getMultiplicite()  { return this.multiplicite;  }
	
	public String toString()
	{
		String sRet = accessibilite + " "
					+ (estStatique ? "static " : "")
					+ (estConstant ? "final "  : "")
					+ type + " " + nom;

		if ( valeurInit   != null ) sRet += " = " + valeurInit;
		if ( multiplicite != null ) sRet += " [" + multiplicite + "]";

		return sRet;
	}
}
