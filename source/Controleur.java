package source;

import source.ihm.FramePrincipale;
import source.metier.Diagramme;
import java.util.ArrayList;
import java.util.Locale;
import javax.swing.SwingUtilities;
import java.util.function.BiFunction;

/* Transmet les demandes des vues au métier, puis met les vues à jour */
public class Controleur
{
	private FramePrincipale frm;
	private Diagramme       diagramme;

	public Controleur()
	{
		this.diagramme = new Diagramme();
		this.frm       = new FramePrincipale(this);
	}

	/* ============================================== */
	/* Classes                                        */
	/* ============================================== */

	public String ajouterClasse(String nom)
	{
		String erreur = this.diagramme.ajouterClasse(nom, this.frm.getLargeurMax(), this.frm.getHauteurMax());
		if (erreur != null) return erreur;

		this.frm.majIhm();
		this.frm.selectionnerClasse(this.diagramme.getNbClasses() - 1);
		return null;
	}

	public void supprimerClasse(int indice)
	{
		if (!this.diagramme.supprimerClasse(indice)) return;

		this.frm.supprimerTaille(indice);
		this.frm.majIhm();
		this.frm.deselectionnerClasse();
	}

	/* Pas de majIhm : appelée en continu pendant le glisser, la vue se redessine seule */
	public void deplacerClasse(int numClasse, int x, int y)
	{
		this.diagramme.deplacerClasse(numClasse, x, y);
	}

	public void positionnerSansCroisement(int largeurCase, int hauteurCase)
	{
		this.diagramme.positionnerSansCroisement(largeurCase, hauteurCase);
		this.frm.majIhm();
	}

	public int               getNbClasses()                                                  { return this.diagramme.getNbClasses(); }
	public String            getNomClasse(int numClasse)                                     { return this.diagramme.getNomClasse(numClasse); }
	public String            getVisibiliteClasse(int numClasse)                              { return this.diagramme.getVisibiliteClasse(numClasse); }
	public ArrayList<String> getStereotypesClasse(int numClasse)                             { return this.diagramme.getStereotypesClasse(numClasse); }
	public ArrayList<String> getPredefinisClasse(int numClasse)                              { return this.diagramme.getPredefinisClasse(numClasse); }
	public int               getPosXClasse(int numClasse)                                    { return this.diagramme.getPosXClasse(numClasse); }
	public int               getPosYClasse(int numClasse)                                    { return this.diagramme.getPosYClasse(numClasse); }
	public boolean           getAfficheAttributsClasse(int numClasse)                        { return this.diagramme.getAfficheAttributsClasse(numClasse); }
	public boolean           getAfficheMethodesClasse(int numClasse)                         { return this.diagramme.getAfficheMethodesClasse(numClasse); }
	public String            validerNomClasse(int indice, String nom)                        { return this.diagramme.validerNomClasse(indice, nom); }
	public String            getArbo()                                                       { return this.diagramme.getArbo(); }

	public int getNumMembreAffiche(int numClasse, boolean attribut, int ligne)
	{
		return this.diagramme.getNumMembreAffiche(numClasse, attribut, ligne);
	}

	public String[]          getVisibilites()                            { return this.diagramme.getVisibilites(); }
	public String[]          getTypesRetour()                            { return this.diagramme.getTypesRetour(); }
	public int               getNbMethodes()                             { return this.diagramme.getNbMethodes(); }
	public ArrayList<String> getNomsClasses(boolean interfacesSeulement) { return this.diagramme.getNomsClasses(interfacesSeulement); }
	public int               rechercherClasse(String nom)                { return this.diagramme.rechercherClasse(nom); }
	public ArrayList<int[]>  rechercher(String texte)                    { return this.diagramme.rechercher(texte); }
	public String            getLibelleResultat(int[] resultat)          { return this.diagramme.getLibelleResultat(resultat); }

