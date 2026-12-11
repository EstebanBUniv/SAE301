package source.metier.lectureEcriture;

import source.metier.classe.*;
import java.io.*;
import java.util.*;
import org.jdom2.*;
import org.jdom2.output.*;

public class Ecriture
{
	public static String ecrireXML(String nomFichier, ArrayList<Classe> tabClasse, ArrayList<Relation> tabRelation, boolean sauvegarde)
	{
		Element racine = new Element("diagramme");

		racine.setAttribute("nom", nomFichier.substring(nomFichier.lastIndexOf("/")+1, nomFichier.lastIndexOf(".")));

		for (Classe c : tabClasse)
		{
			Element classe = new Element("classe");
			classe.setAttribute("id", c.getNom());
			classe.setAttribute("nom", c.getNom());
			if(!c.getVisibilite().equals("private"))
				classe.setAttribute("visibilite", c.getVisibilite());
			if(c.getHerite() != null)
				classe.setAttribute("herite", c.getHerite().getNom());
			if (c.getPosX() != 0)
				classe.setAttribute("x", String.valueOf(c.getPosX()));
			if (c.getPosY() != 0)
				classe.setAttribute("y", String.valueOf(c.getPosY()));

			if (c.getAttributs() != null)
				for (Attribut a : c.getAttributs())
					creerAttribut(a,classe);

			ecrireStereotypes(c.getStereotype(), classe);

			if(c.getImplemente() != null)
			{
				for (Classe i : c.getImplemente())
				{
					Element implemente = new Element("implemente");
					implemente.setAttribute("classe", i.getNom());
					classe.addContent(implemente);
				}
			}

			ecrirePredefinis(c.getPredefini(), classe);

			racine.addContent(classe);

			for(Methode m : c.getMethodes())
			{
				Element methode = new Element("methode");

				methode.setAttribute("nom", m.getNom());
				if(!m.getVisibilite().equals("public"))
					methode.setAttribute("visibilite", m.getVisibilite());
				if (!m.getTypeRenvoi().equals("void"))
					methode.setAttribute("typeRenvoi", m.getTypeRenvoi());

				for (Attribut a : m.getArguments())
					creerAttribut(a, methode);

				ecrireStereotypes(m.getStereotype(), methode);
				ecrirePredefinis (m.getPredefini(),  methode);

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

		if(sauvegarde)
		{
			try (FileOutputStream fos = new FileOutputStream(nomFichier))
			{
				XMLOutputter sortie = new XMLOutputter(Format.getPrettyFormat());
				sortie.output(doc, fos);
				return null;
			}
			catch(IOException e){System.out.println("Erreur sur le fichier : " + e.getMessage());}
		}
		else
		{
			return new XMLOutputter(Format.getPrettyFormat()).outputString(doc);
		}
		return null;
	}

	private static void creerAttribut(Attribut a, Element e)
	{
		Element attribut = new Element("attribut");
		attribut.setAttribute("nom", a.getNom());
		if(!a.getVisibilite().equals("private"))
			attribut.setAttribute("visibilite", a.getVisibilite());
		attribut.setAttribute("type", a.getType());
		if (a.getValeurInit() != null)
			attribut.setAttribute("valeurDefaut", a.getValeurInit());
		if(a.getMultiplicite() != null)
			attribut.setAttribute("multiplicite", a.getMultiplicite());

		ecrireStereotypes(a.getStereotype(), attribut);
		ecrirePredefinis (a.getPredefini(),  attribut);

		e.addContent(attribut);
	}

	private static void ecrireStereotypes(ArrayList<String> lstStereotypes, Element e)
	{
		if (lstStereotypes == null) return;

		for (String s : lstStereotypes)
		{
			Element stereotype = new Element("stereotype");
			stereotype.setAttribute("nom", s);
			e.addContent(stereotype);
		}
	}

	private static void ecrirePredefinis(ArrayList<String> lstPredefinis, Element e)
	{
		if (lstPredefinis == null) return;

		for (String s : lstPredefinis)
		{
			Element predefini = new Element("predefini");
			predefini.setAttribute("nom", s);
			e.addContent(predefini);
		}
	}
}
