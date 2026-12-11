package source.metier.lectureEcriture;

import source.metier.classe.*;

import java.io.*;
import java.util.*;

import org.jdom2.*;
import org.jdom2.input.*;
import org.jdom2.input.sax.XMLReaders;

public class Lecture
{
	// LECTURE DES CLASSES

    public static ArrayList<Classe> lireXML(String nomFichier)
        throws JDOMException, IOException
    {
        ArrayList<Classe> lstClasses = new ArrayList<Classe>();

            SAXBuilder builder = new SAXBuilder(XMLReaders.DTDVALIDATING);
            Document document = builder.build(new File(nomFichier));

			Element racine = document.getRootElement();

			// PREMIERE ETAPE : CREATION DES CLASSES

			for (Element classe : racine.getChildren("classe"))
			{
				String nomClasse = classe.getAttributeValue("nom");
				String visibiliteClasse = classe.getAttributeValue("visibilite");

				int coordX = 0;
				int coordY = 0;

				// Coordoné de la classe
				if (Integer.parseInt(classe.getAttributeValue("x")) > 0 && Integer.parseInt(classe.getAttributeValue("y")) > 0)
				{
					coordX = Integer.parseInt(classe.getAttributeValue("x"));
					coordY = Integer.parseInt(classe.getAttributeValue("y"));
				}
				else
				{
					coordX = 0;
					coordY = 0;
				}

				// ATTRIBUTS DE LA CLASSE

				ArrayList<Attribut> lstAttributsClasse = creerAttribut(classe);

				// STEREOTYPES DE LA CLASSE

				ArrayList<String> lstStereotypesClasse = lireStereotypes(classe);

				// ELEMENTS PREDEFINIS DE LA CLASSE

				ArrayList<String> lstPredefinisClasse = lirePredefinis(classe);

				// METHODES DE LA CLASSE

				ArrayList<Methode> lstMethodesClasse = new ArrayList<Methode>();

				for (Element methode : classe.getChildren("methode"))
				{
					String nomMethode        = methode.getAttributeValue("nom");
					String visibiliteMethode = methode.getAttributeValue("visibilite");
					String typeRenvoiMethode = methode.getAttributeValue("typeRenvoi");

					// ATTRIBUTS DE LA METHODE (ARGUMENTS)

					ArrayList<Attribut> lstAttributsMethode = creerAttribut(methode);

					// STEREOTYPES ET ELEMENTS PREDEFINIS DE LA METHODE

					ArrayList<String> lstStereotypesMethode = lireStereotypes(methode);
					ArrayList<String> lstPredefinisMethode  = lirePredefinis(methode);

					// CREATION DE LA METHODE

					lstMethodesClasse.add(new Methode(
						nomMethode,
						visibiliteMethode,
						typeRenvoiMethode,
						lstAttributsMethode,
						lstStereotypesMethode,
						lstPredefinisMethode
					));
				}

				// CREATION DE LA CLASSE

				Classe nouvelleClasse = new Classe(
					nomClasse,
					visibiliteClasse,
					lstAttributsClasse,
					lstMethodesClasse,
					null,
					new ArrayList<Classe>(),
					lstStereotypesClasse,
					lstPredefinisClasse,
					coordX,
					coordY
				);

				lstClasses.add(nouvelleClasse);
			}

			// DEUXIEME ETAPE :
			// HERITAGE ET IMPLEMENTATIONS

			List<Element> lstElementsClasse = racine.getChildren("classe");

			for (int i = 0; i < lstElementsClasse.size(); i++)
			{
				Element elementClasse = lstElementsClasse.get(i);
				Classe classeActuelle = lstClasses.get(i);

				// HERITAGE

				String idClasseMere = elementClasse.getAttributeValue("herite");

				if (idClasseMere != null)
				{
					for (int j = 0; j < lstElementsClasse.size(); j++)
					{
						String idClasse = lstElementsClasse.get(j).getAttributeValue("id");

						if (idClasse.equals(idClasseMere))
						{
							classeActuelle.setHeriter(lstClasses.get(j));
							break;
						}
					}
				}

				// IMPLEMENTATIONS

				for (Element implemente : elementClasse.getChildren("implemente"))
				{
					String idClasseImplemente = implemente.getAttributeValue("classe");

					for (int j = 0; j < lstElementsClasse.size(); j++)
					{
						String idClasse = lstElementsClasse.get(j).getAttributeValue("id");

						if (idClasse.equals(idClasseImplemente))
						{
							classeActuelle.ajouterImplemente(lstClasses.get(j));
							break;
						}
					}
				}
			}

		return lstClasses;
	}
	
