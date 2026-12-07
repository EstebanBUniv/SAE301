import java.util.*;

public class Relation
{
	/* ATTRIBUTS */
	private Classe classe1, classe2;
	private String multipliciteCl1, multipliciteCl2;
	
	/* METHODES  */
	public Relation( Classe classe1, Classe classe2, String multipliciteCl1, String multipliciteCl2 )
	{
		this.classe1         = classe1;
		this.classe2         = classe2;
		this.multipliciteCl1 = multipliciteCl1;
		this.multipliciteCl2 = multipliciteCl2;
	}
	
	public Classe getClasse1         () { return this.classe1;         }
	public Classe getClasse2         () { return this.classe2;         }
	public String getMultipliciteCl1 () { return this.multipliciteCl1; }
	public String getMultipliciteCl2 () { return this.multipliciteCl2; }
	
	public void setClasse1         (Classe classe1)         { this.classe1 = classe1;                 }
	public void setClasse2         (Classe classe2)         { this.classe2 = classe2;                 }
	public void setMultipliciteCl1 (String multipliciteCl1) { this.multipliciteCl1 = multipliciteCl1; }
	public void setMultipliciteCl2 (String multipliciteCl2) { this.multipliciteCl2 = multipliciteCl2; }
	
	public String toString()
	{
		return classe1.getNom() + " (" + multipliciteCl1 + ") ---- "
		     + classe2.getNom() + " (" + multipliciteCl2 + ")";
	}
}
