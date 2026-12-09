package source.metier.lectureEcriture;

import source.metier.classe.*;
import java.io.*;
import java.util.*;
import org.jdom2.*;
import org.jdom2.output.*;

public class Ecriture
{
	public static void ecrireXML(String nomFichier, ArrayList<Classe> tabClasse, ArrayList<Relation> tabRelation)
	{
		Element racine = new Element("diagramme");

		racine.setAttribute("nom", nomFichier.substring(nomFichier.lastIndexOf("/")+1, nomFichier.lastIndexOf(".")));

		for (Classe c : tabClasse)
		{
			Element classe = new Element("classe");
			classe.setAttribute("id", c.getNom());
			classe.setAttribute("nom", c.getNom());
			if(!c.getAccessibilite().equals("private"))
				classe.setAttribute("accessibilite", c.getAccessibilite());
			if(!c.getType().equals("classe"))
				classe.setAttribute("type",c.getType());
			if(c.getHerite() != null)
				classe.setAttribute("herite", c.getHerite().getNom());
			if(c.getImplemente() != null)
				for (Classe i : c.getImplemente())
					classe.setAttribute("implemente", i.getNom());
			if(c.getStereotype()!=null)
				classe.setAttribute("stereotype", c.getStereotype());
			if (c.getPosX() != 0)
				classe.setAttribute("x", String.valueOf(c.getPosX()));
			if (c.getPosY() != 0)
				classe.setAttribute("y", String.valueOf(c.getPosY()));

			if (c.getAttributs() != null)
				for (Attribut a : c.getAttributs())
					creerAttribut(a,classe);

			racine.addContent(classe);

			for(Methode m : c.getMethodes())
			{
				Element methode = new Element("methode");

				methode.setAttribute("nom", m.getNom());
				if(!m.getAccessibilite().equals("public"))
					methode.setAttribute("accessibilite", m.getAccessibilite());

				if (m.getEstConstructeur())
					methode.setAttribute("constructeur", setBool(m.getEstConstructeur()));
				if (m.getEstStatique())
					methode.setAttribute("statique", setBool(m.getEstStatique()));
				if (m.getEstAbstraite())
					methode.setAttribute("abstraite", setBool(m.getEstAbstraite()));
				if (!m.getTypeRenvoi().equals("void"))
					methode.setAttribute("typeRenvoi", m.getTypeRenvoi());

				for (Attribut a : m.getArguments())
					creerAttribut(a, methode);

				classe.addContent(methode);

			}
		}

		for(Relation r : tabRelation)
		{
			Element relation = new Element("relation");

			relation.setAttribute("classeMere", r.getClasseMere().getNom());
			relation.setAttribute("classeFille", r.getClasseFille().getNom());
			relation.setAttribute("type", r.getTypeRel());

			if (r.getMultipliciteClMere() != null)
				relation.setAttribute("multipliciteClMere", r.getMultipliciteClMere());
			if(r.getMultipliciteClFille() != null)
				relation.setAttribute("multipliciteClFille", r.getMultipliciteClFille());

			racine.addContent(relation);
		}

		Document doc = new Document(racine, new DocType("diagramme", "diagramme.dtd"));

		try (FileOutputStream fos = new FileOutputStream(nomFichier))
		{
			XMLOutputter sortie = new XMLOutputter(Format.getPrettyFormat());
			sortie.output(doc, fos);
		}
		catch(IOException e){System.out.println("Erreur sur le fichier : " + e.getMessage());}
	}

	private static void creerAttribut(Attribut a, Element e)
	{
		Element attribut = new Element("attribut");
		attribut.setAttribute("nom", a.getNom());
		if(!a.getAccessibilite().equals("private"))
			attribut.setAttribute("accessibilite", a.getAccessibilite());
		attribut.setAttribute("type", a.getType());
		if (a.getEstStatique())
			attribut.setAttribute("statique", setBool(a.getEstStatique()));
		if (a.getEstConstant())
			attribut.setAttribute("constante", setBool(a.getEstConstant()));
		if (a.getValeurInit() != null)
			attribut.setAttribute("valeurDefaut", a.getValeurInit());
		if(a.getMultiplicite() != null)
			attribut.setAttribute("multiplicite", a.getMultiplicite());

		e.addContent(attribut);
	}

	private static String setBool(boolean b)
	{
		return (b ? "true" : "false");
	}
}
