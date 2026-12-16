package source.metier;

import source.metier.classe.*;
import source.metier.lectureEcriture.Lecture;
import source.metier.lectureEcriture.Ecriture;
import source.metier.lectureEcriture.EcriturePDF;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import java.util.function.BiFunction;

import java.util.*;
import org.jdom2.JDOMException;

public class Diagramme
{
	private static final int    NB_MAX_HISTORIQUE   = 100;
	private static final int    DUREE_MAX_PLACEMENT = 3000;
	private static final String ERREUR_NOM          =
		"Le nom doit commencer par une lettre et contenir uniquement des lettres, des chiffres et des tirets bas.";

	private ArrayList<Classe>   tabClasse;
	private ArrayList<Relation> tabRelation;
	private ArrayList<String>   tabHistorique;
	private int                 cptHistorique;
	private String              nomFichier;
	private String              nom;             /* nom du diagramme ; null : nom du fichier */
	private String              xmlEnregistre;   /* état lors du dernier enregistrement */
	private String              erreurOuverture;

	public Diagramme()
	{
		this.tabClasse     = new ArrayList<Classe>();
		this.tabRelation   = new ArrayList<Relation>();
		this.tabHistorique = new ArrayList<String>();
		this.cptHistorique = -1;
		this.nomFichier    = "diagramme.xml";

		this.sauvegarde();
		this.xmlEnregistre = this.getXmlInterne();
	}

	/* ============================================ */
	/*Méthodes pour récupérer les infos de Classe : */
	/* ============================================ */

	public int               getNbClasses        ()              { return this.tabClasse.size();                                     }
	public String            getNomClasse        (int numClasse) { return this.tabClasse.get(numClasse).getNom();                    }
	public String            getVisibiliteClasse (int numClasse) { return this.tabClasse.get(numClasse).getVisibilite();             }
	public ArrayList<String> getStereotypesClasse(int numClasse) { return this.tabClasse.get(numClasse).getStereotype();             }
	public ArrayList<String> getPredefinisClasse (int numClasse) { return this.tabClasse.get(numClasse).getPredefini();              }
	public int               getPosXClasse       (int numClasse) { return this.tabClasse.get(numClasse).getPosX();                   }
	public int               getPosYClasse       (int numClasse) { return this.tabClasse.get(numClasse).getPosY();                   }
	public boolean           getAfficheAttributsClasse(int numClasse) { return this.tabClasse.get(numClasse).getAfficheAttributs();  }
	public boolean           getAfficheMethodesClasse (int numClasse) { return this.tabClasse.get(numClasse).getAfficheMethodes();   }

	public String[] getVisibilites()
	{
		return new String[] { "public", "protected", "private", "package" };
	}

	public String[] getTypesRetour()
	{
		return new String[] { "void", "int", "double", "boolean", "char", "String" };
	}

	public int getNbMethodes()
	{
		int nb = 0;
		for (Classe c : this.tabClasse) nb += c.getNbMethodes();
		return nb;
	}

