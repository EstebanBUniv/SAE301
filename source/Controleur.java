package source;

import source.metier.classe.*;
import source.ihm.*;
import source.ihm.FramePrincipale;
import source.metier.lectureEcriture.Lecture;
import java.util.*;

public class Controleur
{
	private FramePrincipale frm;
	private ArrayList<Classe> tabClasse;
	private ArrayList<Relation> tabRelation;

	public Controleur()
	{
		this.frm = new FramePrincipale(this);
		this.tabClasse = new ArrayList<Classe>();
		this.tabRelation = new ArrayList<Relation>();
	}

	// Méthodes pour récupérer les infos de Classe :

	public int    getNbClasses ()               { return this.tabClasse.size();                    }
	public int    getPosXClasse(int numClasse)  { return this.tabClasse.get(numClasse).getPosX();  }
	public int    getPosYClasse(int numClasse)  { return this.tabClasse.get(numClasse).getPosY();  }

	public String getNomClasse    (int numClasse)  { return this.tabClasse.get(numClasse).getNom(); }
	public Classe getClasseHerite (int numClasse)  { return this.tabClasse.get(numClasse).getHerite(); }
	public ArrayList<Classe> getInterface (int numClasse)  { return this.tabClasse.get(numClasse).getImplemente(); }
	// multiplicté
	// visibilité
	
	// LIEN RELATION
	public int getNbRelation() { return this.tabRelation.size(); }
	
	public int[] getPosRelation(int numRel)
	{
		Relation rel = this.tabRelation.get(numRel);
		
		Classe clMere = rel.getClasseMere();
		Classe clFille = rel.getClasseFille();
		
		int[] tab = new int[] { clMere.getPosX(), clMere.getPosY(),  clFille.getPosX(), clFille.getPosY() };
		
		return tab;
	}
	//

	public ArrayList<String> getAttributs(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			lst.add(a.toString());
		return lst;
	}
	
	public ArrayList<String> getNomAttributs(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Attribut a : this.tabClasse.get(numClasse).getAttributs())
			lst.add(a.getNom());
		return lst;
	}
	
	public String getTypeAttribut(int numClasse, int numAttribut)
	{
		return this.tabClasse.get(numClasse).getAttribut(numAttribut).getType();
	}

	public ArrayList<String> getMethodes(int numClasse)
	{
		ArrayList<String> lst = new ArrayList<String>();
		for (Methode m : this.tabClasse.get(numClasse).getMethodes())
			lst.add(m.toString());
		return lst;
	}

	public ArrayList<Classe> getClasse(String nomFichier)
	{
		return Lecture.lireXML(nomFichier);
	}
	
	public ArrayList<Relation> getRelation(String nomFichier)
	{	
		return Lecture.lireXMLRelation(nomFichier, this.tabClasse);
	}

	public void ouvrirFichier(String nomFichier)
	{
		this.tabClasse = Lecture.lireXML(nomFichier);
		this.tabRelation = Lecture.lireXMLRelation(nomFichier, this.tabClasse);
	}

	public void deplacerClasse(int i, int x, int y)
	{
		this.tabClasse.get(i).setPosX(Math.max(0,x));
		this.tabClasse.get(i).setPosY(Math.max(0,y));
	}

	public static void main(String[] args)
	{
		new Controleur();
	}
}
