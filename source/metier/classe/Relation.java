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
	
	public void setClasse1         (Classe classe1)         { this.classe1 = classe1;                 }
	public void setClasse2         (Classe classe2)         { this.classe2 = classe2;                 }
	public void setMultipliciteCl1 (String multipliciteCl1) { this.multipliciteCl1 = multipliciteCl1; }
	public void setMultipliciteCl2 (String multipliciteCl2) { this.multipliciteCl2 = multipliciteCl2; }
	
	public String toString()
	{
		return classeMere.getNom() + " (" + multipliciteClMere + ") ---- "
		     + classeFille.getNom() + " (" + multipliciteClFille + ")";
	}
}
