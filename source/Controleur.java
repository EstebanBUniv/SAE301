package source;

import source.metier.classe.*;
import source.ihm.*;
import source.ihm.FramePrincipale;
import source.metier.lectureEcriture.Lecture;
import java.util.*;

public class Controleur
{
	FramePrincipale frm;
	
	public Controleur()
	{
		this.frm = new FramePrincipale(this);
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
