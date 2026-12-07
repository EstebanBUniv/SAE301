import java.util.*;

public class Classe
{
	/* ATTRIBUTS  */
	private String nom;
	private String accessibilite;
	private ArrayList<Attribut> attributs;
	private ArrayList<Methode> methodes;
	private String type;
	private Classe herite;
	private ArrayList<Classe> implemente;
	
	/* METHODES  */
	public Classe( String nom, String accessibilite, ArrayList<Attribut> attributs, ArrayList<Methode> methodes, String type, Classe herite, ArrayList<Classe> implemente )
	{
		this.nom           = nom;
		this.accessibilite = accessibilite;
		this.attributs     = attributs;
		this.methodes      = methodes;
		this.type          = type;
		this.herite        = herite;
		this.implemente    = implemente;
	}
	
	public String              getNom()           { return this.nom;           }
	public String              getAccessibilite() { return this.accessibilite; }
	public ArrayList<Attribut> getAttributs()     { return this.attributs;     }
	public ArrayList<Methode>  getMethodes()      { return this.methodes;      }
	public String              getType()          { return this.type;          }
	
	public String toString()
	{
		return  type + accessibilite + " class " + nom
		     + "\nAttributs : " + attributs
		     + "\nMethodes : " + methodes;
	}
	
}
