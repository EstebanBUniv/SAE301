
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
    {
        ArrayList<Classe> lstClasses = new ArrayList<Classe>();

        try
        {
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

                ArrayList<String> lstStereotypesClasse = new ArrayList<String>();

                for (Element stereotype : classe.getChildren("stereotype"))
                {
                    lstStereotypesClasse.add(stereotype.getAttributeValue("nom"));
                }

                // ELEMENTS PREDEFINIS

                ArrayList<String> lstPredefinisClasse = new ArrayList<String>();

                for (Element predefini : classe.getChildren("predefini"))
                {
                    lstPredefinisClasse.add(predefini.getAttributeValue("nom"));
                }

                // METHODES DE LA CLASSE

                ArrayList<Methode> lstMethodesClasse = new ArrayList<Methode>();

                for (Element methode : classe.getChildren("methode"))
                {
                    String nomMethode = methode.getAttributeValue("nom");
                    String visibiliteMethode = methode.getAttributeValue("visibilite");

                    boolean estConstructeurMethode =
                        typeBool(methode.getAttributeValue("constructeur"));

                    boolean estStatiqueMethode =
                        typeBool(methode.getAttributeValue("statique"));

                    boolean estAbstraiteMethode =
                        typeBool(methode.getAttributeValue("abstraite"));

                    String typeRenvoiMethode =
                        methode.getAttributeValue("typeRenvoi");

                    // ATTRIBUTS DE LA METHODE (ARGUMENTS)

                    ArrayList<Attribut> lstAttributsMethode = creerAttribut(methode);

                    // STEREOTYPES DE LA METHODE

                    ArrayList<String> lstStereotypesMethode = new ArrayList<String>();

                    for (Element stereotype : methode.getChildren("stereotype"))
                    {
                        lstStereotypesMethode.add(stereotype.getAttributeValue("nom"));
                    }

                    // CREATION DE LA METHODE

                    lstMethodesClasse.add(new Methode(
                        nomMethode,
                        visibiliteMethode,
                        estConstructeurMethode,
                        estStatiqueMethode,
                        estAbstraiteMethode,
                        typeRenvoiMethode,
                        lstAttributsMethode,
                        lstStereotypesMethode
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
                            classeActuelle.addImplemente(lstClasses.get(j));
                            break;
                        }
                    }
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
        catch (NumberFormatException e)
        {
            System.out.println("Erreur de conversion des coordonnées");
        }

        return lstClasses;
    }


    // LECTURE DES RELATIONS

    public static ArrayList<Relation> lireXMLRelation(
        String nomFichier, ArrayList<Classe> lstClasses)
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


    // CONVERSION D'UNE CHAINE EN BOOLEAN

    private static boolean typeBool(String valeur)
    {
        return Boolean.parseBoolean(valeur);
    }


    // CREATION DES ATTRIBUTS

    private static ArrayList<Attribut> creerAttribut(Element element)
    {
        ArrayList<Attribut> lstAttributs = new ArrayList<Attribut>();

        for (Element attribut : element.getChildren("attribut"))
        {
            // STEREOTYPES DE L'ATTRIBUT

            ArrayList<String> lstStereotypesAttribut = new ArrayList<String>();

            for (Element stereotype : attribut.getChildren("stereotype"))
            {
                lstStereotypesAttribut.add(stereotype.getAttributeValue("nom"));
            }

            // CREATION DE L'ATTRIBUT

            lstAttributs.add(new Attribut(
                attribut.getAttributeValue("nom"),
                attribut.getAttributeValue("visibilite"),
                attribut.getAttributeValue("type"),
                typeBool(attribut.getAttributeValue("statique")),
                typeBool(attribut.getAttributeValue("constante")),
                attribut.getAttributeValue("valeurDefaut"),
                attribut.getAttributeValue("multiplicite"),
                lstStereotypesAttribut
            ));
        }

        return lstAttributs;
    }
}

