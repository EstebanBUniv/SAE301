package source;

import source.metier.classe.*;
import source.ihm.*;
import source.ihm;

public class Controleur
{
	FramePrincipale frm;
	
	public Controleur()
	{
		this.frm = new FramePrincipale();
	}
	
	public static void main(String[] args)
	{
		new Controleur();
	}
}