	public static ArrayList<Classe> lireHistoriqueClasses(String fichier, String nomFichier)
		throws JDOMException, IOException
	{
		ArrayList<Classe> lstClasses = new ArrayList<Classe>();

		SAXBuilder builder  = new SAXBuilder(XMLReaders.DTDVALIDATING);
		Document   document = builder.build(new StringReader(fichier), new File(nomFichier).toURI().toString());

		Element racine = document.getRootElement();

		// PREMIERE ETAPE : CREATION DES CLASSES

			for (Element classe : racine.getChildren("classe"))
			{
				String nomClasse = classe.getAttributeValue("nom");
				String visibiliteClasse = classe.getAttributeValue("visibilite");

				int coordX = 0;
				int coordY = 0;

				// Coordoné de la classe
				if (Integer.parseInt(classe.getAttributeValue("x")) > 0 && Integer.parseInt(classe.getAttributeValue("y")) > 0)
				{
					coordX = Integer.parseInt(classe.getAttributeValue("x"));
					coordY = Integer.parseInt(classe.getAttributeValue("y"));
				}
				else
				{
					coordX = 0;
					coordY = 0;
				}

				// ATTRIBUTS DE LA CLASSE

				ArrayList<Attribut> lstAttributsClasse = creerAttribut(classe);

				// STEREOTYPES DE LA CLASSE

				ArrayList<String> lstStereotypesClasse = lireStereotypes(classe);

				// ELEMENTS PREDEFINIS DE LA CLASSE

				ArrayList<String> lstPredefinisClasse = lirePredefinis(classe);

				// METHODES DE LA CLASSE

				ArrayList<Methode> lstMethodesClasse = new ArrayList<Methode>();

				for (Element methode : classe.getChildren("methode"))
				{
					String nomMethode        = methode.getAttributeValue("nom");
					String visibiliteMethode = methode.getAttributeValue("visibilite");
					String typeRenvoiMethode = methode.getAttributeValue("typeRenvoi");

					// ATTRIBUTS DE LA METHODE (ARGUMENTS)

					ArrayList<Attribut> lstAttributsMethode = creerAttribut(methode);

					// STEREOTYPES ET ELEMENTS PREDEFINIS DE LA METHODE

					ArrayList<String> lstStereotypesMethode = lireStereotypes(methode);
					ArrayList<String> lstPredefinisMethode  = lirePredefinis(methode);

					// CREATION DE LA METHODE

					lstMethodesClasse.add(new Methode(
						nomMethode,
						visibiliteMethode,
						typeRenvoiMethode,
						lstAttributsMethode,
						lstStereotypesMethode,
						lstPredefinisMethode
					));
				}

				// CREATION DE LA CLASSE

				Classe nouvelleClasse = new Classe(
					nomClasse,
					visibiliteClasse,
					lstAttributsClasse,
					lstMethodesClasse,
					null,
					new ArrayList<Classe>(),
					lstStereotypesClasse,
					lstPredefinisClasse,
					coordX,
					coordY
				);

				lstClasses.add(nouvelleClasse);
			}

			// DEUXIEME ETAPE :
			// HERITAGE ET IMPLEMENTATIONS

			List<Element> lstElementsClasse = racine.getChildren("classe");

			for (int i = 0; i < lstElementsClasse.size(); i++)
			{
				Element elementClasse = lstElementsClasse.get(i);
				Classe classeActuelle = lstClasses.get(i);

				// HERITAGE

				String idClasseMere = elementClasse.getAttributeValue("herite");

				if (idClasseMere != null)
				{
					for (int j = 0; j < lstElementsClasse.size(); j++)
					{
						String idClasse = lstElementsClasse.get(j).getAttributeValue("id");

						if (idClasse.equals(idClasseMere))
						{
							classeActuelle.setHeriter(lstClasses.get(j));
							break;
						}
					}
				}

				// IMPLEMENTATIONS

				for (Element implemente : elementClasse.getChildren("implemente"))
				{
					String idClasseImplemente = implemente.getAttributeValue("classe");

					for (int j = 0; j < lstElementsClasse.size(); j++)
					{
						String idClasse = lstElementsClasse.get(j).getAttributeValue("id");

						if (idClasse.equals(idClasseImplemente))
						{
							classeActuelle.ajouterImplemente(lstClasses.get(j));
							break;
						}
					}
				}
			}

		return lstClasses;
	}


	// LECTURE DES RELATIONS

	public static ArrayList<Relation> lireXMLRelation(String nomFichier, ArrayList<Classe> lstClasses)
	{
		ArrayList<Relation> lstRelations = new ArrayList<Relation>();

		try
		{
			SAXBuilder builder = new SAXBuilder(XMLReaders.DTDVALIDATING);
			Document document = builder.build(new File(nomFichier));

			Element racine = document.getRootElement();

			List<Element> lstElementsClasse = racine.getChildren("classe");

			for (Element relation : racine.getChildren("relation"))
			{
				String idClasseMere = relation.getAttributeValue("classeMere");
				String idClasseFille = relation.getAttributeValue("classeFille");

				String multipliciteClasseMere =
					relation.getAttributeValue("multipliciteClMere");

				String multipliciteClasseFille =
					relation.getAttributeValue("multipliciteClFille");

				String typeRelation = relation.getAttributeValue("type");

				Classe classeMere = null;
				Classe classeFille = null;

				// RECHERCHE DE LA CLASSE MERE

				for (int i = 0; i < lstElementsClasse.size(); i++)
				{
					String idClasse = lstElementsClasse.get(i).getAttributeValue("id");

					if (idClasse.equals(idClasseMere))
					{
						classeMere = lstClasses.get(i);
						break;
					}
				}

				// RECHERCHE DE LA CLASSE FILLE

				for (int i = 0; i < lstElementsClasse.size(); i++)
				{
					String idClasse = lstElementsClasse.get(i).getAttributeValue("id");

					if (idClasse.equals(idClasseFille))
					{
						classeFille = lstClasses.get(i);
						break;
					}
				}

				// CREATION DE LA RELATION

				if (classeMere != null && classeFille != null)
				{
					lstRelations.add(new Relation(
						classeMere,
						classeFille,
						multipliciteClasseMere,
						multipliciteClasseFille,
						typeRelation
					));
				}
			}

		}
		catch (JDOMException e)
		{
			System.out.println("Erreur de la JDOM (XML non conforme)");
		}
		catch (IOException e)
		{
			System.out.println("Erreur sur le fichier");
		}

		return lstRelations;
	}
	
