package source.metier.classe;

import java.util.*;

public class Relation
{
	/* ATTRIBUTS */
	private Classe classeMere, classeFille;
	private String multipliciteClMere, multipliciteClFille;
	
	/* METHODES  */
	public Relation( Classe classeMere, Classe classeFille, String multipliciteClMere, String multipliciteClFille )
	{
		this.classeMere          = classeMere;
		this.classeFille         = classeFille;
		this.multipliciteClMere  = multipliciteClMere;
		this.multipliciteClFille = multipliciteClFille;
	}
	
	public Classe getClasseMere()           { return this.classeMere;          }
	public Classe getClasseFille()          { return this.classeFille;         }
	public String getMultipliciteClMere()   { return this.multipliciteClMere;  }
	public String getMultipliciteClFille()  { return this.multipliciteClFille; }
	
	public String getSens() // renvoie une chaine vide si le sens n'est pas valide ( si la realtion n'est pas valide )
	{
		String sRet = "";
		
		if ( this.classeFille.getHerite() == null || this.classeFille.getImplemente() == null )
		{
			return sRet;
		}
		
		sRet += this.classeFille.getNom() + " -> " + this.classeMere.getNom();
		
		sRet += "\n";
		
		return sRet;
	}
	
	public void setClasseMere          (Classe classeMere)          { this.classeMere = classeMere;                   }
	public void setClasseFille         (Classe classeFille)         { this.classeFille = classeFille;                 }
	public void setMultipliciteClMere  (String multipliciteClMere)  { this.multipliciteClMere = multipliciteClMere;   }
	public void setMultipliciteClFille (String multipliciteClFille) { this.multipliciteClFille = multipliciteClFille; }
	
	public String toString()
	{
		return classeMere.getNom() + " (" + multipliciteClMere + ") ---- "
		     + classeFille.getNom() + " (" + multipliciteClFille + ")";
	}
}
