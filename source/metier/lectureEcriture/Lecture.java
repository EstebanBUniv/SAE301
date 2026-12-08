package source.metier.lectureEcriture;

import source.metier.classe.*;
import java.io.*;
import java.util.*;
import org.jdom2.*;
import org.jdom2.input.*;
import org.jdom2.input.sax.XMLReaders;

public class Lecture
{
	public static ArrayList<Classe> lireXML(String nomFichier)
	{
		String              nomClasse;
		String              accessibiliteClasse;
		String              typeClasse;
		Classe              heriteClasse;
		ArrayList<Classe>   implementeClasse = new ArrayList<Classe>();
		boolean             stereotype;
		int                 coordX;
		int                 coordY;
		ArrayList<Attribut> argumentsClasse = new ArrayList<Attribut>();
		
		ArrayList<Classe>   tabClasse = new ArrayList<Classe>();
		
		String              nomMethode;
		String              accessibiliteMethode;
		boolean             estConstructeurMethode;
		boolean             estStatiqueMethode;
		boolean             estAbstraiteMethode;
		String              typeRenvoiMethode;
		ArrayList<Attribut> argumentsMethode = new ArrayList<Attribut>();
		
		ArrayList<Methode>  tabMethode = new ArrayList<Methode>();
		
		try
		{
			
			SAXBuilder builder = new SAXBuilder(XMLReaders.DTDVALIDATING);
			Document   doc     = builder.build(new File("source/metier/xml/" + nomFichier));
			
			Element racine = doc.getRootElement();
			for (Element classe : racine.getChildren("classe"))
			{
				nomClasse           = classe.getAttributeValue("nom");
				accessibiliteClasse = classe.getAttributeValue("accessibilite");
				typeClasse          = classe.getAttributeValue("type");
				heriteClasse        = null;
				stereotype          = typeBool(classe.getAttributeValue("stereotype"));
				coordX              = Integer.parseInt(classe.getAttributeValue("x"));
				coordY              = Integer.parseInt(classe.getAttributeValue("y"));
				
				argumentsClasse = creerAttribut(classe);
				
				for(Element methode : classe.getChildren("methode"))
				{
					
					nomMethode              = methode.getAttributeValue("nom");
					accessibiliteMethode    = methode.getAttributeValue("accessibilite");
					estConstructeurMethode  = typeBool(methode.getAttributeValue("constructeur"));
					estStatiqueMethode      = typeBool(methode.getAttributeValue("statique"));
					estAbstraiteMethode     = typeBool(methode.getAttributeValue("abstraite"));
					typeRenvoiMethode       = methode.getAttributeValue("typeRenvoi");
					
					argumentsMethode = creerAttribut(methode);
					
					tabMethode.add(new Methode(nomMethode, accessibiliteMethode, 
					estConstructeurMethode, estStatiqueMethode,estAbstraiteMethode, typeRenvoiMethode, argumentsMethode));
				}
				
				tabClasse.add(new Classe(nomClasse, accessibiliteClasse, argumentsClasse, tabMethode, typeClasse, heriteClasse, implementeClasse, stereotype, coordX, coordY));
			}

		} catch(JDOMException e){System.out.println("erreur de la JDOM (XML non conforme)");}
		  catch(IOException   e){System.out.println("Erreur sur le fichier");}
		
		return tabClasse;
	}
	
	public static ArrayList<Relation> lireXMLRelation( String nomFichier )
	{
		ArrayList<Relation> tabRelation = new ArrayList<Relation>();
		
		try
		{	
			SAXBuilder builder = new SAXBuilder(XMLReaders.DTDVALIDATING);
			Document   doc     = builder.build(new File("source/metier/xml/" + nomFichier));
			
			String nomClasseMere;
			String nomClasseFille;
			String multiMere;
			String multiFille;
			Classe clMere = null;
			Classe clFille = null;
				
			ArrayList<Classe> tabClasse = Lecture.lireXML( nomFichier );
				
			Element racine = doc.getRootElement();
			for (Element relation : racine.getChildren("relation"))
			{
					
				nomClasseMere  = relation.getAttributeValue("classeMere");
				nomClasseFille = relation.getAttributeValue("classeFille");
				multiMere      = relation.getAttributeValue("multiplicteClMere");
				multiFille     = relation.getAttributeValue("multiplicteClFille");
					
					
				for ( Classe c : tabClasse )
				{
					
					if (c.getNom().equals( nomClasseMere ) )
					{
						clMere = c;
						System.out.println(c);
					}
					if (c.getNom().equals( nomClasseFille ) )
					{
						clFille = c;
						System.out.println(c);
					}
				}
				
				tabRelation.add(new Relation( clMere, clFille, multiMere, multiFille ) );
			}
		} catch(JDOMException e){System.out.println("erreur de la JDOM (XML non conforme)");}
		  catch(IOException   e){System.out.println("Erreur sur le fichier");}
			
		//test
		System.out.println(tabRelation.get(0));
		
		return tabRelation;
	}

	private static boolean typeBool (String type)
	{
		return (type.equals("true") ? true : false);
	}
	
	private static ArrayList<Attribut> creerAttribut(Element e)
	{
		ArrayList<Attribut> tabAtribut = new ArrayList<Attribut>();
		for(Element attribut : e.getChildren("attribut"))
				{
					tabAtribut.add(new Attribut(attribut.getAttributeValue("nom"),
					attribut.getAttributeValue("accessibilite"),
					attribut.getAttributeValue("type"),
					typeBool(attribut.getAttributeValue("statique")),
					typeBool(attribut.getAttributeValue("constante")),
					attribut.getAttributeValue("valeurDefaut"),
					attribut.getAttributeValue("multiplicite")));
				}
			return tabAtribut;
	}
}
