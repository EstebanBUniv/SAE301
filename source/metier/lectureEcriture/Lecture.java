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

	/* Nom du diagramme écrit dans le fichier (lecture de secours) */
	public static String lireNom(String nomFichier) throws JDOMException, IOException
	{
		return Lecture.construireDocument(nomFichier).getRootElement().getAttributeValue("nom");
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
		Document   doc     = builder.build(new File(nomFichier));

		if (!"diagramme".equals(doc.getRootElement().getName()))
			throw new JDOMException("ce fichier n'est pas un diagramme de classes.");

		return doc;
	}


	private static Document construireDocument(String fichier, String nomFichier) throws JDOMException, IOException
	{
		SAXBuilder builder = new SAXBuilder(XMLReaders.DTDVALIDATING);
		return builder.build(new StringReader(fichier), new File(nomFichier).toURI().toString());
	}

	/* Remplit classes et relations, renvoie le nom du diagramme */
	public static String lireEdition(String xml, String nomFichier, ArrayList<Classe> classes, List<Relation> relations) throws JDOMException, IOException
	{
		xml = xml.replace("'diagramme.dtd'", "\"diagramme.dtd\"");
		
		String declaration = "<!DOCTYPE diagramme SYSTEM \"diagramme.dtd\">";
		int debut = xml.indexOf("<!DOCTYPE");

		if (debut < 0 || !xml.startsWith(declaration, debut)
				|| xml.indexOf("<!DOCTYPE", debut + declaration.length()) >= 0)
		{
			throw new JDOMException("Conserve cette déclaration : " + declaration);
		}

		File dtd = new File(new File(nomFichier).getAbsoluteFile().getParentFile(), "diagramme.dtd");
		String base = "https://diagramme.invalid/";
		SAXBuilder builder = new SAXBuilder(XMLReaders.DTDVALIDATING);

		builder.setEntityResolver((publicId, systemId) ->
		{
			if (!(base + "diagramme.dtd").equals(systemId))
				throw new org.xml.sax.SAXException("Référence XML externe interdite.");

			return new org.xml.sax.InputSource(dtd.toURI().toString());
		});

		Document document = builder.build(new StringReader(xml), base);
		classes.addAll(lireClasses(document));
		relations.addAll(lireRelations(document, classes));
		return document.getRootElement().getAttributeValue("nom");
	}


	/* ================================================= */
	/* LECTURE DES CLASSES                               */
	/* ================================================= */

	private static ArrayList<Classe> lireClasses(Document document) throws JDOMException
	{
		ArrayList<Classe> lstClasses = new ArrayList<Classe>();

		Element racine = document.getRootElement();

		for (Element classe : racine.getChildren("classe"))
		{
			// COORDONNEES DE LA CLASSE (valeur par défaut "0" dans la DTD, jamais négatives)

			int coordX = Lecture.lireCoordonnee(classe, "x");
			int coordY = Lecture.lireCoordonnee(classe, "y");

			// METHODES DE LA CLASSE

			ArrayList<Methode> lstMethodes = new ArrayList<Methode>();

			for (Element methode : classe.getChildren("methode"))
				lstMethodes.add(Lecture.creerMethode(methode));

			// CREATION DE LA CLASSE

			lstClasses.add(new Classe(
				classe.getAttributeValue("nom"),
				classe.getAttributeValue("visibilite"),
				coordX,
				coordY,
				"true".equals(classe.getAttributeValue("afficheAttributs")),
				"true".equals(classe.getAttributeValue("afficheMethodes")),
				Lecture.creerAttribut(classe),
				Lecture.lireStereotypes(classe),
				Lecture.lirePredefinis(classe),
				lstMethodes
			));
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

			lstRelations.add(new Relation(
				classeMere,
				classeFille,
				relation.getAttributeValue("multipliciteClMere"),
				relation.getAttributeValue("multipliciteClFille"),
				relation.getAttributeValue("roleClMere"),
				relation.getAttributeValue("roleClFille"),
				relation.getAttributeValue("type"),
				relation.getAttributeValue("sens"),
				classeAsso
			));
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
		return new Methode(
			methode.getAttributeValue("nom"),
			methode.getAttributeValue("visibilite"),
			methode.getAttributeValue("portee"),
			"true".equals(methode.getAttributeValue("affiche")),
			methode.getAttributeValue("typeRenvoi"),
			Lecture.creerAttribut(methode),
			Lecture.lireStereotypes(methode),
			Lecture.lirePredefinis(methode)
		);
	}


	/* ================================================= */
	/* LECTURE DES ATTRIBUTS (OU PARAMETRES)             */
	/* ================================================= */

	private static ArrayList<Attribut> creerAttribut(Element element)
	{
		ArrayList<Attribut> lstAttributs = new ArrayList<Attribut>();

		for (Element attribut : element.getChildren("attribut"))
		{
			lstAttributs.add(new Attribut(
				attribut.getAttributeValue("nom"),
				attribut.getAttributeValue("visibilite"),
				attribut.getAttributeValue("type"),
				attribut.getAttributeValue("portee"),
				"true".equals(attribut.getAttributeValue("affiche")),
				attribut.getAttributeValue("valeurDefaut"),
				attribut.getAttributeValue("multiplicite"),
				Lecture.lireStereotypes(attribut),
				Lecture.lirePredefinis(attribut)
			));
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

	private static int lireCoordonnee(Element classe, String axe) throws JDOMException
	{
		String valeur = classe.getAttributeValue(axe).trim();

		try
		{
			return Math.max(0, Integer.parseInt(valeur));
		}
		catch (NumberFormatException e)
		{
			throw new JDOMException("la classe « " + classe.getAttributeValue("nom") + " » a une position " + axe
			                        + " incorrecte : « " + valeur + " » (nombre entier attendu).");
		}
	}

	/* Message en français : ceux de l'analyseur XML de Java restent en anglais */
	public static String messageErreur(Exception e)
	{
		if (e instanceof JDOMParseException)
		{
			int    ligne  = ((JDOMParseException) e).getLineNumber();
			String detail = e.getCause() != null ? "" + e.getCause().getMessage() : "";
			String texte  = "le XML est mal formé ou ne respecte pas la DTD.";

			if (detail.contains("externe interdite"))       texte = "référence XML externe interdite.";
			if (detail.contains("must be terminated by"))   texte = "une balise n'est pas fermée correctement.";
			if (detail.contains("must start and end"))      texte = "une balise n'est pas fermée avant la fin du document.";
			if (detail.contains("is required and must"))    texte = "un attribut obligatoire est absent.";
			if (detail.contains("value from the list"))     texte = "un attribut a une valeur non autorisée.";
			if (detail.contains("must be declared"))        texte = "une balise ou un attribut est inconnu.";

			return ligne > 0 ? "ligne " + ligne + ", " + texte : texte;
		}

		if (e instanceof JDOMException) return e.getMessage();
		if (e instanceof IOException)   return "le fichier est introuvable ou illisible.";

		return "le contenu du diagramme est incorrect.";
	}
}
