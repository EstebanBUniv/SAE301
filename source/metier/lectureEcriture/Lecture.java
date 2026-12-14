package source.metier.lectureEcriture;

import source.metier.classe.*;

import java.io.*;
import java.util.*;

import org.jdom2.*;
import org.jdom2.input.*;
import org.jdom2.input.sax.XMLReaders;

public class Lecture
{
	/* ================================================= */
	/* LECTURE DEPUIS UN FICHIER                          */
	/* ================================================= */

	public static ArrayList<Classe> lireXML(String nomFichier) throws JDOMException, IOException
	{
		return Lecture.lireClasses(Lecture.construireDocument(nomFichier));
	}

	public static ArrayList<Relation> lireXMLRelation(String nomFichier, ArrayList<Classe> lstClasses)
	{
		try
		{
			return Lecture.lireRelations(Lecture.construireDocument(nomFichier), lstClasses);
		}
		catch (JDOMException e)
		{
			System.out.println("Erreur de la JDOM (XML non conforme)");
		}
		catch (IOException e)
		{
			System.out.println("Erreur sur le fichier");
		}

		return new ArrayList<Relation>();
	}


	/* ================================================= */
	/* LECTURE DEPUIS UNE CHAINE (HISTORIQUE)            */
	/* nomFichier sert seulement à retrouver la DTD.     */
	/* ================================================= */

	public static ArrayList<Classe> lireHistoriqueClasses(String fichier, String nomFichier) throws JDOMException, IOException
	{
		return Lecture.lireClasses(Lecture.construireDocument(fichier, nomFichier));
	}

	public static ArrayList<Relation> lireHistoriqueRelations(String fichier, String nomFichier, ArrayList<Classe> lstClasses)
	{
		try
		{
			return Lecture.lireRelations(Lecture.construireDocument(fichier, nomFichier), lstClasses);
		}
		catch (JDOMException e)
		{
			System.out.println("Erreur de la JDOM (XML non conforme)");
		}
		catch (IOException e)
		{
			System.out.println("Erreur sur le fichier");
		}

		return new ArrayList<Relation>();
	}


	/* ================================================= */
	/* CONSTRUCTION DU DOCUMENT (AVEC VALIDATION DTD)    */
	/* ================================================= */

	private static Document construireDocument(String nomFichier) throws JDOMException, IOException
	{
		SAXBuilder builder = new SAXBuilder(XMLReaders.DTDVALIDATING);
		return builder.build(new File(nomFichier));
	}

	private static Document construireDocument(String fichier, String nomFichier) throws JDOMException, IOException
	{
		SAXBuilder builder = new SAXBuilder(XMLReaders.DTDVALIDATING);
		return builder.build(new StringReader(fichier), new File(nomFichier).toURI().toString());
	}


	/* ================================================= */
	/* LECTURE DES CLASSES                               */
	/* ================================================= */

	private static ArrayList<Classe> lireClasses(Document document)
	{
		ArrayList<Classe> lstClasses = new ArrayList<Classe>();

		Element racine = document.getRootElement();

		for (Element classe : racine.getChildren("classe"))
		{
			// COORDONNEES DE LA CLASSE (valeur par défaut "0" dans la DTD, jamais négatives)

			int coordX = Math.max(0, Integer.parseInt(classe.getAttributeValue("x").trim()));
			int coordY = Math.max(0, Integer.parseInt(classe.getAttributeValue("y").trim()));

			// METHODES DE LA CLASSE

			ArrayList<Methode> lstMethodes = new ArrayList<Methode>();

			for (Element methode : classe.getChildren("methode"))
				lstMethodes.add(Lecture.creerMethode(methode));

			// CREATION DE LA CLASSE

			Classe nouvelleClasse = new Classe(
				classe.getAttributeValue("nom"),
				classe.getAttributeValue("visibilite"),
				Lecture.creerAttribut(classe),
				lstMethodes,
				Lecture.lireStereotypes(classe),
				Lecture.lirePredefinis(classe),
				coordX,
				coordY
			);

			nouvelleClasse.setAfficheAttributs("true".equals(classe.getAttributeValue("afficheAttributs")));
			nouvelleClasse.setAfficheMethodes ("true".equals(classe.getAttributeValue("afficheMethodes" )));

			lstClasses.add(nouvelleClasse);
		}

		return lstClasses;
	}


	/* ================================================= */
	/* LECTURE DES RELATIONS                             */
	/* ================================================= */

