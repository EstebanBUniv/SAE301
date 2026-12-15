package source;

import source.metier.classe.*;
import source.ihm.FramePrincipale;
import source.metier.lectureEcriture.Lecture;
import source.metier.lectureEcriture.Ecriture;
import source.metier.lectureEcriture.EcriturePDF;
import java.io.IOException;
import java.awt.geom.Line2D;
import java.util.*;
import org.jdom2.JDOMException;

public class Controleur
{
	private FramePrincipale     frm;
	private ArrayList<Classe>   tabClasse;
	private ArrayList<Relation> tabRelation;
	private ArrayList<String>   tabHistorique;
	private int                 cptHistorique;
	private String              nomFichier;

	public Controleur()
	{
		this.tabClasse     = new ArrayList<Classe>();
		this.tabRelation   = new ArrayList<Relation>();
		this.frm           = new FramePrincipale(this);
		this.tabHistorique = new ArrayList<String>();
		this.cptHistorique = 0;
		this.nomFichier    = null;
	}

	/* ============================================ */
	/*Méthodes pour récupérer les infos de Classe : */
	/* ============================================ */

	public int               getNbClasses        ()              { return this.tabClasse.size();                                     }
	public String            getNomClasse        (int numClasse) { return this.tabClasse.get(numClasse).getNom();                    }
	public String            getVisibiliteClasse (int numClasse) { return this.tabClasse.get(numClasse).getVisibilite();             }
	public ArrayList<String> getStereotypesClasse(int numClasse) { return this.tabClasse.get(numClasse).getStereotype();             }
	public ArrayList<String> getPredefinisClasse (int numClasse) { return this.tabClasse.get(numClasse).getPredefini();              }
	public int               getNbInterfaces     (int numClasse) { return this.getInterfaces(this.tabClasse.get(numClasse)).size();  }
	public int               getPosXClasse       (int numClasse) { return this.tabClasse.get(numClasse).getPosX();                   }
	public int               getPosYClasse       (int numClasse) { return this.tabClasse.get(numClasse).getPosY();                   }
	public boolean           getAfficheAttributsClasse(int numClasse) { return this.tabClasse.get(numClasse).getAfficheAttributs();  }
	public boolean           getAfficheMethodesClasse (int numClasse) { return this.tabClasse.get(numClasse).getAfficheMethodes();   }

	private boolean nomValide(String nom)
	{
		return nom != null && !nom.isEmpty()
			&& Character.isLetter(nom.codePointAt(0))
			&& nom.codePoints().allMatch(Character::isLetterOrDigit);
	}

	public String validerNomClasse(int indice, String nom)
	{
		if (indice < 0 || indice >= this.tabClasse.size())
			return "Classe invalide.";

		if (!this.nomValide(nom))
			return "Le nom doit contenir uniquement des lettres et des chiffres, sans espaces ni caractères spéciaux.";

		for (int i = 0; i < this.tabClasse.size(); i++)
		{
			if (i != indice && this.tabClasse.get(i).getNom().equalsIgnoreCase(nom))
				return "Une classe porte déjà ce nom.";
		}

		return null;
	}

	public String validerNouveauNomClasse(String nom)
	{
		if (!this.nomValide(nom))
			return "Le nom doit contenir uniquement des lettres et des chiffres, sans espaces ni caractères spéciaux.";

		for (Classe classe : this.tabClasse)
			if (classe.getNom().equalsIgnoreCase(nom))
				return "Une classe porte déjà ce nom.";

		return null;
	}