	public void setNomClasse(int numClasse, String nom)
	{
		this.diagramme.setNomClasse(numClasse, nom);
		this.frm.majIhm();
	}

	public void setVisibiliteClasse(int numClasse, String visibilite)
	{
		this.diagramme.setVisibiliteClasse(numClasse, visibilite);
		this.frm.majIhm();
	}

	public void ajouterPredefiniClasse(int numClasse, String predefini)
	{
		this.diagramme.ajouterPredefiniClasse(numClasse, predefini);
		this.frm.majIhm();
	}

	public void supprimerPredefiniClasse(int numClasse, int numPredefini)
	{
		this.diagramme.supprimerPredefiniClasse(numClasse, numPredefini);
		this.frm.majIhm();
	}

	public void setAfficheAttributsClasse(int numClasse, boolean affiche)
	{
		this.diagramme.setAfficheAttributsClasse(numClasse, affiche);
		this.frm.majIhm();
	}

	public void setAfficheMethodesClasse(int numClasse, boolean affiche)
	{
		this.diagramme.setAfficheMethodesClasse(numClasse, affiche);
		this.frm.majIhm();
	}

	public void ajouterStereotypeClasse(int indiceClasse, String stereotype)
	{
		this.diagramme.ajouterStereotypeClasse(indiceClasse, stereotype);
		this.frm.majIhm();
	}

	public void supprimerStereotypeClasse(int indiceClasse, int stereotype)
	{
		this.diagramme.supprimerStereotypeClasse(indiceClasse, stereotype);
		this.frm.majIhm();
	}

	/* ============================================== */
	/* Attributs                                      */
	/* ============================================== */

	public int                getNbAttributsClasse(int numClasse)                                  { return this.diagramme.getNbAttributsClasse(numClasse); }
	public ArrayList<String>  getAttributsClasse(int numClasse)                                    { return this.diagramme.getAttributsClasse(numClasse); }
	public ArrayList<String>  getNomAttributsClasse(int numClasse)                                 { return this.diagramme.getNomAttributsClasse(numClasse); }
	public String             validerValeurDefaut(String type, String valeur)                      { return this.diagramme.validerValeurDefaut(type, valeur); }

	public String getNomAttributClasse(int numClasse, int numAttribut)
	{
		return this.diagramme.getNomAttributClasse(numClasse, numAttribut);
	}

	public String getTypeAttributClasse(int numClasse, int numAttribut)
	{
		return this.diagramme.getTypeAttributClasse(numClasse, numAttribut);
	}

	public String validerNomAttributClasse(int numClasse, int numAttribut, String nom)
	{
		return this.diagramme.validerNomAttributClasse(numClasse, numAttribut, nom);
	}

	public String validerValeurDefaut(int numClasse, int numAttribut, String valeur)
	{
		return this.diagramme.validerValeurDefaut(numClasse, numAttribut, valeur);
	}

	public String getVisibiliteAttributClasse(int numClasse, int numAttribut)
	{
		return this.diagramme.getVisibiliteAttributClasse(numClasse, numAttribut);
	}

	public String getValeurInitAttributClasse(int numClasse, int numAttribut)
	{
		return this.diagramme.getValeurInitAttributClasse(numClasse, numAttribut);
	}

	public String getMultipliciteAttributClasse(int numClasse, int numAttribut)
	{
		return this.diagramme.getMultipliciteAttributClasse(numClasse, numAttribut);
	}

	public ArrayList<String> getStereotypesAttributClasse(int numClasse, int numAttribut)
	{
		return this.diagramme.getStereotypesAttributClasse(numClasse, numAttribut);
	}

	public ArrayList<String> getPredefinisAttributClasse(int numClasse, int numAttribut)
	{
		return this.diagramme.getPredefinisAttributClasse(numClasse, numAttribut);
	}

	public boolean getEstVisibleAttributClasse(int numClasse, int numAttribut)
	{
		return this.diagramme.getEstVisibleAttributClasse(numClasse, numAttribut);
	}

