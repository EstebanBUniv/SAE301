package source.metier.classe;

import java.util.*;

public class Relation
{
	/* ATTRIBUTS */
	private Classe classeMere, classeFille;
	private String multipliciteClMere, multipliciteClFille;
	private String roleClMere, roleClFille;
	private String typeRel;
	private String sens;
	private Classe classeAssociation;

	/* METHODES  */

	/* Paramètres dans l'ordre de la DTD */
	public Relation( Classe classeMere, Classe classeFille, String multipliciteClMere, String multipliciteClFille,
	                 String roleClMere, String roleClFille, String typeRel, String sens, Classe classeAssociation )
	{
		this.classeMere          = classeMere;
		this.classeFille         = classeFille;
		this.multipliciteClMere  = multipliciteClMere;
		this.multipliciteClFille = multipliciteClFille;
		this.roleClMere          = roleClMere;
		this.roleClFille         = roleClFille;
		this.typeRel             = typeRel;
		this.sens                = sens;
		this.classeAssociation   = classeAssociation;
	}

	/* Relation sans multiplicité, rôle ni classe-association (héritage, implémentation) */
	public Relation( Classe classeMere, Classe classeFille, String typeRel )
	{
		this(classeMere, classeFille, null, null, null, null, typeRel, "bidirectionnel", null);
	}

	public Classe getClasseMere()          { return this.classeMere;          }
	public Classe getClasseFille()         { return this.classeFille;         }
	public String getMultipliciteClMere()  { return this.multipliciteClMere;  }
	public String getMultipliciteClFille() { return this.multipliciteClFille; }
	public String getRoleClMere()          { return this.roleClMere;          }
	public String getRoleClFille()         { return this.roleClFille;         }
	public String getTypeRel()             { return this.typeRel;             }
	public String getSens()                { return this.sens;                }
	public Classe getClasseAssociation()   { return this.classeAssociation;   }

	public void setClasseMere          (Classe classeMere)          { this.classeMere          = classeMere;          }
	public void setClasseFille         (Classe classeFille)         { this.classeFille         = classeFille;         }
	public void setMultipliciteClMere  (String multipliciteClMere)  { this.multipliciteClMere  = multipliciteClMere;  }
	public void setMultipliciteClFille (String multipliciteClFille) { this.multipliciteClFille = multipliciteClFille; }
	public void setRoleClMere          (String roleClMere)          { this.roleClMere          = roleClMere;          }
	public void setRoleClFille         (String roleClFille)         { this.roleClFille         = roleClFille;         }
	public void setTypeRel             (String typeRel)             { this.typeRel             = typeRel;             }
	public void setSens                (String sens)                { this.sens                = sens;                }
	public void setClasseAssociation   (Classe classeAssociation)   { this.classeAssociation   = classeAssociation;   }
	
	public void echangerRelation()
	{
		if (this.sens.equals("bidirectionnel"))
			this.sens = "versMere";
		else if (this.sens.equals("versMere"))
			this.sens = "versFille";
		else if (this.sens.equals("versFille"))
			this.sens = "bidirectionnel";
	}
	
	public String toString()
	{
		String sRet = typeRel + " : " + classeMere.getNom() + " (" + multipliciteClMere + ") ---- "
		            + classeFille.getNom() + " (" + multipliciteClFille + ")";

		if ( classeAssociation != null ) sRet += " [classe-association : " + classeAssociation.getNom() + "]";

		return sRet;
	}
}