	/* Lit les relations à partir du XML complet contenu dans une chaîne (historique).   */
	/* nomFichier : fichier ouvert, sert seulement à retrouver la DTD à côté de lui.     */
	/* lstClasses : classes déjà relues depuis la même chaîne avec lireHistoriqueClasses. */
	public static ArrayList<Relation> lireHistoriqueRelations(String fichier, String nomFichier, ArrayList<Classe> lstClasses)
	{
		ArrayList<Relation> lstRelations = new ArrayList<Relation>();

		try
		{
			SAXBuilder builder  = new SAXBuilder(XMLReaders.DTDVALIDATING);
			Document   document = builder.build(new StringReader(fichier), new File(nomFichier).toURI().toString());

			Element racine = document.getRootElement();

			List<Element> lstElementsClasse = racine.getChildren("classe");

			for (Element relation : racine.getChildren("relation"))
			{
				String idClasseMere  = relation.getAttributeValue("classeMere");
				String idClasseFille = relation.getAttributeValue("classeFille");

				String multipliciteClasseMere  = relation.getAttributeValue("multipliciteClMere");
				String multipliciteClasseFille = relation.getAttributeValue("multipliciteClFille");

				String typeRelation = relation.getAttributeValue("type");

				Classe classeMere  = null;
				Classe classeFille = null;

				// RECHERCHE DE LA CLASSE MERE

				for (int i = 0; i < lstElementsClasse.size(); i++)
				{
					String idClasse = lstElementsClasse.get(i).getAttributeValue("id");

					if (idClasse.equals(idClasseMere))
					{
						classeMere = lstClasses.get(i);
						break;
					}
				}

				// RECHERCHE DE LA CLASSE FILLE

				for (int i = 0; i < lstElementsClasse.size(); i++)
				{
					String idClasse = lstElementsClasse.get(i).getAttributeValue("id");

					if (idClasse.equals(idClasseFille))
					{
						classeFille = lstClasses.get(i);
						break;
					}
				}

				// CREATION DE LA RELATION

				if (classeMere != null && classeFille != null)
				{
					lstRelations.add(new Relation(
						classeMere,
						classeFille,
						multipliciteClasseMere,
						multipliciteClasseFille,
						typeRelation
					));
				}
			}
		}
		catch (JDOMException e)
		{
			System.out.println("Erreur de la JDOM (XML non conforme)");
		}
		catch (IOException e)
		{
			System.out.println("Erreur sur le fichier");
		}

		return lstRelations;
	}


	// LECTURE DES STEREOTYPES D'UN ELEMENT

	private static ArrayList<String> lireStereotypes(Element element)
	{
		ArrayList<String> lstStereotypes = new ArrayList<String>();

		for (Element stereotype : element.getChildren("stereotype"))
			lstStereotypes.add(stereotype.getAttributeValue("nom"));

		return lstStereotypes;
	}


	// LECTURE DES ELEMENTS PREDEFINIS D'UN ELEMENT

	private static ArrayList<String> lirePredefinis(Element element)
	{
		ArrayList<String> lstPredefinis = new ArrayList<String>();

		for (Element predefini : element.getChildren("predefini"))
			lstPredefinis.add(predefini.getAttributeValue("nom"));

		return lstPredefinis;
	}


	// CREATION DES ATTRIBUTS

	private static ArrayList<Attribut> creerAttribut(Element element)
	{
		ArrayList<Attribut> lstAttributs = new ArrayList<Attribut>();

		for (Element attribut : element.getChildren("attribut"))
		{
			// STEREOTYPES ET ELEMENTS PREDEFINIS DE L'ATTRIBUT

			ArrayList<String> lstStereotypesAttribut = lireStereotypes(attribut);
			ArrayList<String> lstPredefinisAttribut  = lirePredefinis(attribut);

			// CREATION DE L'ATTRIBUT

			lstAttributs.add(new Attribut(
				attribut.getAttributeValue("nom"),
				attribut.getAttributeValue("visibilite"),
				attribut.getAttributeValue("type"),
				attribut.getAttributeValue("valeurDefaut"),
				attribut.getAttributeValue("multiplicite"),
				lstStereotypesAttribut,
				lstPredefinisAttribut
			));
		}

		return lstAttributs;
	}
}
