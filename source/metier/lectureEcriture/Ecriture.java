package source.metier.lectureEcriture;

import source.metier.classe.*;
import java.io.*;
import java.util.*;
import org.jdom2.*;
import org.jdom2.output.*;

public class Ecriture
{
	/* nom null : le diagramme prend le nom du fichier */
	public static String ecrireXML(String nomFichier, String nom, ArrayList<Classe> tabClasse, ArrayList<Relation> tabRelation, boolean sauvegarde)
	{
		Element racine = new Element("diagramme");

		racine.setAttribute("nom", nom != null ? nom : nomDiagramme(nomFichier));

		// CLASSES

		for (Classe c : tabClasse)
		{
			Element classe = new Element("classe");
			classe.setAttribute("id", Ecriture.idClasse(c, tabClasse));
			classe.setAttribute("nom", c.getNom());
			if (c.getVisibilite() != null && !c.getVisibilite().equals("public"))
				classe.setAttribute("visibilite", c.getVisibilite());
			if (c.getPosX() != 0)
				classe.setAttribute("x", String.valueOf(c.getPosX()));
			if (c.getPosY() != 0)
				classe.setAttribute("y", String.valueOf(c.getPosY()));
			if (!c.getAfficheAttributs())
				classe.setAttribute("afficheAttributs", "false");
			if (!c.getAfficheMethodes())
				classe.setAttribute("afficheMethodes", "false");

			// ordre imposé par la DTD : attribut*, stereotype*, predefini*, methode*

			if (c.getAttributs() != null)
				for (Attribut a : c.getAttributs())
					creerAttribut(a, classe);

			ecrireStereotypes(c.getStereotype(), classe);
			ecrirePredefinis (c.getPredefini(),  classe);

			if (c.getMethodes() != null)
				for (Methode m : c.getMethodes())
					creerMethode(m, classe);

			racine.addContent(classe);
		}

		// RELATIONS

		for (Relation r : tabRelation)
		{
			Element relation = new Element("relation");

			relation.setAttribute("classeMere",  Ecriture.idClasse(r.getClasseMere (), tabClasse));
			relation.setAttribute("classeFille", Ecriture.idClasse(r.getClasseFille(), tabClasse));
			if (r.getMultipliciteClMere() != null)
				relation.setAttribute("multipliciteClMere", r.getMultipliciteClMere());
			if (r.getMultipliciteClFille() != null)
				relation.setAttribute("multipliciteClFille", r.getMultipliciteClFille());
			if (r.getRoleClMere() != null)
				relation.setAttribute("roleClMere", r.getRoleClMere());
			if (r.getRoleClFille() != null)
				relation.setAttribute("roleClFille", r.getRoleClFille());
			if (r.getTypeRel() != null)
				relation.setAttribute("type", r.getTypeRel());
			if (r.getSens() != null && !r.getSens().equals("bidirectionnel"))
				relation.setAttribute("sens", r.getSens());
			if (r.getClasseAssociation() != null)
				relation.setAttribute("classeAssociation", idClasse(r.getClasseAssociation(), tabClasse));

			racine.addContent(relation);
		}

		Document doc = new Document(racine, new DocType("diagramme", "diagramme.dtd"));

		if (sauvegarde)
		{
			try (FileOutputStream fos = new FileOutputStream(nomFichier))
			{
				XMLOutputter sortie = new XMLOutputter(Format.getPrettyFormat());
				sortie.output(doc, fos);
				return null;
			}
			catch (IOException e) { System.out.println("Erreur sur le fichier : " + e.getMessage()); }
		}
		else
		{
			return new XMLOutputter(Format.getPrettyFormat()).outputString(doc);
		}
		return null;
	}

	// Nom du fichier sans dossier ni extension (fonctionne avec / et \ donc Linux et Windows)
	public static String nomDiagramme(String nomFichier)
	{
		String nom = new File(nomFichier).getName();

		if (nom.lastIndexOf(".") > 0)
			nom = nom.substring(0, nom.lastIndexOf("."));

		return nom;
	}

	private static void creerMethode(Methode m, Element e)
	{
		Element methode = new Element("methode");

		methode.setAttribute("nom", m.getNom());
		if (m.getVisibilite() != null && !m.getVisibilite().equals("public"))
			methode.setAttribute("visibilite", m.getVisibilite());
		if (m.getPortee() != null && !m.getPortee().equals("instance"))
			methode.setAttribute("portee", m.getPortee());
		if (!m.getEstVisible())
			methode.setAttribute("affiche", "false");
		if (m.getTypeRenvoi() != null && !m.getTypeRenvoi().equals("void"))
			methode.setAttribute("typeRenvoi", m.getTypeRenvoi());

		// ordre imposé par la DTD : attribut*, stereotype*, predefini*

		if (m.getArguments() != null)
			for (Attribut a : m.getArguments())
				creerAttribut(a, methode);

		ecrireStereotypes(m.getStereotype(), methode);
		ecrirePredefinis (m.getPredefini(),  methode);

		e.addContent(methode);
	}

	private static void creerAttribut(Attribut a, Element e)
	{
		Element attribut = new Element("attribut");

		attribut.setAttribute("nom", a.getNom());
		if (a.getVisibilite() != null && !a.getVisibilite().equals("private"))
			attribut.setAttribute("visibilite", a.getVisibilite());
		attribut.setAttribute("type", a.getType());
		if (a.getPortee() != null && !a.getPortee().equals("instance"))
			attribut.setAttribute("portee", a.getPortee());
		if (!a.getEstVisible())
			attribut.setAttribute("affiche", "false");
		if (a.getValeurInit() != null)
			attribut.setAttribute("valeurDefaut", a.getValeurInit());
		if (a.getMultiplicite() != null)
			attribut.setAttribute("multiplicite", a.getMultiplicite());

		// ordre imposé par la DTD : stereotype*, predefini*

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

	private static String idClasse(Classe c, ArrayList<Classe> tabClasse)
	{
		int nb = 0;
		for (Classe autre : tabClasse)
			if (autre.getNom().equals(c.getNom())) nb++;

		return (nb == 1 && c.getNom().matches("\\p{L}[\\p{L}\\p{N}_]*")) ? c.getNom() : "_" + (tabClasse.indexOf(c) + 1);
	}
}