	public ArrayList<String> getNomsClasses(boolean interfacesSeulement)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Classe c : this.tabClasse)
			if (!interfacesSeulement || c.getStereotype().contains("interface")) lst.add(c.getNom());
		return lst;
	}

	/* Indice de la classe, -1 si elle n'existe pas. Majuscules et minuscules sont confondues */
	public int rechercherClasse(String nom)
	{
		for (int i = 0; i < this.tabClasse.size(); i++)
			if (this.tabClasse.get(i).getNom().equalsIgnoreCase(nom)) return i;

		return -1;
	}

	/* Classes, attributs, méthodes et paramètres dont le nom contient texte.
	   Chaque résultat : { classe, type (-1 classe, 0 attribut, 1 méthode), numéro du membre, numéro du paramètre ou -1 } */
	public ArrayList<int[]> rechercher(String texte)
	{
		ArrayList<int[]> lst = new ArrayList<int[]>();
		String           t   = texte.toLowerCase();

		for (int i = 0; i < this.tabClasse.size(); i++)
			if (this.getNomClasse(i).toLowerCase().contains(t)) lst.add(new int[] { i, -1, -1, -1 });

		for (int i = 0; i < this.tabClasse.size(); i++)
		{
			for (int j = 0; j < this.getNbAttributsClasse(i); j++)
				if (this.getNomAttributClasse(i, j).toLowerCase().contains(t)) lst.add(new int[] { i, 0, j, -1 });

			for (int j = 0; j < this.getNbMethodesClasse(i); j++)
			{
				if (this.getNomMethode(i, j).toLowerCase().contains(t)) lst.add(new int[] { i, 1, j, -1 });

				for (int k = 0; k < this.getNbArgumentsMethode(i, j); k++)
					if (this.getNomAttributMethode(i, j, k).toLowerCase().contains(t)) lst.add(new int[] { i, 1, j, k });
			}
		}

		return lst;
	}

	public String getLibelleResultat(int[] r)
	{
		String classe = this.getNomClasse(r[0]);

		if (r[1] == -1) return "Classe " + classe;
		if (r[1] ==  0) return "Attribut " + this.getNomAttributClasse(r[0], r[2]) + " (" + classe + ")";
		if (r[3] == -1) return "Méthode "  + this.getNomMethode       (r[0], r[2]) + " (" + classe + ")";

		return "Paramètre " + this.getNomAttributMethode(r[0], r[2], r[3]) + " (" + classe + "." + this.getNomMethode(r[0], r[2]) + ")";
	}

	private boolean nomValide(String nom)
	{
		return nom != null && !nom.isEmpty()
			&& Character.isLetter(nom.codePointAt(0))
			&& nom.codePoints().allMatch(c -> Character.isLetterOrDigit(c) || c == '_');
	}

	public String validerNomClasse(int indice, String nom)
	{
		if (indice < 0 || indice >= this.tabClasse.size())
			return "Classe invalide.";

		if (!this.nomValide(nom))
			return ERREUR_NOM;

		for (int i = 0; i < this.tabClasse.size(); i++)
		{
			if (i != indice && this.tabClasse.get(i).getNom().equalsIgnoreCase(nom))
				return "Une classe porte déjà ce nom.";
		}

		return null;
	}

	private String validerNouveauNomClasse(String nom)
	{
		if (!this.nomValide(nom))
			return ERREUR_NOM;

		for (Classe classe : this.tabClasse)
			if (classe.getNom().equalsIgnoreCase(nom))
				return "Une classe porte déjà ce nom.";

		return null;
	}

	public String ajouterClasse(String nom, int largeurMax, int hauteurMax)
	{
		String erreur = this.validerNouveauNomClasse(nom);
		if (erreur != null) return erreur;

		int indice = 0;
		int x;
		int y;
		boolean positionOccupee;
		do
		{
			x = 50 + (indice % 4) * 180;
			y = 50 + (indice / 4) * 150;
			positionOccupee = false;
			for (Classe classe : this.tabClasse)
				if (Math.abs(classe.getPosX() - x) < Math.max(300, largeurMax + 50)
				 && Math.abs(classe.getPosY() - y) < Math.max(200, hauteurMax + 50))
				{
					positionOccupee = true;
					indice++;
					break;
				}
		}
		while (positionOccupee);

		Classe nouvelleClasse = new Classe(nom);
		nouvelleClasse.setPosX(x);
		nouvelleClasse.setPosY(y);
		this.tabClasse.add(nouvelleClasse);
		this.sauvegarde();
		return null;
	}

	public boolean supprimerClasse(int indice)
	{
		if (indice < 0 || indice >= this.tabClasse.size()) return false;

		Classe classeASupprimer = this.tabClasse.get(indice);

		for (int i = this.tabRelation.size() - 1; i >= 0; i--)
		{
			Relation relation = this.tabRelation.get(i);
			if (relation.getClasseMere() == classeASupprimer
			 || relation.getClasseFille() == classeASupprimer)
				this.tabRelation.remove(i);
			else if (relation.getClasseAssociation() == classeASupprimer)
				relation.setClasseAssociation(null);
		}

		this.tabClasse.remove(indice);
		this.sauvegarde();
		return true;
	}

	public String getNomClasseHeritee(int numClasse)
	{
		Classe mere = this.getClasseMere(this.tabClasse.get(numClasse));
		return (mere == null) ? null : mere.getNom();
	}

	public ArrayList<String> getNomInterface(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Classe c : this.getInterfaces(this.tabClasse.get(numClasse)))
			lst.add(c.getNom());
		return lst;
	}

	/* L'héritage et les implémentations ne sont décrits que par les relations */

	private Classe getClasseMere(Classe fille)
	{
		for (Relation r : this.tabRelation)
			if ("heritage".equals(r.getTypeRel()) && r.getClasseFille() == fille)
				return r.getClasseMere();

		return null;
	}

	private ArrayList<Classe> getInterfaces(Classe classe)
	{
		ArrayList<Classe> lst = new ArrayList<Classe>();
		for (Relation r : this.tabRelation)
			if ("implementation".equals(r.getTypeRel()) && r.getClasseFille() == classe)
				lst.add(r.getClasseMere());

		return lst;
	}

	private Classe getClasseParNom(String nom)
	{
		for (Classe classe : this.tabClasse)
			if (classe.getNom().equals(nom)) return classe;

		return null;
	}

	/* ============================================== */
	/*Méthodes pour attribuer des valeurs de Classe : */
	/* ============================================== */

	public void setNomClasse(int numClasse, String nom)
	{
		this.tabClasse.get(numClasse).setNom(nom);
		this.sauvegarde();
	}

	public void setVisibiliteClasse(int numClasse, String visibilite)
	{
		this.tabClasse.get(numClasse).setVisibilite(visibilite);
		this.sauvegarde();
	}

	public void ajouterPredefiniClasse(int numClasse, String predefini)
	{
		this.tabClasse.get(numClasse).ajouterPredefini(predefini);
		this.sauvegarde();
	}

	public void supprimerPredefiniClasse(int numClasse, int numPredefini)
	{
		if (numPredefini < 0 || numPredefini >= this.tabClasse.get(numClasse).getPredefini().size()) return;

		this.tabClasse.get(numClasse).supprimerPredefini(numPredefini);
		this.sauvegarde();
	}

	public void setAfficheAttributsClasse(int numClasse, boolean affiche)
	{
		this.tabClasse.get(numClasse).setAfficheAttributs(affiche);
		this.sauvegarde();
	}

	public void setAfficheMethodesClasse(int numClasse, boolean affiche)
	{
		this.tabClasse.get(numClasse).setAfficheMethodes(affiche);
		this.sauvegarde();
	}

	/* Renvoie null si tout va bien, sinon le message d'erreur */
	public String setClasseHeritee(int numClasse, String nomMere)
	{
		if (numClasse < 0 || numClasse >= this.tabClasse.size()) return "Classe invalide.";

		Classe mere  = this.getClasseParNom(nomMere);
		Classe fille = this.tabClasse.get(numClasse);

		if (mere == null) return "Classe introuvable : " + nomMere;
		if (mere.getStereotype().contains("interface") && !fille.getStereotype().contains("interface"))
			return nomMere + " est une interface : utilisez « Interfaces implémentées ».";
		if (this.estAncetre(fille, mere)) return "Héritage circulaire impossible.";

		if (this.estFeuille(mere)) return nomMere + " est une feuille : elle ne peut pas avoir de sous-classe.";

		for (int i = this.tabRelation.size() - 1; i >= 0; i--)
		{
			Relation r = this.tabRelation.get(i);

			if ("heritage".equals(r.getTypeRel()) && r.getClasseFille() == fille)
				this.tabRelation.remove(i);
		}

		this.tabRelation.add(new Relation(mere, fille, "heritage"));
		this.sauvegarde();
		return null;
	}

	/* true si ancetre est classe ou l'une de ses classes mères, en suivant tous les héritages */
	private boolean estAncetre(Classe ancetre, Classe classe)
	{
		ArrayList<Classe> vues = new ArrayList<Classe>();
		vues.add(classe);

		for (int i = 0; i < vues.size(); i++)
			for (Relation r : this.tabRelation)
				if ("heritage".equals(r.getTypeRel())
				 && r.getClasseFille() == vues.get(i)
				 && !vues.contains(r.getClasseMere()))
					vues.add(r.getClasseMere());

		return vues.contains(ancetre);
	}
	
	private boolean estFeuille(Classe classe)
	{
		return classe.getPredefini().contains("feuille") || classe.getPredefini().contains("leaf");
	}

	/* ====================================================== */
	/*Méthodes pour récupérer les infos d'Attribut de classe: */
	/* ====================================================== */

	private Attribut getAttribut(int numClasse, int numAttribut)
	{
		return this.tabClasse.get(numClasse).getAttribut(numAttribut);
	}

	public int getNbAttributsClasse(int numClasse)
	{
		return this.tabClasse.get(numClasse).getNbAttributs();
	}

	public ArrayList<String> getAttributsClasse(int numClasse)
	{
		boolean toutAfficher = true;
		ArrayList<String> lst = new ArrayList<String>();

		/* compartiment masqué : seulement le symbole de vue incomplète */
		if (!this.tabClasse.get(numClasse).getAfficheAttributs())
		{
			if (this.getNbAttributsClasse(numClasse) > 0) lst.add("...");
			return lst;
		}

		/* plus long « symbole + nom » affiché */
		int largeur = 0;
		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			if (a.getEstVisible())
				largeur = Math.max(largeur, a.getSignature().length());

		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			if (a.getEstVisible())
				lst.add(a.toString(largeur));
			else
				toutAfficher = false;

		if (!toutAfficher)
			lst.add("...");

		return lst;
	}

	public ArrayList<String> getNomAttributsClasse(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			lst.add(a.getNom());
		return lst;
	}

	public String getNomAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getNom();
	}

	public String getTypeAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getType();
	}

	public String validerNomAttributClasse(int numClasse, int numAttribut, String nom)
	{
		if (numClasse < 0 || numClasse >= this.tabClasse.size())
			return "Classe invalide.";
		if (numAttribut < -1 || numAttribut >= this.getNbAttributsClasse(numClasse))
			return "Attribut invalide.";
		if (!this.nomValide(nom))
			return ERREUR_NOM;

		for (int i = 0; i < this.getNbAttributsClasse(numClasse); i++)
			if (i != numAttribut && this.getNomAttributClasse(numClasse, i).equalsIgnoreCase(nom))
				return "Un attribut de cette classe porte déjà ce nom.";

		return null;
	}

	public String validerValeurDefaut(int numClasse, int numAttribut, String valeur)
	{
		return this.validerValeurDefaut(this.getTypeAttributClasse(numClasse, numAttribut), valeur);
	}

	public String validerValeurDefaut(String type, String valeur)
	{
		if (valeur == null || valeur.trim().isEmpty()) return null;

		String  v    = valeur.trim();
		boolean ok;

		switch (type)
		{
			case "int", "long", "short", "byte" -> ok = this.entierValide(type, v);
			case "float"                        -> ok = this.reelValide(v) && !Float.isInfinite(Float.parseFloat(v));
			case "double"                       -> ok = this.reelValide(v) && !Double.isInfinite(Double.parseDouble(v));
			case "boolean"                      -> ok = v.equals("true") || v.equals("false");
			case "char"                         -> ok = this.caractereValide(v);
			default                             -> ok = true;
		}

		return ok ? null : "La valeur " + v + " n'est pas valide pour le type " + type + " (format ou limites).";
	}

	/* Vérifie que la valeur est un entier compris dans les bornes du type */
	private boolean entierValide(String type, String valeur)
	{
		/* Le L final n'est autorisé que pour un long */
		if (type.equals("long") && (valeur.endsWith("l") || valeur.endsWith("L")))
			valeur = valeur.substring(0, valeur.length() - 1);

		try
		{
			switch (type)
			{
				case "byte"  -> Byte   .parseByte (valeur);
				case "short" -> Short  .parseShort(valeur);
				case "int"   -> Integer.parseInt  (valeur);
				case "long"  -> Long   .parseLong (valeur);
				default      -> { return false; }
			}
			return true;
		}
		catch (NumberFormatException e)
		{
			return false;
		}
	}

	/* Vérifie que la valeur est un réel ; le filtre écarte NaN, Infinity et l'hexadécimal, acceptés par parseDouble */
	private boolean reelValide(String valeur)
	{
		for (int i = 0; i < valeur.length(); i++)
			if ("0123456789.+-eEfFdD".indexOf(valeur.charAt(i)) == -1)
				return false;

		try
		{
			Double.parseDouble(valeur);
			return true;
		}
		catch (NumberFormatException e)
		{
			return false;
		}
	}

	/* Vérifie que la valeur est un caractère entre apostrophes, échappé ou non */
	private boolean caractereValide(String valeur)
	{
		if (!valeur.startsWith("'") || !valeur.endsWith("'")) return false;

		if (valeur.length() == 3)
		    return valeur.charAt(1) != '\\' && valeur.charAt(1) != '\'';

		return valeur.length() == 4 && valeur.charAt(1) == '\\'
		    && "btnfrs0'\"\\".indexOf(valeur.charAt(2)) != -1;
	}

	public String getVisibiliteAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getVisibilite();
	}

	public String getValeurInitAttributClasse(int numClasse, int numAttribut)
	{
		if (numClasse < 0 || numAttribut < 0) return null;

		return this.getAttribut(numClasse, numAttribut).getValeurInit();
	}

	public String getMultipliciteAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getMultiplicite();
	}

	public ArrayList<String> getStereotypesAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getStereotype();
	}

	public ArrayList<String> getPredefinisAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getPredefini();
	}

	public boolean getEstVisibleAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getEstVisible();
	}

	public void setEstVisibleAttributClasse(boolean estVisible, int numClasse, int numAttribut)
	{
		this.getAttribut(numClasse, numAttribut).setEstVisible(estVisible);
		this.sauvegarde();
	}

	public boolean getEstStatiqueAttributClasse(int numClasse, int numAttribut)
	{
		return "classe".equals(this.getAttribut(numClasse, numAttribut).getPortee());
	}

	/* Pour chaque ligne renvoyée par getAttributsClasse : true si elle doit être soulignée (portée classe) */
	public ArrayList<Boolean> getSoulignementAttributsClasse(int numClasse)
	{
		ArrayList<Boolean> lst = new ArrayList<Boolean>();
		if (!this.tabClasse.get(numClasse).getAfficheAttributs()) return lst;

		boolean toutAfficher = true;
		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			if (a.getEstVisible())
				lst.add("classe".equals(a.getPortee()));
			else
				toutAfficher = false;

		if (!toutAfficher)
			lst.add(false);

		return lst;
	}

	public void setPorteeAttributClasse(int numClasse, int numAttribut, String portee)
	{
		if (!"instance".equals(portee) && !"classe".equals(portee)) return;
		this.getAttribut(numClasse, numAttribut).setPortee(portee);
		this.sauvegarde();
	}

	public void setNomAttributClasse(int numClasse, int numAttribut, String nom)
	{
		this.getAttribut(numClasse, numAttribut).setNom(nom);
		this.sauvegarde();
	}

	public void setTypeAttributClasse(int numClasse, int numAttribut, String type)
	{
		if (type == null || type.trim().isEmpty()) return;

		this.getAttribut(numClasse, numAttribut).setType(type.trim());
		this.sauvegarde();
	}

	public void setVisibiliteAttributClasse(int numClasse, int numAttribut, String visibilite)
	{
		this.getAttribut(numClasse, numAttribut).setVisibilite(visibilite);
		this.sauvegarde();
	}

	public void setValeurInitAttributClasse(int numClasse, int numAttribut, String valeurInit)
	{
		this.getAttribut(numClasse, numAttribut).setValeurInit(this.videEnNull(valeurInit));
		this.sauvegarde();
	}

	public void setMultipliciteAttributClasse(int numClasse, int numAttribut, String multiplicite)
	{
		if (!this.multipliciteValide(multiplicite)) return;

		this.getAttribut(numClasse, numAttribut).setMultiplicite(this.videEnNull(multiplicite));
		this.sauvegarde();
	}

	public void ajouterPredefiniAttributClasse(int numClasse, int numAttribut, String predefini)
	{
		this.getAttribut(numClasse, numAttribut).ajouterPredefini(predefini);
		this.sauvegarde();
	}

	public void supprimerPredefiniAttributClasse(int numClasse, int numAttribut, int numPredefini)
	{
		if (numPredefini < 0 || numPredefini >= this.getAttribut(numClasse, numAttribut).getPredefini().size()) return;

		this.getAttribut(numClasse, numAttribut).supprimerPredefini(numPredefini);
		this.sauvegarde();
	}

	/* ============================================= */
	/*Méthodes pour récupérer les infos de Méthode : */
	/* ============================================= */

	private Methode getMethode(int numClasse, int numMethode)
	{
		return this.tabClasse.get(numClasse).getMethode(numMethode);
	}

	public int getNbMethodesClasse(int numClasse)
	{
		return this.tabClasse.get(numClasse).getNbMethodes();
	}

	public ArrayList<String> getMethodes(int numClasse)
	{
		boolean toutAfficher = true;
		ArrayList<String> lst = new ArrayList<String>();

		/* compartiment masqué : seulement le symbole de vue incomplète */
		if (!this.tabClasse.get(numClasse).getAfficheMethodes())
		{
			if (this.getNbMethodesClasse(numClasse) > 0) lst.add("...");
			return lst;
		}

		/* plus longue signature affichée, hors constructeurs */
		int largeur = 0;
		for (Methode m : this.tabClasse.get(numClasse).getMethodes())
			if (m.getEstVisible() && !m.getEstConstructeur())
				largeur = Math.max(largeur, m.getSignature().length());

		for (Methode m : this.tabClasse.get(numClasse).getMethodes())
			if (m.getEstVisible())
				lst.add(m.toString(largeur));
			else
				toutAfficher = false;

		if (!toutAfficher)
			lst.add("...");

		return lst;
	}

	public ArrayList<String> getNomMethodes(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Methode m : this.tabClasse.get(numClasse).getMethodes())
			lst.add((lst.size() + 1) + ". " + m.getNom());
		return lst;
	}

	public String getNomMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getNom();
	}

	public String validerNomMethode(int numClasse, int numMethode, String nom)
	{
		if (numClasse < 0 || numClasse >= this.tabClasse.size())
			return "Classe invalide.";
		if (numMethode < -1 || numMethode >= this.getNbMethodesClasse(numClasse))
			return "Méthode invalide.";
		if (!this.nomValide(nom))
			return ERREUR_NOM;

		ArrayList<String> types = new ArrayList<String>();
		if (numMethode >= 0)
			for (Attribut argument : this.getMethode(numClasse, numMethode).getArguments())
				types.add(argument.getType());

		return this.validerSignatureMethode(numClasse, numMethode, nom, types);
	}

	public String validerNomParametreMethode(int numClasse, int numMethode, int numParametre, String nom)
	{
		if (numClasse < 0 || numClasse >= this.tabClasse.size()
		 || numMethode < 0 || numMethode >= this.getNbMethodesClasse(numClasse)
		 || numParametre < -1 || numParametre >= this.getNbArgumentsMethode(numClasse, numMethode))
			return "Paramètre invalide.";

		for (int i = 0; i < this.getNbArgumentsMethode(numClasse, numMethode); i++)
			if (i != numParametre && this.getNomAttributMethode(numClasse, numMethode, i).equalsIgnoreCase(nom))
				return "Un paramètre de cette méthode porte déjà ce nom.";

		if (!this.nomValide(nom))
			return ERREUR_NOM;

		return null;
	}

	private String validerSignatureMethode(int numClasse, int numMethode, String nom, ArrayList<String> types)
	{
		for (int i = 0; i < this.getNbMethodesClasse(numClasse); i++)
		{
			if (i == numMethode) continue;

			Methode autre = this.getMethode(numClasse, i);
			if (!autre.getNom().equalsIgnoreCase(nom) || autre.getNbArguments() != types.size()) continue;

			boolean memesTypes = true;
			for (int j = 0; j < types.size(); j++)
				if (!autre.getArguments().get(j).getType().equalsIgnoreCase(types.get(j)))
				{
					memesTypes = false;
					break;
				}

			if (memesTypes)
				return "Une méthode de cette classe possède déjà ce nom et ces types de paramètres.";
		}

		return null;
	}

	public String validerSuppressionParametreMethode(int numClasse, int numMethode, int numParametre)
	{
		ArrayList<String> types = new ArrayList<String>();
		for (Attribut argument : this.getMethode(numClasse, numMethode).getArguments())
			types.add(argument.getType());
		types.remove(numParametre);

		return this.validerSignatureMethode(numClasse, numMethode, this.getNomMethode(numClasse, numMethode), types);
	}

	public String validerAjoutParametreMethode(int numClasse, int numMethode)
	{
		if (numClasse < 0 || numClasse >= this.tabClasse.size()
		 || numMethode < 0 || numMethode >= this.getNbMethodesClasse(numClasse))
			return "Méthode invalide.";

		ArrayList<String> types = new ArrayList<String>();
		for (Attribut argument : this.getMethode(numClasse, numMethode).getArguments())
			types.add(argument.getType());
		types.add("int");

		return this.validerSignatureMethode(numClasse, numMethode,
			this.getNomMethode(numClasse, numMethode), types);
	}

	public String validerTypeParametreMethode(int numClasse, int numMethode, int numParametre, String type)
	{
		if (numClasse < 0 || numClasse >= this.tabClasse.size()
		 || numMethode < 0 || numMethode >= this.getNbMethodesClasse(numClasse)
		 || numParametre < 0 || numParametre >= this.getNbArgumentsMethode(numClasse, numMethode))
			return "Paramètre invalide.";
		if (type == null || type.trim().isEmpty())
			return "Le type est obligatoire.";

		ArrayList<String> types = new ArrayList<String>();
		for (int i = 0; i < this.getNbArgumentsMethode(numClasse, numMethode); i++)
			types.add(i == numParametre ? type : this.getTypeAttributMethode(numClasse, numMethode, i));

		return this.validerSignatureMethode(numClasse, numMethode,
			this.getNomMethode(numClasse, numMethode), types);
	}

	public String getVisibiliteMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getVisibilite();
	}

	public String getTypeRenvoiMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getTypeRenvoi();
	}

	public int getNbArgumentsMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getNbArguments();
	}

	public ArrayList<String> getStereotypesMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getStereotype();
	}

	public boolean getEstStatiqueMethode(int numClasse, int numMethode)
	{
		return "classe".equals(this.getMethode(numClasse, numMethode).getPortee());
	}

	public void setPorteeMethode(int numClasse, int numMethode, String portee)
	{
		if (!"instance".equals(portee) && !"classe".equals(portee)) return;
		this.getMethode(numClasse, numMethode).setPortee(portee);
		this.sauvegarde();
	}

	/* Pour chaque ligne renvoyée par getMethodes : true si elle doit être soulignée (portée classe) */
	public ArrayList<Boolean> getSoulignementMethodesClasse(int numClasse)
	{
		ArrayList<Boolean> lst = new ArrayList<Boolean>();
		if (!this.tabClasse.get(numClasse).getAfficheMethodes()) return lst;

		boolean toutAfficher = true;
		for (Methode m : this.tabClasse.get(numClasse).getMethodes())
			if (m.getEstVisible())
				lst.add("classe".equals(m.getPortee()));
			else
				toutAfficher = false;

		if (!toutAfficher)
			lst.add(false);

		return lst;
	}

	public ArrayList<String> getPredefinisMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getPredefini();
	}

	public boolean getEstVisibleMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getEstVisible();
	}

	public void setEstVisibleMethode(boolean estVisible, int numClasse, int numMethode)
	{
		this.getMethode(numClasse, numMethode).setEstVisible(estVisible);
		this.sauvegarde();
	}

	public void setNomMethode(int numClasse, int numMethode, String nom)
	{
		this.getMethode(numClasse, numMethode).setNom(nom);
		this.sauvegarde();
	}

	public void setVisibiliteMethode(int numClasse, int numMethode, String visibilite)
	{
		this.getMethode(numClasse, numMethode).setVisibilite(visibilite);
		this.sauvegarde();
	}

	public void setTypeRenvoiMethode(int numClasse, int numMethode, String typeRenvoi)
	{
		this.getMethode(numClasse, numMethode).setTypeRenvoi(typeRenvoi);
		this.sauvegarde();
	}

	public void ajouterPredefiniMethode(int numClasse, int numMethode, String predefini)
	{
		this.getMethode(numClasse, numMethode).ajouterPredefini(predefini);
		this.sauvegarde();
	}

	public void supprimerPredefiniMethode(int numClasse, int numMethode, int numPredefini)
	{
		if (numPredefini < 0 || numPredefini >= this.getMethode(numClasse, numMethode).getPredefini().size()) return;

		this.getMethode(numClasse, numMethode).supprimerPredefini(numPredefini);
		this.sauvegarde();
	}

	public void supprimerAttributClasse(int numClasse, int numAttribut)
	{
		this.tabClasse.get(numClasse).supprimerAttribut(numAttribut);
		this.sauvegarde();
	}

	public void ajouterAttributClasse(int numClasse, String nomAttribut)
	{
		this.tabClasse.get(numClasse).ajouterAttribut(nomAttribut);
		this.sauvegarde();
	}

	public void supprimerAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		this.getMethode(numClasse, numMethode).supprimerAttribut(numAttribut);
		this.sauvegarde();
	}

	public void ajouterAttributMethode(int numClasse, int numMethode, String nomAttribut)
	{
		this.getMethode(numClasse, numMethode).ajouterAttribut(nomAttribut);
		this.sauvegarde();
	}

	public void ajouterMethode(int numClasse, String nomMethode)
	{
		this.tabClasse.get(numClasse).ajouterMethode(nomMethode);
		this.sauvegarde();
	}

	public void supprimerMethode(int numClasse, int numMethode)
	{
		this.tabClasse.get(numClasse).supprimerMethode(numMethode);
		this.sauvegarde();
	}

	/* ========================================================= */
	/*Méthodes pour récupérer les infos de Attribut de méthode: */
	/* ========================================================= */

	public ArrayList<String> getNomsAttributsMethode(int numClasse, int numMethode)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Attribut a : this.getMethode(numClasse, numMethode).getArguments())
			lst.add(a.getNom());
		return lst;
	}

	public String getNomAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		return this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).getNom();
	}

	public String getTypeAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		return this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).getType();
	}

	public boolean getEstVisibleAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		return this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).getEstVisible();
	}

	public void setEstVisibleAttributMethode(boolean estVisible, int numClasse, int numMethode, int numAttribut)
	{
		this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).setEstVisible(estVisible);
		this.sauvegarde();
	}

	public void setNomAttributMethode(int numClasse, int numMethode, int numAttribut, String nom)
	{
		this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).setNom(nom);
		this.sauvegarde();
	}

	public void setTypeAttributMethode(int numClasse, int numMethode, int numAttribut, String type)
	{
		this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).setType(type);
		this.sauvegarde();
	}

	/* ============================================== */
	/*Méthodes pour récupérer les infos de Relation : */
	/* ============================================== */

	/* Numéros de toutes les relations qui touchent la classe */
	public ArrayList<Integer> getNumRelationsClasse(int numClasse)
	{
		ArrayList<Integer> lst    = new ArrayList<Integer>();
		Classe             classe = this.tabClasse.get(numClasse);

		for (int i = 0; i < this.tabRelation.size(); i++)
			if (this.tabRelation.get(i).getClasseMere() == classe || this.tabRelation.get(i).getClasseFille() == classe)
				lst.add(i);

		return lst;
	}

	/* Le numéro rend le libellé unique : une JComboBox ne distingue pas deux textes identiques */
	public String getLibelleRelation(int numRel)
	{
		Relation r = this.tabRelation.get(numRel);
		return (numRel + 1) + ". " + r.getTypeRel() + " : " + r.getClasseMere().getNom() + " - " + r.getClasseFille().getNom();
	}

	public int getNbRelation() { return this.tabRelation.size(); }

	public int getIndiceClasseMereRelation(int numRel)
	{
		return this.tabClasse.indexOf(this.tabRelation.get(numRel).getClasseMere());
	}

	public int getIndiceClasseFilleRelation(int numRel)
	{
		return this.tabClasse.indexOf(this.tabRelation.get(numRel).getClasseFille());
	}

	public String getMultipliciteMereRelation(int numRel)
	{
		return this.tabRelation.get(numRel).getMultipliciteClMere();
	}

	public String getMultipliciteFilleRelation(int numRel)
	{
		return this.tabRelation.get(numRel).getMultipliciteClFille();
	}

	public String getTypeRel(int numRel)
	{
		return this.tabRelation.get(numRel).getTypeRel();
	}

	public String[] getTypesLien(int numRel)
	{
		if (numRel < 0 || numRel >= this.tabRelation.size()) return new String[0];

		Relation relation = this.tabRelation.get(numRel);
		String typeActuel = relation.getTypeRel();
		ArrayList<String> types = new ArrayList<String>();
		types.add("association");

		if ("heritage".equals(typeActuel)
		 || !this.estAncetre(relation.getClasseFille(), relation.getClasseMere()))
			types.add("heritage");

		if ("implementation".equals(typeActuel)
		 || (relation.getClasseMere().getStereotype().contains("interface")
		     && relation.getClasseMere() != relation.getClasseFille()))
			types.add("implementation");

		return types.toArray(new String[0]);
	}

	public String getRoleMereRelation (int numRel) { return this.tabRelation.get(numRel).getRoleClMere();  }
	public String getRoleFilleRelation(int numRel) { return this.tabRelation.get(numRel).getRoleClFille(); }
	public String getSensRelation     (int numRel) { return this.tabRelation.get(numRel).getSens();        }

	/* -1 si la relation n'a pas de classe-association */
	public int getIndiceClasseAssociationRelation(int numRel)
	{
		return this.tabClasse.indexOf(this.tabRelation.get(numRel).getClasseAssociation());
	}

	public String getNomClasseAssociationRelation(int numRel)
	{
		Classe classeAsso = this.tabRelation.get(numRel).getClasseAssociation();
		return (classeAsso == null) ? null : classeAsso.getNom();
	}

	public void setMultipliciteMereRelation(int numRel, String multiplicite)
	{
		if (!this.multipliciteValide(multiplicite)) return;

		this.tabRelation.get(numRel).setMultipliciteClMere(this.videEnNull(multiplicite));
		this.sauvegarde();
	}

	public void setMultipliciteFilleRelation(int numRel, String multiplicite)
	{
		if (!this.multipliciteValide(multiplicite)) return;

		this.tabRelation.get(numRel).setMultipliciteClFille(this.videEnNull(multiplicite));
		this.sauvegarde();
	}

	public void setRoleMereRelation(int numRel, String role)
	{
		this.tabRelation.get(numRel).setRoleClMere(this.videEnNull(role));
		this.sauvegarde();
	}

	public void setRoleFilleRelation(int numRel, String role)
	{
		this.tabRelation.get(numRel).setRoleClFille(this.videEnNull(role));
		this.sauvegarde();
	}

	/* Renvoie null si tout va bien, sinon le message d'erreur */
	public String setTypeRel(int numRel, String typeRel)
	{
		Relation r = this.tabRelation.get(numRel);

		if (!"association".equals(typeRel) && !"implementation".equals(typeRel) && !"heritage".equals(typeRel))
			return "Type de lien inconnu : " + typeRel;

		if (typeRel.equals(r.getTypeRel())) return null;

		if ("implementation".equals(typeRel) && !r.getClasseMere().getStereotype().contains("interface"))
			return r.getClasseMere().getNom() + " n'est pas une interface.";

		if ("implementation".equals(typeRel) && r.getClasseMere() == r.getClasseFille())
			return "Une interface ne peut pas s'implémenter elle-même.";

		if ("heritage".equals(typeRel) && this.estAncetre(r.getClasseFille(), r.getClasseMere()))
			return "Héritage circulaire impossible.";

		if ("heritage".equals(typeRel) && this.estFeuille(r.getClasseMere()))
			return r.getClasseMere().getNom() + " est une feuille : elle ne peut pas avoir de sous-classe.";

		if ("implementation".equals(typeRel) && this.getInterfaces(r.getClasseFille()).contains(r.getClasseMere()))
			return "Cette interface est déjà implémentée.";

		if (!"association".equals(typeRel)) r.setClasseAssociation(null);

		r.setTypeRel(typeRel);
		this.sauvegarde();
		return null;
	}

	public void setSensRelation(int numRel, String sens)
	{
		if (!"bidirectionnel".equals(sens) && !"versMere".equals(sens) && !"versFille".equals(sens)) return;
		this.tabRelation.get(numRel).setSens(sens);
		this.sauvegarde();
	}

	/* Les deux sens, puis vers la fille, puis vers la mère */
	public void changerSensRelation(int numRel)
	{
		switch (this.getSensRelation(numRel))
		{
			case "bidirectionnel" -> this.setSensRelation(numRel, "versFille");
			case "versFille"      -> this.setSensRelation(numRel, "versMere");
			default               -> this.setSensRelation(numRel, "bidirectionnel");
		}
	}

	/* nomClasse null ou vide : retire la classe-association. Renvoie null si tout va bien, sinon le message d'erreur */
	public String setClasseAssociationRelation(int numRel, String nomClasse)
	{
		if (numRel < 0 || numRel >= this.tabRelation.size())
			return "Relation invalide.";

		Relation relation = this.tabRelation.get(numRel);

		if (nomClasse == null || nomClasse.trim().isEmpty())
		{
			relation.setClasseAssociation(null);
			this.sauvegarde();
			return null;
		}

		Classe classeAsso = this.getClasseParNom(nomClasse.trim());

		if (classeAsso == null)
			return "Classe introuvable : " + nomClasse;
		if (!"association".equals(relation.getTypeRel()))
			return "Seule une association peut avoir une classe-association.";
		if (classeAsso == relation.getClasseMere() || classeAsso == relation.getClasseFille())
			return "La classe-association doit être différente des deux classes reliées.";

		relation.setClasseAssociation(classeAsso);
		this.sauvegarde();
		return null;
	}

	private String videEnNull(String valeur)
	{
		return (valeur == null || valeur.trim().isEmpty()) ? null : valeur.trim();
	}

		/* Libre : lettres, chiffres, *, points et virgules (1, 0..1, 1..*, 1..n, "0, 2..5") */
	public boolean multipliciteValide(String mult)
	{
		return mult == null || mult.matches("[\\p{L}\\d*., ]*");
	}

	/* Nom de l'autre classe de chaque association. Numéroté s'il est en double : "Matiere", "Matiere (2)" */
	public ArrayList<String> getNomMultiplicite(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();

		for (int numRel : this.getNumRelationsClasse(numClasse))
		{
			Relation r   = this.tabRelation.get(numRel);
			Classe autre = (r.getClasseMere() == this.tabClasse.get(numClasse)) ? r.getClasseFille() : r.getClasseMere();
			String nom   = autre.getNom();

			for (int nb = 2; lst.contains(nom); nb++)
				nom = autre.getNom() + " (" + nb + ")";

			lst.add(nom);
		}
		return lst;
	}

	public int getIndiceRelation(int numClasse, String nomAutreClasse)
	{
		Classe classe = this.tabClasse.get(numClasse);

		for (int i = 0; i < this.tabRelation.size(); i++)
		{
			Relation r = this.tabRelation.get(i);
			if (!"association".equals(r.getTypeRel())) continue;

			if ((r.getClasseMere()  == classe && r.getClasseFille().getNom().equals(nomAutreClasse))
			 || (r.getClasseFille() == classe && r.getClasseMere ().getNom().equals(nomAutreClasse)))
				return i;
		}
		return -1;
	}

	public String ajouterRelation(int indice, String nom, String implementation, String multMere, String multFille)
	{
		if (indice < 0 || indice >= this.tabClasse.size())
			return "Sélectionne d’abord une classe.";

		Classe source = this.tabClasse.get(indice);
		Classe cible  = this.getClasseParNom(nom);

		if (cible == null)   return "Classe introuvable : " + nom;
		if (cible == source && implementation.equals("interface")) return "Choisis une autre classe.";

		if (implementation.equals("interface"))
		{
			if (!cible.getStereotype().contains("interface"))
				return nom + " n’est pas une interface.";

			if (this.getInterfaces(source).contains(cible))
				return "Cette interface est déjà implémentée.";

			this.tabRelation.add(new Relation(cible, source, "implementation"));
		}
		else
		{
			if (!this.multipliciteValide(multMere) || !this.multipliciteValide(multFille))
				return "Multiplicité invalide (exemples : 1, 0..1, *, 1..*).";
			this.tabRelation.add(new Relation(source, cible, this.videEnNull(multMere), this.videEnNull(multFille), null, null, "association", "bidirectionnel", null));
		}

		this.sauvegarde();
		return null;
	}

	public void ajouterStereotypeClasse(int indiceClasse, String stereotype)
	{
		this.tabClasse.get(indiceClasse).ajouterStereotype(stereotype);
		this.sauvegarde();
	}

	public void ajouterStereotypeMethode(int indiceClasse, int numMethode, String stereotype)
	{
		this.getMethode(indiceClasse, numMethode).ajouterStereotype(stereotype);
		this.sauvegarde();
	}

	public void ajouterStereotypeAttributClasse(int indiceClasse, int numAttribut, String stereotype)
	{
		this.tabClasse.get(indiceClasse).getAttribut(numAttribut).ajouterStereotype(stereotype);
		this.sauvegarde();
	}

	public void supprimerStereotypeClasse(int indiceClasse, int stereotype)
	{
		this.tabClasse.get(indiceClasse).supprimerStereotype(stereotype);
		this.sauvegarde();
	}

	public void supprimerStereotypeMethode(int indiceClasse, int numMethode, int stereotype)
	{
		this.getMethode(indiceClasse, numMethode).supprimerStereotype(stereotype);
		this.sauvegarde();
	}

	public void supprimerStereotypeAttributClasse(int indiceClasse, int numAttribut, int stereotype)
	{
		this.tabClasse.get(indiceClasse).getAttribut(numAttribut).supprimerStereotype(stereotype);
		this.sauvegarde();
	}

	public void supprimerHeritage(int numClasse)
	{
		Classe fille = this.tabClasse.get(numClasse);

		for (int i = this.tabRelation.size() - 1; i >= 0; i--)
		{
			Relation r = this.tabRelation.get(i);

			if ("heritage".equals(r.getTypeRel()) && r.getClasseFille() == fille)
				this.tabRelation.remove(i);
		}

		this.sauvegarde();
	}

	/* Supprime ce lien et aucun autre */
	public void supprimerRelation(int numRel)
	{
		if (numRel < 0 || numRel >= this.tabRelation.size()) return;

		this.tabRelation.remove(numRel);
		this.sauvegarde();
	}

	/* Supprime tous les liens, sauf l'héritage, entre les deux classes */
	public void supprimerRelation(int numClasse, String nomAutreClasse)
	{
		Classe classe = this.tabClasse.get(numClasse);

		for (int i = this.tabRelation.size() - 1; i >= 0; i--)
		{
			Relation r = this.tabRelation.get(i);

			if ("implementation".equals(r.getTypeRel()) && r.getClasseFille() == classe && r.getClasseMere().getNom().equals(nomAutreClasse))

				this.tabRelation.remove(i);
		}

		this.sauvegarde();
	}

	/* ============================================== */
	/*Fichier                                         */
	/* ============================================== */

	/* En cas d'échec, la raison est donnée par getErreurOuverture */
	public boolean ouvrirFichier(String nomFichier)
	{
		ArrayList<Classe>   classes   = new ArrayList<Classe>();
		ArrayList<Relation> relations = new ArrayList<Relation>();
		String              nomLu;

		try
		{
			nomLu = this.lireFichier(nomFichier, classes, relations);
		}
		catch (JDOMException | IOException | RuntimeException e)
		{
			this.erreurOuverture = Lecture.messageErreur(e);
			return false;
		}

		this.tabClasse       = classes;
		this.tabRelation     = relations;
		this.nomFichier      = nomFichier;
		this.nom             = this.videEnNull(nomLu);
		this.erreurOuverture = null;

		this.tabHistorique.clear();
		this.cptHistorique = -1;

		this.sauvegarde();
		this.xmlEnregistre = this.getXmlInterne();
		return true;
	}

	public String getErreurOuverture() { return this.erreurOuverture; }

	/* Lit avec la DTD de l'application, pour ouvrir un fichier même si la DTD n'est pas dans son dossier.
	   Sinon (autre chemin de DTD, autre encodage), lit avec la DTD indiquée par le fichier.
	   Renvoie le nom du diagramme. */
	private String lireFichier(String nomFichier, ArrayList<Classe> classes, ArrayList<Relation> relations) throws JDOMException, IOException
	{
		try
		{
			return Lecture.lireEdition(Files.readString(Path.of(nomFichier)), Diagramme.getCheminDtd(), classes, relations);
		}
		catch (JDOMException | IOException premiereErreur)
		{
			classes  .clear();
			relations.clear();

			try
			{
				String nomLu = Lecture.lireNom(nomFichier);
				classes  .addAll(Lecture.lireXML(nomFichier));
				relations.addAll(Lecture.lireXMLRelation(nomFichier, classes));
				return nomLu;
			}
			catch (FileNotFoundException e) { throw premiereErreur; }
		}
	}

	private static String getCheminDtd()
	{
		try
		{
			return new File(Diagramme.class.getResource("/source/metier/xml/diagramme.dtd").toURI()).getPath();
		}
		catch (Exception e) { return "diagramme.dtd"; }
	}

	public boolean estDtdManquante(String nomFichier)
	{
		return !Files.exists(Path.of(nomFichier).resolveSibling("diagramme.dtd"));
	}

	/* Copie la DTD à côté du fichier. Renvoie null si tout s'est bien passé, sinon le message d'erreur */
	public String copierDtd(String nomFichier)
	{
		try
		{
			Files.copy(Path.of(Diagramme.getCheminDtd()), Path.of(nomFichier).resolveSibling("diagramme.dtd"));
			return null;
		}
		catch (IOException e) { return "Le fichier diagramme.dtd n'a pas pu être copié."; }
	}

	public void deplacerClasse(int i, int x, int y)
	{
		this.tabClasse.get(i).setPosX(x);
		this.tabClasse.get(i).setPosY(y);
	}

	/* Renvoie null si tout s'est bien passé, sinon le message d'erreur */
	public String enregistrer(String nomFichier)
	{
		Path temporaire = Path.of(nomFichier + "." + System.nanoTime() + ".tmp");

		try
		{
			Files.writeString(temporaire, Ecriture.ecrireXML(nomFichier, this.nom, this.tabClasse, this.tabRelation, false));
			Files.move(temporaire, Path.of(nomFichier), StandardCopyOption.REPLACE_EXISTING);
		}
		catch (IOException e)
		{
			try { Files.deleteIfExists(temporaire); }
			catch (IOException ignored) {}

			return "Le fichier n'a pas pu être enregistré : " + nomFichier;
		}
		
		this.nomFichier    = nomFichier;
		this.xmlEnregistre = this.getXmlInterne();
		return null;
	}

	public String exporterPDF(String nomFichier, int largeurImage, int hauteurImage,
	                          int largeurPage, int hauteurPage, BiFunction<Integer, Integer, int[]> bandes)
	{
		return EcriturePDF.ecrirePDF(nomFichier, largeurImage, hauteurImage, largeurPage, hauteurPage, bandes);
	}

	public boolean getEstModifie() { return !this.getXmlInterne().equals(this.xmlEnregistre); }

	public String getXmlEdition()
	{
		return Ecriture.ecrireXML(this.nomFichier, this.nom, this.tabClasse, this.tabRelation, false);
	}

	/* Nom de fichier fixe : changer de fichier ne doit pas compter comme une modification.
	   "" représente l'absence de nom, pour qu'annuler ne fige pas un nom par défaut. */
	private String getXmlInterne()
	{
		return Ecriture.ecrireXML("diagramme.xml", this.nom != null ? this.nom : "", this.tabClasse, this.tabRelation, false);
	}

	public String appliquerXml(String xml)
	{
		ArrayList<Classe>   classes   = new ArrayList<Classe>();
		ArrayList<Relation> relations = new ArrayList<Relation>();
		String              nomLu;

		try
		{
			nomLu = Lecture.lireEdition(xml, Diagramme.getCheminDtd(), classes, relations);
		}
		catch (JDOMException | IOException | RuntimeException e)
		{
			return "Impossible d’appliquer le XML : " + Lecture.messageErreur(e);
		}

		/* le nom proposé par défaut, laissé tel quel, ne devient pas un nom choisi */
		if (this.nom == null && Ecriture.nomDiagramme(this.nomFichier).equals(nomLu))
			nomLu = null;

		this.nom         = this.videEnNull(nomLu);
		this.tabClasse   = classes;
		this.tabRelation = relations;
		this.sauvegarde();
		return null;
	}

	public void positionnerSansCroisement(int largeurCase, int hauteurCase)
	{
		int nbClasses = this.tabClasse.size();
		if (nbClasses == 0) return;

		int nbColonnes = (int) Math.ceil(Math.sqrt(nbClasses));

		/* place[i] = numéro de la case de la grille occupée par la classe i */
		int[] place = new int[nbClasses];
		for (int i = 0; i < nbClasses; i++)
			place[i] = i;

		/* indices des classes de chaque relation, calculés une seule fois */
		int[][] liens = new int[this.tabRelation.size()][];
		for (int i = 0; i < liens.length; i++)
			liens[i] = new int[] { this.getIndiceClasseMereRelation(i), this.getIndiceClasseFilleRelation(i) };

		long    fin          = System.currentTimeMillis() + DUREE_MAX_PLACEMENT;
		int     meilleur     = this.compterCroisements(place, nbColonnes, liens, Integer.MAX_VALUE);
		boolean amelioration = true;

		while (amelioration && meilleur > 0)
		{
			amelioration = false;

			for (int a = 0; a < nbClasses; a++)
				for (int b = a + 1; b < nbClasses && System.currentTimeMillis() < fin; b++)
				{
					int tmp = place[a]; place[a] = place[b]; place[b] = tmp;      // on essaie d'échanger

					int nb = this.compterCroisements(place, nbColonnes, liens, meilleur);
					if (nb < meilleur)
					{
						meilleur     = nb;
						amelioration = true;
					}
					else
					{
						tmp = place[a]; place[a] = place[b]; place[b] = tmp;      // pas mieux : on annule
					}
				}
		}

		for (int i = 0; i < nbClasses; i++)
		{
			this.tabClasse.get(i).setPosX(50 + (place[i] % nbColonnes) * largeurCase);
			this.tabClasse.get(i).setPosY(50 + (place[i] / nbColonnes) * hauteurCase);
		}

		this.sauvegarde();
	}

	/* S'arrête dès que limite est atteinte : le placement ne peut plus être meilleur */
	private int compterCroisements(int[] place, int nbColonnes, int[][] liens, int limite)
	{
		int nb = 0;

		for (int r1 = 0; r1 < liens.length && nb < limite; r1++)
		{
			int a = liens[r1][0], b = liens[r1][1];

			/* Lien qui passe sur une troisième classe */
			for (int k = 0; k < place.length; k++)
				if (k != a && k != b && a != b
				&& this.passeSur(place[a], place[b], place[k], nbColonnes))
					nb++;

			for (int r2 = r1 + 1; r2 < liens.length; r2++)
			{
				int c = liens[r2][0], d = liens[r2][1];

				/* Deux liens qui partent de la même classe ne se "croisent" pas */
				if (a == c || a == d || b == c || b == d) continue;

				if (this.cote(place[a], place[b], place[c], nbColonnes) * this.cote(place[a],
				place[b], place[d], nbColonnes) <= 0
				 && this.cote(place[c], place[d], place[a], nbColonnes) * this.cote(place[c],
				 place[d], place[b], nbColonnes) <= 0)
					nb++;
			}
		}

		return nb;
	}

	/* true si le lien de la case a à la case b passe à moins de 0,3 case de la case p */
	private boolean passeSur(int a, int b, int p, int nbColonnes)
	{
		int dx = b % nbColonnes - a % nbColonnes, dy = b / nbColonnes - a / nbColonnes;
		int px = p % nbColonnes - a % nbColonnes, py = p / nbColonnes - a / nbColonnes;

		int longueur = dx * dx + dy * dy;      // au carré, pour éviter les racines
		int avance   = px * dx + py * dy;
		int ecart    = px * dy - py * dx;

		return avance > 0 && avance < longueur && ecart * ecart < 0.09 * longueur;
	}

	/* Côté du lien [a b] où se trouve la case p : -1 ou 1, et 0 si elle est dessus */
	private int cote(int a, int b, int p, int nbColonnes)
	{
		int dx = b % nbColonnes - a % nbColonnes, dy = b / nbColonnes - a / nbColonnes;
		int px = p % nbColonnes - a % nbColonnes, py = p / nbColonnes - a / nbColonnes;

		int ecart = px * dy - py * dx;
		if (ecart != 0) return Integer.signum(ecart);

		/* p est aligné avec le lien : avant a, sur le lien ou après b */
		int avance = px * dx + py * dy;
		if (avance < 0) return -1;
		return avance > dx * dx + dy * dy ? 1 : 0;
	}

	/* Affiche tout si au moins un attribut est masqué, sinon masque tout */
	public void basculerAttributsClasse(int numClasse)
	{
		boolean afficher = false;
		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			if (!a.getEstVisible()) afficher = true;

		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			a.setEstVisible(afficher);

		this.sauvegarde();
	}

	public void basculerMethodesClasse(int numClasse)
	{
		boolean afficher = false;
		for (Methode m : this.tabClasse.get(numClasse).getMethodes())
			if (!m.getEstVisible()) afficher = true;

		for (Methode m : this.tabClasse.get(numClasse).getMethodes())
			m.setEstVisible(afficher);

		this.sauvegarde();
	}

	public String getArbo()
	{
		if (this.tabClasse == null) return null;
		String sRep = "diagramme\n";

		for (int i = 0; i < this.tabClasse.size(); i++)
		{
			Classe  c              = this.tabClasse.get(i);
			boolean derniereClasse = (i == this.tabClasse.size() - 1);

			sRep += (derniereClasse ? "└── " : "├── ") + c.getNom() + "\n";

			String decalage = derniereClasse ? "    " : "│   ";

			sRep += decalage + "Attributs\n";
			for (int j = 0; j < c.getAttributs().size(); j++)
			{
				boolean dernierAttribut = (j == c.getAttributs().size() - 1);

				sRep += decalage + (dernierAttribut ? "└── " : "├── ") + c.getAttributs().get(j).getNom() + "\n";
			}

			sRep += decalage + "Méthodes\n";
			for (int k = 0; k < c.getMethodes().size(); k++)
			{
				boolean derniereMethode = (k == c.getMethodes().size()-1);
				sRep += decalage + (derniereMethode ? "└── " : "├── ") + c.getMethodes().get(k).getNom() + "\n";
			}
		}

		return sRep;
	}

	/* Ajoute une étape à l'historique, seulement si le diagramme a changé */
	public void sauvegarde()
	{
		String xml = this.getXmlInterne();

		if (this.cptHistorique >= 0 && xml.equals(this.tabHistorique.get(this.cptHistorique))) return;

		while (this.tabHistorique.size() > this.cptHistorique + 1)
			this.tabHistorique.remove(this.tabHistorique.size() - 1);

		this.tabHistorique.add(xml);

		if (this.tabHistorique.size() > NB_MAX_HISTORIQUE)
			this.tabHistorique.remove(0);

		this.cptHistorique = this.tabHistorique.size() - 1;
	}

	/* Renvoie true si le diagramme a changé */
	public boolean retour()
	{
		this.sauvegarde(); /* un déplacement saisi en X / Y n'est pas encore dans l'historique */
		return this.chargerHistorique(this.cptHistorique - 1);
	}

	/* Renvoie true si le diagramme a changé */
	public boolean avance()
	{
		this.sauvegarde();
		return this.chargerHistorique(this.cptHistorique + 1);
	}

	private boolean chargerHistorique(int etape)
	{
		if (etape < 0 || etape >= this.tabHistorique.size()) return false;

		ArrayList<Classe>   classes   = new ArrayList<Classe>();
		ArrayList<Relation> relations = new ArrayList<Relation>();
		String              nomLu;

		try
		{
			nomLu = Lecture.lireEdition(this.tabHistorique.get(etape), Diagramme.getCheminDtd(), classes, relations);
		}
		catch (JDOMException | IOException | RuntimeException e)
		{
			return false;
		}

		this.nom           = this.videEnNull(nomLu);
		this.tabClasse     = classes;
		this.tabRelation   = relations;
		this.cptHistorique = etape;
		return true;
	}

	public int getNumMembreAffiche(int numClasse, boolean attribut, int ligne)
	{
		Classe classe = this.tabClasse.get(numClasse);
		int    cpt    = 0;

		if (!(attribut ? classe.getAfficheAttributs() : classe.getAfficheMethodes())) return -1;

		int nb = attribut ? classe.getAttributs().size() : classe.getMethodes().size();

		for (int i = 0; i < nb; i++)
		{
			boolean visible = attribut ? classe.getAttributs().get(i).getEstVisible()
			                           : classe.getMethodes ().get(i).getEstVisible();
			if (visible && cpt++ == ligne) return i;
		}
		return -1;
	}
}
