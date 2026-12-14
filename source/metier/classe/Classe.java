package source.metier.classe;

import java.util.*;

public class Classe
{
    /* ATTRIBUTS */

    private String id;
    private String nom;
    private String visibilite;

    private ArrayList<Attribut> attributs;
    private ArrayList<Methode> methodes;

    private ArrayList<String> stereotype;
    private ArrayList<String> predefini;

    private int coordX;
    private int coordY;

    private boolean afficheAttributs;
    private boolean afficheMethodes;


    /* CONSTRUCTEURS */

    public Classe(String id, String nom, String visibilite,
                  ArrayList<Attribut> attributs,
                  ArrayList<Methode> methodes,
                  ArrayList<String> stereotype,
                  ArrayList<String> predefini,
                  int x, int y,
                  boolean afficheAttributs,
                  boolean afficheMethodes)
    {
        this.id = id;
        this.nom = nom;
        this.visibilite = visibilite;

        this.attributs = attributs != null
            ? attributs : new ArrayList<Attribut>();

        this.methodes = methodes != null
            ? methodes : new ArrayList<Methode>();

        this.stereotype = stereotype != null
            ? stereotype : new ArrayList<String>();

        this.predefini = predefini != null
            ? predefini : new ArrayList<String>();

        this.coordX = x;
        this.coordY = y;

        this.afficheAttributs = afficheAttributs;
        this.afficheMethodes = afficheMethodes;
    }

    public Classe(String nom)
    {
        this(null, nom, "public", null, null,
             null, null, 0, 0, true, true);
    }


    /* GETTERS */

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getVisibilite() { return visibilite; }

    public ArrayList<Attribut> getAttributs() { return attributs; }
    public ArrayList<Methode> getMethodes() { return methodes; }

    public ArrayList<String> getStereotype() { return stereotype; }
    public ArrayList<String> getPredefini() { return predefini; }

    public int getPosX() { return coordX; }
    public int getPosY() { return coordY; }

    public int getNbAttributs() { return attributs.size(); }
    public int getNbMethodes() { return methodes.size(); }

    public Attribut getAttribut(int i) { return attributs.get(i); }
    public Methode getMethode(int i) { return methodes.get(i); }

    public boolean getAfficheAttributs() { return afficheAttributs; }
    public boolean getAfficheMethodes() { return afficheMethodes; }


    /* SETTERS */

    public void setId(String id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setVisibilite(String v) { visibilite = v; }

    public void setAttributs(ArrayList<Attribut> a)
    {
        attributs = a;
    }

    public void setMethodes(ArrayList<Methode> m)
    {
        methodes = m;
    }

    public void setPosX(int x) { coordX = x; }
    public void setPosY(int y) { coordY = y; }

    public void setAfficheAttributs(boolean b)
    {
        afficheAttributs = b;
    }

    public void setAfficheMethodes(boolean b)
    {
        afficheMethodes = b;
    }


    /* GESTION DES ATTRIBUTS */

    public void ajouterAttribut(String nomAttribut)
    {
        attributs.add(new Attribut(nomAttribut));
    }

    public void supprimerAttribut(int index)
    {
        attributs.remove(index);
    }


    /* GESTION DES METHODES */

    public void ajouterMethode(String nomMethode)
    {
        methodes.add(new Methode(nomMethode));
    }

    public void supprimerMethode(int index)
    {
        methodes.remove(index);
    }


    /* GESTION DES STEREOTYPES */

    public void ajouterStereotype(String nom)
    {
        stereotype.add(nom);
    }

    public void supprimerStereotype(int index)
    {
        stereotype.remove(index);
    }


    /* GESTION DES PREDEFINIS */

    public void ajouterPredefini(String nom)
    {
        predefini.add(nom);
    }

    public void supprimerPredefini(int index)
    {
        predefini.remove(index);
    }


    /* AFFICHAGE */

    @Override
    public String toString()
    {
        String sRet = "===== " + visibilite + " " + nom + " =====\n";

        sRet += "ID : " + id + "\n";
        sRet += "Position : (" + coordX + ", " + coordY + ")\n";

        sRet += "Stéréotypes : " + stereotype
             + "   Prédéfinis : " + predefini + "\n";

        sRet += "Attributs :\n";

        if (attributs.isEmpty())
            sRet += "   aucun\n";
        else
            for (Attribut a : attributs)
                sRet += "   " + a + "\n";

        sRet += "Méthodes :\n";

        if (methodes.isEmpty())
            sRet += "   aucune\n";
        else
            for (Methode m : methodes)
                sRet += "   " + m + "\n";

        return sRet;
    }
}