	public boolean getEstStatiqueAttributClasse(int numClasse, int numAttribut)
	{
		return this.diagramme.getEstStatiqueAttributClasse(numClasse, numAttribut);
	}

	public ArrayList<Boolean> getSoulignementAttributsClasse(int numClasse)
	{
		return this.diagramme.getSoulignementAttributsClasse(numClasse);
	}

	public void basculerAttributsClasse(int numClasse)
	{
		this.diagramme.basculerAttributsClasse(numClasse);
		this.frm.majIhm();
	}

	public void setEstVisibleAttributClasse(boolean estVisible, int numClasse, int numAttribut)
	{
		this.diagramme.setEstVisibleAttributClasse(estVisible, numClasse, numAttribut);
		this.frm.majIhm();
	}

	public void setPorteeAttributClasse(int numClasse, int numAttribut, String portee)
	{
		this.diagramme.setPorteeAttributClasse(numClasse, numAttribut, portee);
		this.frm.majIhm();
	}

	public void setNomAttributClasse(int numClasse, int numAttribut, String nom)
	{
		this.diagramme.setNomAttributClasse(numClasse, numAttribut, nom);
		this.frm.majIhm();
	}

	public void setTypeAttributClasse(int numClasse, int numAttribut, String type)
	{
		this.diagramme.setTypeAttributClasse(numClasse, numAttribut, type);
		this.frm.majIhm();
	}

	public void setVisibiliteAttributClasse(int numClasse, int numAttribut, String visibilite)
	{
		this.diagramme.setVisibiliteAttributClasse(numClasse, numAttribut, visibilite);
		this.frm.majIhm();
	}

	public void setValeurInitAttributClasse(int numClasse, int numAttribut, String valeurInit)
	{
		this.diagramme.setValeurInitAttributClasse(numClasse, numAttribut, valeurInit);
		this.frm.majIhm();
	}

	public void setMultipliciteAttributClasse(int numClasse, int numAttribut, String multiplicite)
	{
		this.diagramme.setMultipliciteAttributClasse(numClasse, numAttribut, multiplicite);
		this.frm.majIhm();
	}

	public void ajouterPredefiniAttributClasse(int numClasse, int numAttribut, String predefini)
	{
		this.diagramme.ajouterPredefiniAttributClasse(numClasse, numAttribut, predefini);
		this.frm.majIhm();
	}

	public void supprimerPredefiniAttributClasse(int numClasse, int numAttribut, int numPredefini)
	{
		this.diagramme.supprimerPredefiniAttributClasse(numClasse, numAttribut, numPredefini);
		this.frm.majIhm();
	}

	public void supprimerAttributClasse(int numClasse, int numAttribut)
	{
		this.diagramme.supprimerAttributClasse(numClasse, numAttribut);
		this.frm.majIhm();
	}

	public void ajouterAttributClasse(int numClasse, String nomAttribut)
	{
		this.diagramme.ajouterAttributClasse(numClasse, nomAttribut);
		this.frm.majIhm();
	}

	public void ajouterStereotypeAttributClasse(int indiceClasse, int numAttribut, String stereotype)
	{
		this.diagramme.ajouterStereotypeAttributClasse(indiceClasse, numAttribut, stereotype);
		this.frm.majIhm();
	}

	public void supprimerStereotypeAttributClasse(int indiceClasse, int numAttribut, int stereotype)
	{
		this.diagramme.supprimerStereotypeAttributClasse(indiceClasse, numAttribut, stereotype);
		this.frm.majIhm();
	}

	/* ============================================== */
	/* Méthodes                                       */
	/* ============================================== */

