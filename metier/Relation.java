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
	
	public getClasse1         () { return this.classe1;         }
	public getClasse2         () { return this.classe2;         }
	public getMultipliciteCl1 () { return this.multipliciteCl1; }
	public getMultipliciteCl2 () { return this.multipliciteCl2; }
	
	public String toString()
	{
		return "";
	}
}