	private static ArrayList<Relation> lireRelations(Document document, ArrayList<Classe> lstClasses)
	{
		ArrayList<Relation> lstRelations = new ArrayList<Relation>();

		Element       racine            = document.getRootElement();
		List<Element> lstElementsClasse = racine.getChildren("classe");

		for (Element relation : racine.getChildren("relation"))
		{
			Classe classeMere  = Lecture.trouverClasse(relation.getAttributeValue("classeMere"),        lstElementsClasse, lstClasses);
			Classe classeFille = Lecture.trouverClasse(relation.getAttributeValue("classeFille"),       lstElementsClasse, lstClasses);
			Classe classeAsso  = Lecture.trouverClasse(relation.getAttributeValue("classeAssociation"), lstElementsClasse, lstClasses);

			if (classeMere == null || classeFille == null) continue;

			// CREATION DE LA RELATION

			Relation nouvelleRelation = new Relation(
				classeMere,
				classeFille,
				relation.getAttributeValue("multipliciteClMere"),
				relation.getAttributeValue("multipliciteClFille"),
				relation.getAttributeValue("type")
			);

			nouvelleRelation.setRoleClMere       (relation.getAttributeValue("roleClMere"));
			nouvelleRelation.setRoleClFille      (relation.getAttributeValue("roleClFille"));
			nouvelleRelation.setSens             (relation.getAttributeValue("sens"));
			nouvelleRelation.setClasseAssociation(classeAsso);

			lstRelations.add(nouvelleRelation);
		}

		return lstRelations;
	}

	// Retourne la classe dont l'id XML est idClasse, ou null.
	// lstClasses est dans le même ordre que lstElementsClasse.
	private static Classe trouverClasse(String idClasse, List<Element> lstElementsClasse, ArrayList<Classe> lstClasses)
	{
		if (idClasse == null) return null;

		for (int i = 0; i < lstElementsClasse.size(); i++)
			if (idClasse.equals(lstElementsClasse.get(i).getAttributeValue("id")))
				return lstClasses.get(i);

		return null;
	}


	/* ================================================= */
	/* LECTURE DES METHODES                              */
	/* ================================================= */

	private static Methode creerMethode(Element methode)
	{
		Methode nouvelleMethode = new Methode(
			methode.getAttributeValue("nom"),
			methode.getAttributeValue("visibilite"),
			methode.getAttributeValue("typeRenvoi"),
			Lecture.creerAttribut(methode),
			Lecture.lireStereotypes(methode),
			Lecture.lirePredefinis(methode)
		);

		nouvelleMethode.setPortee    (methode.getAttributeValue("portee"));
		nouvelleMethode.setEstVisible("true".equals(methode.getAttributeValue("affiche")));

		return nouvelleMethode;
	}


	/* ================================================= */
	/* LECTURE DES ATTRIBUTS (OU PARAMETRES)             */
	/* ================================================= */

	private static ArrayList<Attribut> creerAttribut(Element element)
	{
		ArrayList<Attribut> lstAttributs = new ArrayList<Attribut>();

		for (Element attribut : element.getChildren("attribut"))
		{
			Attribut nouvelAttribut = new Attribut(
				attribut.getAttributeValue("nom"),
				attribut.getAttributeValue("visibilite"),
				attribut.getAttributeValue("type"),
				attribut.getAttributeValue("valeurDefaut"),
				attribut.getAttributeValue("multiplicite"),
				Lecture.lireStereotypes(attribut),
				Lecture.lirePredefinis(attribut)
			);

			nouvelAttribut.setPortee    (attribut.getAttributeValue("portee"));
			nouvelAttribut.setEstVisible("true".equals(attribut.getAttributeValue("affiche")));

			lstAttributs.add(nouvelAttribut);
		}

		return lstAttributs;
	}


	/* ================================================= */
	/* LECTURE DES STEREOTYPES ET PROPRIETES PREDEFINIES */
	/* ================================================= */

	private static ArrayList<String> lireStereotypes(Element element)
	{
		ArrayList<String> lstStereotypes = new ArrayList<String>();

		for (Element stereotype : element.getChildren("stereotype"))
			lstStereotypes.add(stereotype.getAttributeValue("nom"));

		return lstStereotypes;
	}

	private static ArrayList<String> lirePredefinis(Element element)
	{
		ArrayList<String> lstPredefinis = new ArrayList<String>();

		for (Element predefini : element.getChildren("predefini"))
			lstPredefinis.add(predefini.getAttributeValue("nom"));

		return lstPredefinis;
	}
}