	public int                getNbMethodesClasse(int numClasse)                           { return this.diagramme.getNbMethodesClasse(numClasse); }
	public ArrayList<String>  getMethodes(int numClasse)                                   { return this.diagramme.getMethodes(numClasse); }
	public ArrayList<String>  getNomMethodes(int numClasse)                                { return this.diagramme.getNomMethodes(numClasse); }
	public String             getNomMethode(int numClasse, int numMethode)                 { return this.diagramme.getNomMethode(numClasse, numMethode); }
	public ArrayList<Boolean> getSoulignementMethodesClasse(int numClasse)                 { return this.diagramme.getSoulignementMethodesClasse(numClasse); }

	public String validerNomMethode(int numClasse, int numMethode, String nom)
	{
		return this.diagramme.validerNomMethode(numClasse, numMethode, nom);
	}

	public String getVisibiliteMethode(int numClasse, int numMethode)
	{
		return this.diagramme.getVisibiliteMethode(numClasse, numMethode);
	}

	public String getTypeRenvoiMethode(int numClasse, int numMethode)
	{
		return this.diagramme.getTypeRenvoiMethode(numClasse, numMethode);
	}

	public ArrayList<String> getStereotypesMethode(int numClasse, int numMethode)
	{
		return this.diagramme.getStereotypesMethode(numClasse, numMethode);
	}

	public boolean getEstStatiqueMethode(int numClasse, int numMethode)
	{
		return this.diagramme.getEstStatiqueMethode(numClasse, numMethode);
	}

	public ArrayList<String> getPredefinisMethode(int numClasse, int numMethode)
	{
		return this.diagramme.getPredefinisMethode(numClasse, numMethode);
	}

	public boolean getEstVisibleMethode(int numClasse, int numMethode)
	{
		return this.diagramme.getEstVisibleMethode(numClasse, numMethode);
	}

	public void basculerMethodesClasse(int numClasse)
	{
		this.diagramme.basculerMethodesClasse(numClasse);
		this.frm.majIhm();
	}

	public void setPorteeMethode(int numClasse, int numMethode, String portee)
	{
		this.diagramme.setPorteeMethode(numClasse, numMethode, portee);
		this.frm.majIhm();
	}

	public void setEstVisibleMethode(boolean estVisible, int numClasse, int numMethode)
	{
		this.diagramme.setEstVisibleMethode(estVisible, numClasse, numMethode);
		this.frm.majIhm();
	}

	public void setNomMethode(int numClasse, int numMethode, String nom)
	{
		this.diagramme.setNomMethode(numClasse, numMethode, nom);
		this.frm.majIhm();
	}

	public void setVisibiliteMethode(int numClasse, int numMethode, String visibilite)
	{
		this.diagramme.setVisibiliteMethode(numClasse, numMethode, visibilite);
		this.frm.majIhm();
	}

	public void setTypeRenvoiMethode(int numClasse, int numMethode, String typeRenvoi)
	{
		this.diagramme.setTypeRenvoiMethode(numClasse, numMethode, typeRenvoi);
		this.frm.majIhm();
	}

	public void ajouterPredefiniMethode(int numClasse, int numMethode, String predefini)
	{
		this.diagramme.ajouterPredefiniMethode(numClasse, numMethode, predefini);
		this.frm.majIhm();
	}

	public void supprimerPredefiniMethode(int numClasse, int numMethode, int numPredefini)
	{
		this.diagramme.supprimerPredefiniMethode(numClasse, numMethode, numPredefini);
		this.frm.majIhm();
	}

	public void ajouterMethode(int numClasse, String nomMethode)
	{
		this.diagramme.ajouterMethode(numClasse, nomMethode);
		this.frm.majIhm();
	}

	public void supprimerMethode(int numClasse, int numMethode)
	{
		this.diagramme.supprimerMethode(numClasse, numMethode);
		this.frm.majIhm();
	}

	public void ajouterStereotypeMethode(int indiceClasse, int numMethode, String stereotype)
	{
		this.diagramme.ajouterStereotypeMethode(indiceClasse, numMethode, stereotype);
		this.frm.majIhm();
	}

