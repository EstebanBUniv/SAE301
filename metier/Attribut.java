public class Attribut
{
	/* ATTRIBUTS  */
	private String nom;
	private String accessibilite;
	private String type;
	
	public Attribut( String nom, String accessibilite, String type)
	{
		this.nom           = nom;
		this.accessibilite = accessibilite;
		this.type          = type;
	}
	
	public String getNom()           { return this.nom;           }
	public String getAccessibilite() { return this.accessibilite; }
	public String getType()          { return this.type;          }
	
	public String toString()
	{	
		return "";
	}
}
