public class Attribut
{
	/* ATTRIBUTS  */
	private String nom;
	private String accessibilite;
	private String type;
	private boolean statique;
	private boolean constante;
	
	
	/* METHODES  */
	public Attribut( String nom, String accessibilite, String type, boolean statique, boolean constante)
	{
		this.nom           = nom;
		this.accessibilite = accessibilite;
		this.type          = type;
		this.statique      = statique;
		this.constante     = constante;
	}
	
	public String getNom()           { return this.nom;           }
	public String getAccessibilite() { return this.accessibilite; }
	public String getType()          { return this.type;          }
	
	public String toString()
	{
		return accessibilite + " " 
		     + (statique ? "static " : "")
		     + (constante ? "final " : "")
		     + type + " " + nom;
	}
}
