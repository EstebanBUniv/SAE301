package source.metier.classe;

import java.util.*;

public class Attribut
{
	/* ATTRIBUTS  */
	private String            nom;
	private String            visibilite;
	private String            type;
	private String            portee;
	private boolean           estVisible;
	private String            valeurInit;
	private String            multiplicite;
	private ArrayList<String> stereotype;
	private ArrayList<String> predefini;


	/* METHODES  */

	/* Paramètres dans l'ordre de la DTD : attributs XML puis éléments fils */
	public Attribut( String nom, String visibilite, String type, String portee, boolean estVisible,
	                 String valeurInit, String multiplicite, ArrayList<String> stereotype, ArrayList<String> predefini )
	{
		this.nom          = nom;
		this.visibilite   = visibilite;
		this.type         = type;
		this.portee       = portee;
		this.estVisible   = estVisible;
		this.valeurInit   = valeurInit;
		this.multiplicite = multiplicite;
		this.stereotype   = (stereotype != null) ? stereotype : new ArrayList<String>();
		this.predefini    = (predefini  != null) ? predefini  : new ArrayList<String>();
	}

	/* Valeurs par défaut de la DTD */
	public Attribut(String nom)
	{
		this(nom, "private", "int", "instance", true, null, null, null, null);
	}

	public String            getNom()          { return this.nom;                       }
	public String            getVisibilite()   { return this.visibilite;                }
	public String            getType()         { return this.type;                      }
	public String            getPortee()       { return this.portee;                    }
	public boolean           getEstStatique()  { return "classe".equals(this.portee);   }
	public boolean           getEstVisible()   { return this.estVisible;                }
	public String            getValeurInit()   { return this.valeurInit;                }
	public String            getMultiplicite() { return this.multiplicite;              }
	public ArrayList<String> getStereotype()   { return this.stereotype;                }
	public ArrayList<String> getPredefini()    { return this.predefini;                 }

	public void setNom(String nom)                   { this.nom          = nom;          }
	public void setVisibilite(String visibilite)     { this.visibilite   = visibilite;   }
	public void setType(String type)                 { this.type         = type;         }
	public void setPortee(String portee)             { this.portee       = portee;       }
	public void setEstVisible(boolean estVisible)    { this.estVisible   = estVisible;   }
	public void setValeurInit(String valeurInit)     { this.valeurInit   = valeurInit;   }
	public void setMultiplicite(String multiplicite) { this.multiplicite = multiplicite; }

	public void ajouterStereotype(String nom)
	{
		if (!this.stereotype.contains(nom.trim())) this.stereotype.add(nom.trim());
	}

	public void supprimerStereotype(int stereotype)
	{
		this.stereotype.remove(stereotype);
	}

	public void ajouterPredefini(String nom)
	{
		if (!this.predefini.contains(nom.trim())) this.predefini.add(nom.trim());
	}

	public void supprimerPredefini(int predefini)
	{
		this.predefini.remove(predefini);
	}

	/* Un attribut gelé s'écrit comme une constante : NOM_EN_MAJUSCULES */
	private String getNomAffiche()
	{
		if ( predefini.contains("gelé") || predefini.contains("frozen") )
			return nom.replaceAll("(\\p{Ll}|\\d)(\\p{Lu})", "$1_$2").toUpperCase();

		return nom;
	}

	/* Visibilité et nom : tout ce qui précède le type */
	public String getSignature()
	{
		String sRet = "";

		if      ( "public"   .equals(visibilite) ) sRet += "+";
		else if ( "protected".equals(visibilite) ) sRet += "#";
		else if ( "package"  .equals(visibilite) ) sRet += "~";
		else                                       sRet += "-";

		return sRet + " " + this.getNomAffiche();
	}

	public String toString()
	{
		return this.toString(0);
	}

	/* Complète avec des espaces jusqu'à largeur, pour aligner les types */
	public String toString(int largeur)
	{
		String sRet = this.getSignature();

		sRet += " ".repeat(Math.max(0, largeur - sRet.length())) + " : " + type;

		if ( multiplicite != null ) sRet += " [" + multiplicite + "]";
		if ( valeurInit   != null ) sRet += " = " + valeurInit;

		if ( !predefini.isEmpty() ) sRet += " {" + String.join(", ", predefini) + "}";

		for (String s : stereotype)
			sRet += " <<" + s + ">>";

		return sRet;
	}
}