	public void supprimerStereotypeMethode(int indiceClasse, int numMethode, int stereotype)
	{
		this.diagramme.supprimerStereotypeMethode(indiceClasse, numMethode, stereotype);
		this.frm.majIhm();
	}

	/* ============================================== */
	/* Paramètres de méthode                          */
	/* ============================================== */

	public String validerNomParametreMethode(int numClasse, int numMethode, int numParametre, String nom)
	{
		return this.diagramme.validerNomParametreMethode(numClasse, numMethode, numParametre, nom);
	}

	public String validerAjoutParametreMethode(int numClasse, int numMethode)
	{
		return this.diagramme.validerAjoutParametreMethode(numClasse, numMethode);
	}

	public String validerTypeParametreMethode(int numClasse, int numMethode, int numParametre, String type)
	{
		return this.diagramme.validerTypeParametreMethode(numClasse, numMethode, numParametre, type);
	}

	public int getNbArgumentsMethode(int numClasse, int numMethode)
	{
		return this.diagramme.getNbArgumentsMethode(numClasse, numMethode);
	}

	public ArrayList<String> getNomsAttributsMethode(int numClasse, int numMethode)
	{
		return this.diagramme.getNomsAttributsMethode(numClasse, numMethode);
	}

	public String getNomAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		return this.diagramme.getNomAttributMethode(numClasse, numMethode, numAttribut);
	}

	public String getTypeAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		return this.diagramme.getTypeAttributMethode(numClasse, numMethode, numAttribut);
	}

	public boolean getEstVisibleAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		return this.diagramme.getEstVisibleAttributMethode(numClasse, numMethode, numAttribut);
	}

	public String validerSuppressionParametreMethode(int numClasse, int numMethode, int numParametre)
	{
		return this.diagramme.validerSuppressionParametreMethode(numClasse, numMethode, numParametre);
	}

	public void supprimerAttributMethode(int numClasse, int numMethode, int numAttribut)
	{
		this.diagramme.supprimerAttributMethode(numClasse, numMethode, numAttribut);
		this.frm.majIhm();
	}

	public void ajouterAttributMethode(int numClasse, int numMethode, String nomAttribut)
	{
		this.diagramme.ajouterAttributMethode(numClasse, numMethode, nomAttribut);
		this.frm.majIhm();
	}

	public void setEstVisibleAttributMethode(boolean estVisible, int numClasse, int numMethode, int numAttribut)
	{
		this.diagramme.setEstVisibleAttributMethode(estVisible, numClasse, numMethode, numAttribut);
		this.frm.majIhm();
	}

	public void setNomAttributMethode(int numClasse, int numMethode, int numAttribut, String nom)
	{
		this.diagramme.setNomAttributMethode(numClasse, numMethode, numAttribut, nom);
		this.frm.majIhm();
	}

	public void setTypeAttributMethode(int numClasse, int numMethode, int numAttribut, String type)
	{
		this.diagramme.setTypeAttributMethode(numClasse, numMethode, numAttribut, type);
		this.frm.majIhm();
	}

	/* ============================================== */
	/* Relations                                      */
	/* ============================================== */

	public String            getNomClasseHeritee(int numClasse)                      { return this.diagramme.getNomClasseHeritee(numClasse); }
	public ArrayList<String> getNomInterface(int numClasse)                          { return this.diagramme.getNomInterface(numClasse); }
	public int               getNbRelation()                                         { return this.diagramme.getNbRelation(); }
	public int               getIndiceClasseMereRelation(int numRel)                 { return this.diagramme.getIndiceClasseMereRelation(numRel); }
	public int               getIndiceClasseFilleRelation(int numRel)                { return this.diagramme.getIndiceClasseFilleRelation(numRel); }
	public String            getMultipliciteMereRelation(int numRel)                 { return this.diagramme.getMultipliciteMereRelation(numRel); }
	public String            getMultipliciteFilleRelation(int numRel)                { return this.diagramme.getMultipliciteFilleRelation(numRel); }
	public String            getTypeRel(int numRel)                                  { return this.diagramme.getTypeRel(numRel); }
	public String[]          getTypesLien(int numRel)                                { return this.diagramme.getTypesLien(numRel); }
	public String            getRoleMereRelation(int numRel)                         { return this.diagramme.getRoleMereRelation(numRel); }
	public String            getRoleFilleRelation(int numRel)                        { return this.diagramme.getRoleFilleRelation(numRel); }
	public String            getSensRelation(int numRel)                             { return this.diagramme.getSensRelation(numRel); }
	public int               getIndiceClasseAssociationRelation(int numRel)          { return this.diagramme.getIndiceClasseAssociationRelation(numRel); }
	public String            getNomClasseAssociationRelation(int numRel)             { return this.diagramme.getNomClasseAssociationRelation(numRel); }
	public boolean           multipliciteValide(String mult)                         { return this.diagramme.multipliciteValide(mult); }
	public ArrayList<String> getNomMultiplicite(int numClasse)                       { return this.diagramme.getNomMultiplicite(numClasse); }
	public int               getIndiceRelation(int numClasse, String nomAutreClasse) { return this.diagramme.getIndiceRelation(numClasse, nomAutreClasse); }

	public ArrayList<Integer> getNumRelationsClasse(int numClasse) { return this.diagramme.getNumRelationsClasse(numClasse); }
	public String             getLibelleRelation(int numRel)       { return this.diagramme.getLibelleRelation(numRel); }

	public String setClasseHeritee(int numClasse, String nomMere)
	{
		String erreur = this.diagramme.setClasseHeritee(numClasse, nomMere);
		if (erreur == null) this.frm.majIhm();
		return erreur;
	}

	public void setMultipliciteMereRelation(int numRel, String multiplicite)
	{
		this.diagramme.setMultipliciteMereRelation(numRel, multiplicite);
		this.frm.majIhm();
	}

	public void setMultipliciteFilleRelation(int numRel, String multiplicite)
	{
		this.diagramme.setMultipliciteFilleRelation(numRel, multiplicite);
		this.frm.majIhm();
	}

	public void setRoleMereRelation(int numRel, String role)
	{
		this.diagramme.setRoleMereRelation(numRel, role);
		this.frm.majIhm();
	}

	public void setRoleFilleRelation(int numRel, String role)
	{
		this.diagramme.setRoleFilleRelation(numRel, role);
		this.frm.majIhm();
	}

	public String setTypeRel(int numRel, String typeRel)
	{
		String erreur = this.diagramme.setTypeRel(numRel, typeRel);
		if (erreur == null) this.frm.majIhm();
		return erreur;
	}

	public void setSensRelation(int numRel, String sens)
	{
		this.diagramme.setSensRelation(numRel, sens);
		this.frm.majIhm();
	}

	public String setClasseAssociationRelation(int numRel, String nomClasse)
	{
		String erreur = this.diagramme.setClasseAssociationRelation(numRel, nomClasse);
		if (erreur == null) this.frm.majIhm();
		return erreur;
	}

	public String ajouterRelation(int indice, String nom, String implementation, String multMere, String multFille)
	{
		String erreur = this.diagramme.ajouterRelation(indice, nom, implementation, multMere, multFille);
		if (erreur == null) this.frm.majIhm();
		return erreur;
	}

	public void supprimerHeritage(int numClasse)
	{
		this.diagramme.supprimerHeritage(numClasse);
		this.frm.majIhm();
	}

	public void changerSensRelation(int numRel)
	{
		this.diagramme.changerSensRelation(numRel);
		this.frm.majIhm();
	}

	public void supprimerRelation(int numRel)
	{
		if (this.frm.getRelationSelectionnee() != -1)
		    this.frm.deselectionnerClasse();

		this.diagramme.supprimerRelation(numRel);
		this.frm.majIhm();
	}

	public void supprimerRelation(int numClasse, String nomAutreClasse)
	{
		this.diagramme.supprimerRelation(numClasse, nomAutreClasse);
		this.frm.majIhm();
	}

	public String ajouterRelation(int indice, String nom, String implementation)
	{
		return this.ajouterRelation(indice, nom, implementation, null, null);
	}

	/* ============================================== */
	/* Fichier et historique                          */
	/* ============================================== */

	public boolean ouvrirFichier(String nomFichier)
	{
		if (!this.diagramme.ouvrirFichier(nomFichier)) return false;

		this.frm.majIhm();
		return true;
	}

	/* Raison du dernier échec de ouvrirFichier */
	public String getErreurOuverture() { return this.diagramme.getErreurOuverture(); }

	/* Renvoie null si tout s'est bien passé, sinon le message d'erreur */
	public String enregistrer(String nomFichier)
	{
		String erreur = this.diagramme.enregistrer(nomFichier);
		if (erreur == null) this.frm.majIhm();
		return erreur;
	}

	public boolean estDtdManquante(String nomFichier) { return this.diagramme.estDtdManquante(nomFichier); }
	public String  copierDtd      (String nomFichier) { return this.diagramme.copierDtd      (nomFichier); }

	/* Ancien nom, encore appelé par ToolBar */
	public String Enregistrer(String nomFichier) { return this.enregistrer(nomFichier); }

	public boolean getEstModifie() { return this.diagramme.getEstModifie(); }
	public String  getXmlEdition() { return this.diagramme.getXmlEdition(); }

	/* Appelée à la fin d'un glisser : la vue XML doit suivre */
	public void sauvegarde()
	{
		this.diagramme.sauvegarde();
		this.frm.majIhm();
	}

	public String appliquerXml(String xml)
	{
		String erreur = this.diagramme.appliquerXml(xml);
		if (erreur != null) return erreur;

		this.frm.majIhm();
		this.frm.deselectionnerClasse();
		return null;
	}

	private String getNomSelection()
	{
		int indice = this.frm.getIndiceSelectionne();
		return indice < 0 || indice >= this.diagramme.getNbClasses() ? "" : this.diagramme.getNomClasse(indice);
	}

	/* Si une classe est apparue ou a disparu, les numéros ont changé : on retrouve la classe par son nom */
	private void majApresHistorique(int nbAvant, String nom)
	{
		int indice = this.frm.getIndiceSelectionne();
		if (nbAvant != this.diagramme.getNbClasses()) indice = this.diagramme.rechercherClasse(nom);

		if (indice >= 0 && indice < this.diagramme.getNbClasses()) this.frm.selectionnerClasse(indice);
		else                                                       this.frm.deselectionnerClasse();
	}

	public void retour()
	{
		int    nb  = this.diagramme.getNbClasses();
		String nom = this.getNomSelection();

		if (this.diagramme.retour()) this.majApresHistorique(nb, nom);
	}

	public void avance()
	{
		int    nb  = this.diagramme.getNbClasses();
		String nom = this.getNomSelection();

		if (this.diagramme.avance()) this.majApresHistorique(nb, nom);
	}

	public void montrerMembre(int type, int num) { this.frm.montrerMembre(type, num); }

	private void majApresHistorique()
	{
		int indice = this.frm.getIndiceSelectionne();

		if (indice >= 0 && indice < this.diagramme.getNbClasses()) this.frm.selectionnerClasse(indice);
		else                                                       this.frm.deselectionnerClasse();
	}

	public String exporterPDF(String nomFichier, int largeurImage, int hauteurImage,
                          int largeurPage, int hauteurPage, BiFunction<Integer, Integer, int[]> bandes)
	{
		return this.diagramme.exporterPDF(nomFichier, largeurImage, hauteurImage, largeurPage, hauteurPage, bandes);
	}

	public static void main(String[] args)
	{
		Locale.setDefault(Locale.FRANCE);
		SwingUtilities.invokeLater(() -> new Controleur());
	}
}
