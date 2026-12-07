package source;

import source.metier.classe.*;
import source.ihm.*;
import source.ihm.FramePrincipale;

public class Controleur
{
	FramePrincipale frm;
	
	public Controleur()
	{
		this.frm = new FramePrincipale();
	}
	
	public ArrayList<Classe> getClasse( String nomFichier )
	{
		return Lecture.lireXML(nomFichier);
	}
	
	public static void main(String[] args)
	{
		new Controleur();
	}
}