	public String ajouterClasse(String nom)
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
				if (classe.getPosX() == x && classe.getPosY() == y)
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
		this.modifie();
		this.frm.selectionnerClasse(this.tabClasse.size() - 1);
		return null;
	}

	public void supprimerClasse(int indice)
	{
		if (indice < 0 || indice >= this.tabClasse.size()) return;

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
		this.modifie();
		this.frm.deselectionnerClasse();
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

	public void setNomClasse        (int numClasse, String nom)        { this.tabClasse.get(numClasse).setNom(nom);               this.modifie(); }
	public void setVisibiliteClasse (int numClasse, String visibilite) { this.tabClasse.get(numClasse).setVisibilite(visibilite); this.modifie(); }
	public void ajouterPredefiniClasse  (int numClasse, String predefini)  { this.tabClasse.get(numClasse).ajouterPredefini(predefini); this.modifie(); }
	public void supprimerPredefiniClasse(int numClasse, int numPredefini)  { this.tabClasse.get(numClasse).supprimerPredefini(numPredefini); this.modifie(); }
	public void setPosXClasse       (int numClasse, int posX)          { this.tabClasse.get(numClasse).setPosX(posX);             this.modifie(); }
	public void setPosYClasse       (int numClasse, int posY)          { this.tabClasse.get(numClasse).setPosY(posY);             this.modifie(); }
	public void setAfficheAttributsClasse(int numClasse, boolean affiche) { this.tabClasse.get(numClasse).setAfficheAttributs(affiche); this.modifie(); }
	public void setAfficheMethodesClasse (int numClasse, boolean affiche) { this.tabClasse.get(numClasse).setAfficheMethodes (affiche); this.modifie(); }

	public void setClasseHeritee(int numClasse, String nomMere)
	{
		if (numClasse < 0 || numClasse >= this.tabClasse.size()) return;

		Classe mere  = this.getClasseParNom(nomMere);
		Classe fille = this.tabClasse.get(numClasse);

		if (mere == null) return;
		if (mere.getStereotype().contains("interface")) return;

		// Refuse un héritage circulaire.
		for (Classe c = mere; c != null; c = this.getClasseMere(c))
			if (c == fille) return;

		for (int i = this.tabRelation.size() - 1; i >= 0; i--)
		{
			Relation r = this.tabRelation.get(i);

			if ("heritage".equals(r.getTypeRel()) && r.getClasseFille() == fille)
				this.tabRelation.remove(i);
		}

		this.tabRelation.add(new Relation(mere, fille, "heritage"));
		this.modifie();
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

		/* compartiment masqué : aucune ligne */
		if (!this.tabClasse.get(numClasse).getAfficheAttributs()) return lst;

		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			if (a.getEstVisible())
				lst.add(a.toString());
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
			return "Le nom doit contenir uniquement des lettres et des chiffres, sans espaces ni caractères spéciaux.";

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
			case "int", "long", "short", "byte" -> ok = v.matches("-?\\d+");
			case "float", "double"             -> ok = v.matches("-?\\d+(\\.\\d+)?");
			case "boolean"                     -> ok = v.equals("true") || v.equals("false");
			case "char"                        -> ok = v.matches("'.'");
			default                            -> ok = true;
		}

		return ok ? null : "La valeur " + v + " ne correspond pas au type " + type + ".";
	}

	public String getVisibiliteAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getVisibilite();
	}

	public String getValeurInitAttributClasse(int numClasse, int numAttribut)
	{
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
		this.modifie();
	}

	public String getPorteeAttributClasse(int numClasse, int numAttribut)
	{
		return this.getAttribut(numClasse, numAttribut).getPortee();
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
		this.modifie();
	}
	
	public void setNomAttributClasse         (int numClasse, int numAttribut, String nom)          { this.getAttribut(numClasse, numAttribut).setNom(nom);                   this.modifie(); }
	public void setTypeAttributClasse        (int numClasse, int numAttribut, String type)         { this.getAttribut(numClasse, numAttribut).setType(type);                 this.modifie(); }
	public void setVisibiliteAttributClasse  (int numClasse, int numAttribut, String visibilite)   { this.getAttribut(numClasse, numAttribut).setVisibilite(visibilite);     this.modifie(); }
	public void setValeurInitAttributClasse  (int numClasse, int numAttribut, String valeurInit)   { this.getAttribut(numClasse, numAttribut).setValeurInit(this.videEnNull(valeurInit));     this.modifie(); }
	public void setMultipliciteAttributClasse(int numClasse, int numAttribut, String multiplicite) { this.getAttribut(numClasse, numAttribut).setMultiplicite(this.videEnNull(multiplicite)); this.modifie(); }
	public void ajouterPredefiniAttributClasse  (int numClasse, int numAttribut, String predefini)  { this.getAttribut(numClasse, numAttribut).ajouterPredefini(predefini);      this.modifie(); }
	public void supprimerPredefiniAttributClasse(int numClasse, int numAttribut, int numPredefini)  { this.getAttribut(numClasse, numAttribut).supprimerPredefini(numPredefini); this.modifie(); }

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

		/* compartiment masqué : aucune ligne */
		if (!this.tabClasse.get(numClasse).getAfficheMethodes()) return lst;

		for (Methode m : this.tabClasse.get(numClasse).getMethodes())
			if (m.getEstVisible())
				lst.add(m.toString());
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
			lst.add(m.getNom());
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
			return "Le nom doit contenir uniquement des lettres et des chiffres, sans espaces ni caractères spéciaux.";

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
			return "Le nom doit contenir uniquement des lettres et des chiffres, sans espaces ni caractères spéciaux.";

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

	public String getPorteeMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getPortee();
	}

	public void setPorteeMethode(int numClasse, int numMethode, String portee)
	{
		if (!"instance".equals(portee) && !"classe".equals(portee)) return;
		this.getMethode(numClasse, numMethode).setPortee(portee);
		this.modifie();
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

	public boolean getEstAbstraiteMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getEstAbstraite();
	}

	public boolean getEstConstructeurMethode(int numClasse, int numMethode)
	{
		return this.getMethode(numClasse, numMethode).getEstConstructeur();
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
		this.modifie();
	}
	
	public void setNomMethode            (int numClasse, int numMethode, String nom)           { this.getMethode(numClasse, numMethode).setNom(nom);                         this.modifie(); }
	public void setVisibiliteMethode     (int numClasse, int numMethode, String visibilite)    { this.getMethode(numClasse, numMethode).setVisibilite(visibilite);           this.modifie(); }
	public void setTypeRenvoiMethode     (int numClasse, int numMethode, String typeRenvoi)    { this.getMethode(numClasse, numMethode).setTypeRenvoi(typeRenvoi);           this.modifie(); }
	public void ajouterPredefiniMethode  (int numClasse, int numMethode, String predefini)  { this.getMethode(numClasse, numMethode).ajouterPredefini(predefini);      this.modifie(); }
	public void supprimerPredefiniMethode(int numClasse, int numMethode, int numPredefini)  { this.getMethode(numClasse, numMethode).supprimerPredefini(numPredefini); this.modifie(); }
	
	public void supprimerAttributClasse(int numClasse, int numAttribut)
	{
		this.tabClasse.get(numClasse).supprimerAttribut(numAttribut);
		this.modifie();
	}
	
	public void ajouterAttributClasse(int numClasse, String nomAttribut)
	{
		this.tabClasse.get(numClasse).ajouterAttribut(nomAttribut);
		this.modifie();
	}
	
	public void supprimerAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		this.getMethode(numClasse, numMethode).supprimerAttribut(numAttribut);
		this.modifie();
	}
	
	public void ajouterAttributMethode(int numClasse, int numMethode, String nomAttribut)
	{
		this.getMethode(numClasse, numMethode).ajouterAttribut(nomAttribut);
		this.modifie();
	}
	
	public void ajouterMethode(int numClasse, String nomMethode)
	{
		this.tabClasse.get(numClasse).ajouterMethode(nomMethode);
		this.modifie();
	}
	
	public void supprimerMethode(int numClasse, int numMethode)
	{
		this.tabClasse.get(numClasse).supprimerMethode(numMethode);
		this.modifie();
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
		this.modifie();
	}
	
	public void setNomAttributMethode(int numClasse, int numMethode, int numAttribut, String nom)
	{
		this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).setNom(nom);
		this.modifie();
	}

	public void setTypeAttributMethode(int numClasse, int numMethode, int numAttribut, String type)
	{
		this.getMethode(numClasse, numMethode).getArguments().get(numAttribut).setType(type);
		this.modifie();
	}

	/* ============================================== */
	/*Méthodes pour récupérer les infos de Relation : */
	/* ============================================== */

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

	public void setMultipliciteMereRelation (int numRel, String multiplicite) { this.tabRelation.get(numRel).setMultipliciteClMere (this.videEnNull(multiplicite)); this.modifie(); }
	public void setMultipliciteFilleRelation(int numRel, String multiplicite) { this.tabRelation.get(numRel).setMultipliciteClFille(this.videEnNull(multiplicite)); this.modifie(); }
	public void setRoleMereRelation         (int numRel, String role)         { this.tabRelation.get(numRel).setRoleClMere         (this.videEnNull(role));         this.modifie(); }
	public void setRoleFilleRelation        (int numRel, String role)         { this.tabRelation.get(numRel).setRoleClFille        (this.videEnNull(role));         this.modifie(); }

	public void setTypeRel(int numRel, String typeRel)
	{
		if (!"association".equals(typeRel) && !"implementation".equals(typeRel) && !"heritage".equals(typeRel)) return;
		this.tabRelation.get(numRel).setTypeRel(typeRel);
		this.modifie();
	}

	public void setSensRelation(int numRel, String sens)
	{
		if (!"bidirectionnel".equals(sens) && !"versMere".equals(sens) && !"versFille".equals(sens)) return;
		this.tabRelation.get(numRel).setSens(sens);
		this.modifie();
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
			this.modifie();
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
		this.modifie();
		return null;
	}

	private String videEnNull(String valeur)
	{
		return (valeur == null || valeur.trim().isEmpty()) ? null : valeur.trim();
	}
	
	public boolean multipliciteValide(String mult)
	{
		return mult == null || mult.trim().isEmpty() || mult.trim().matches("\\*|\\d+|\\d+\\.\\.(\\d+|\\*)");
	}

	public int[] getPosRelation(int numRel)
	{
		Relation rel = this.tabRelation.get(numRel);

		Classe clMere  = rel.getClasseMere();
		Classe clFille = rel.getClasseFille();

		return new int[] { clMere.getPosX(), clMere.getPosY(), clFille.getPosX(), clFille.getPosY() };
	}

	public ArrayList<String> getNomMultiplicite(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		String nomClasse = this.getNomClasse(numClasse);

		for (Relation r : this.tabRelation)
		{
			if ("association".equals(r.getTypeRel()) && (r.getClasseMere().getNom().equals(nomClasse) || r.getClasseFille().getNom().equals(nomClasse)))
				lst.add(r.getClasseMere().getNom().equals(nomClasse) ? r.getClasseFille().getNom() : r.getClasseMere().getNom());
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
	
	public String ajouterRelation(int indice, String nom, String implementation)
	{
		return ajouterRelation(indice, nom, implementation, null, null);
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
			for (Relation r : this.tabRelation)
				if ("association".equals(r.getTypeRel())
				 && ((r.getClasseMere() == source && r.getClasseFille() == cible)
				  || (r.getClasseMere() == cible  && r.getClasseFille() == source)))
					return "Ces deux classes sont déjà associées.";
			
			if (!this.multipliciteValide(multMere) || !this.multipliciteValide(multFille))
				return "Multiplicité invalide (exemples : 1, 0..1, *, 1..*).";
			this.tabRelation.add(new Relation(source, cible, multMere, multFille, null, null, "association", "bidirectionnel", null));
		}

		this.modifie();
		return null;
	}
	
	public void ajouterStereotypeClasse(int indiceClasse, String stereotype)
	{
		this.tabClasse.get(indiceClasse).ajouterStereotype(stereotype);
		this.modifie();
	}
	
	public void ajouterStereotypeMethode(int indiceClasse,int numMethode, String stereotype)
	{
		this.getMethode(indiceClasse, numMethode).ajouterStereotype(stereotype);
		this.modifie();
	}
	
	public void ajouterStereotypeAttributClasse(int indiceClasse,int numAttribut, String stereotype)
	{
		this.tabClasse.get(indiceClasse).getAttribut(numAttribut).ajouterStereotype(stereotype);
		this.modifie();
	}
	
	public void supprimerStereotypeClasse(int indiceClasse, int stereotype)
	{
		this.tabClasse.get(indiceClasse).supprimerStereotype(stereotype);
		this.modifie();
	}
	
	public void supprimerStereotypeMethode(int indiceClasse,int numMethode, int stereotype)
	{
		this.getMethode(indiceClasse, numMethode).supprimerStereotype(stereotype);
		this.modifie();
	}
	
	public void supprimerStereotypeAttributClasse(int indiceClasse,int numAttribut, int stereotype)
	{
		this.tabClasse.get(indiceClasse).getAttribut(numAttribut).supprimerStereotype(stereotype);
		this.modifie();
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

		this.modifie();
	}
	
	
	public void supprimerRelation(int numClasse, String nomAutreClasse)
	{
		Classe classe = this.tabClasse.get(numClasse);
		
		
		for (int i = this.tabRelation.size() - 1; i >= 0; i--)
		{
			Relation r = this.tabRelation.get(i);

			if (!"heritage".equals(r.getTypeRel()) && ((r.getClasseMere() == classe && r.getClasseFille().getNom().equals(nomAutreClasse))
			     || (r.getClasseFille() == classe && r.getClasseMere().getNom().equals(nomAutreClasse))))
				this.tabRelation.remove(i);
		}

		this.modifie();
	}
	

	/* ============================================== */
	/*Fichier                                         */
	/* ============================================== */

	public boolean ouvrirFichier(String nomFichier)
	{
		ArrayList<Classe> nouvellesClasses;
		ArrayList<Relation> nouvellesRelations;

		try
		{
			/* l'affichage des membres et des compartiments vient du fichier (affiche, afficheAttributs, afficheMethodes) */
			nouvellesClasses   = Lecture.lireXML(nomFichier);
			nouvellesRelations = Lecture.lireXMLRelation(nomFichier, nouvellesClasses);
		}
		catch (JDOMException | IOException | RuntimeException e)
		{
			return false;
		}

		this.tabClasse = nouvellesClasses;
		this.tabRelation = nouvellesRelations;
		
		this.nomFichier = nomFichier;
		
		this.tabHistorique.clear();
		this.cptHistorique = -1;
		
		this.modifie();
		return true;
	}

	public void deplacerClasse(int i, int x, int y)
	{
		this.tabClasse.get(i).setPosX(Math.max(0, x));
		this.tabClasse.get(i).setPosY(Math.max(0, y));
	}

	public void Enregistrer(String nomFichier)
	{
		Ecriture.ecrireXML(nomFichier, this.tabClasse, this.tabRelation, true);
	}

	public String getXmlEdition()
	{
		if (this.nomFichier == null) return null;
	
		return Ecriture.ecrireXML(this.nomFichier, this.tabClasse, this.tabRelation, false);
	}
	
	public String appliquerXml(String xml)
	{
		if (this.nomFichier == null) return "Ouvre d’abord un fichier XML.";
	
		ArrayList<Classe> classes = new ArrayList<>();
		ArrayList<Relation> relations = new ArrayList<>();
	
		try
		{
			Lecture.lireEdition(xml, this.nomFichier, classes, relations);
		}
		catch (JDOMException | IOException | RuntimeException e)
		{
			return "Impossible d’appliquer le XML : " + e.getMessage();
		}
	
		this.tabClasse = classes;
		this.tabRelation = relations;
		this.modifie();
		this.frm.deselectionnerClasse();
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

		int     meilleur     = this.compterCroisements(place, nbColonnes);
		boolean amelioration = true;

		while (amelioration && meilleur > 0)
		{
			amelioration = false;

			for (int a = 0; a < nbClasses; a++)
				for (int b = a + 1; b < nbClasses; b++)
				{
					int tmp = place[a]; place[a] = place[b]; place[b] = tmp;      // on essaie d'échanger

					int nb = this.compterCroisements(place, nbColonnes);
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

		this.modifie();
	}

	private int compterCroisements(int[] place, int nbColonnes)
	{
		int nb = 0;

		for (int r1 = 0; r1 < this.tabRelation.size(); r1++)
			for (int r2 = r1 + 1; r2 < this.tabRelation.size(); r2++)
			{
				int a = this.tabClasse.indexOf(this.tabRelation.get(r1).getClasseMere());
				int b = this.tabClasse.indexOf(this.tabRelation.get(r1).getClasseFille());
				int c = this.tabClasse.indexOf(this.tabRelation.get(r2).getClasseMere());
				int d = this.tabClasse.indexOf(this.tabRelation.get(r2).getClasseFille());

				if (a < 0 || b < 0 || c < 0 || d < 0) continue;

				/* Deux liens qui partent de la même classe ne se "croisent" pas */
				if (a == c || a == d || b == c || b == d) continue;

				if (Line2D.linesIntersect(place[a] % nbColonnes, place[a] / nbColonnes,
				                          place[b] % nbColonnes, place[b] / nbColonnes,
				                          place[c] % nbColonnes, place[c] / nbColonnes,
				                          place[d] % nbColonnes, place[d] / nbColonnes))
					nb++;
			}

		return nb;
	}
	
	public void masquerToutClasse(int numClasse)
	{
		for (Attribut a : this.tabClasse.get(numClasse).getAttributs()) a.setEstVisible(false);
		for (Methode  m : this.tabClasse.get(numClasse).getMethodes())  m.setEstVisible(false);
		this.modifie();
	}

	public void afficherToutClasse(int numClasse)
	{
		for (Attribut a : this.tabClasse.get(numClasse).getAttributs()) a.setEstVisible(true);
		for (Methode  m : this.tabClasse.get(numClasse).getMethodes())  m.setEstVisible(true);
		this.modifie();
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

			sRep += decalage + "Methodes\n";
			for (int k = 0; k < c.getMethodes().size(); k++)
			{
				boolean derniereMethode = (k == c.getMethodes().size()-1);
				sRep += decalage + (derniereMethode ? "└── " : "├── ") + c.getMethodes().get(k).getNom() + "\n";
			}
		}

		return sRep;
	}
	
	public void sauvegarde()
	{
		if (this.nomFichier == null) return;
		
		while (this.tabHistorique.size() > this.cptHistorique + 1)
			this.tabHistorique.remove(this.tabHistorique.size() - 1);

		this.tabHistorique.add(Ecriture.ecrireXML(this.nomFichier, this.tabClasse, this.tabRelation, false));
		this.cptHistorique = this.tabHistorique.size() - 1;
	}

	public void retour()
	{
		if (this.cptHistorique > 0)
		{
			this.cptHistorique--;
			this.chargerFichier();
		}
	}

	public void avance()
	{
		if (this.cptHistorique < this.tabHistorique.size() - 1)
		{
			this.cptHistorique++;
			this.chargerFichier();
		}
	}
	
	public boolean chargerFichier()
	{
		ArrayList<Classe>   nouvellesClasses;
		ArrayList<Relation> nouvellesRelations;

		String xml = this.tabHistorique.get(this.cptHistorique);

		try
		{
			nouvellesClasses   = Lecture.lireHistoriqueClasses  (xml, this.nomFichier);
			nouvellesRelations = Lecture.lireHistoriqueRelations(xml, this.nomFichier, nouvellesClasses);
		}
		catch (JDOMException | IOException | RuntimeException e)
		{
			return false;
		}

		this.tabClasse   = nouvellesClasses;
		this.tabRelation = nouvellesRelations;

		this.frm.deselectionnerClasse();

		this.frm.majIhm();
		return true;
	}
	
	public String exporterPDF(String nomFichier, int largeurImage, int hauteurImage, int[] pixels,
	                          int largeurPage, int hauteurPage)
	{
		return EcriturePDF.ecrirePDF(nomFichier, largeurImage, hauteurImage, pixels, largeurPage, hauteurPage);
	}
	
	private void modifie()
	{
		this.sauvegarde();
		this.frm.majIhm();
	}

	public static void main(String[] args)
	{
		new Controleur();
	}
	
	public int getNumMembreAffiche(int numClasse, boolean attribut, int ligne)
	{
		Classe classe = this.tabClasse.get(numClasse);
		int    cpt    = 0;
		int    nb     = attribut ? classe.getAttributs().size() : classe.getMethodes().size();

		for (int i = 0; i < nb; i++)
		{
			boolean visible = attribut ? classe.getAttributs().get(i).getEstVisible()
			                           : classe.getMethodes ().get(i).getEstVisible();
			if (visible && cpt++ == ligne) return i;
		}
		return -1;
	}
}
