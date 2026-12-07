import java.util.*;

public class Classe
{
	/* ATTRIBUTS  */
	private String nom;
	private String accessibilite;
	private ArrayList<Attribut> attributs;
	private ArrayList<Methode> methodes;
	
	/* METHODES  */
	public Classe( String nom, String accessibilite, ArrayList<Attribut> attributs, ArrayList<Methode> methodes )
	{
		this.nom           = nom;
		this.accessibilite = accessibilite;
		this.attributs     = attributs;
		this.methodes      = methodes;
	}
	
	public String              getNom()           { return this.nom;           }
	public String              getAccessibilite() { return this.accessibilite; }
	public ArrayList<Attribut> getAttributs()     { return this.attributs;     }
	public ArrayList<Methode>  getMethodes()      { return this.methodes;      }
	
	public String toString()
	{
		return accessibilite + " class " + nom
		     + "\nAttributs : " + attributs
		     + "\nMethodes : " + methodes;
	}
	
}
