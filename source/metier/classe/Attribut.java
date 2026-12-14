package source.metier.classe;

import java.util.*;

public class Attribut
{
    /* ATTRIBUTS */

    private String nom;
    private String visibilite;
    private String type;
    private String valeurInit;
    private String multiplicite;
    private String portee;

    private ArrayList<String> stereotype;
    private ArrayList<String> predefini;

    private boolean estVisible;


    /* CONSTRUCTEURS */

    public Attribut(String nom, String visibilite, String type,
                    String valeurInit, String multiplicite,
                    String portee, boolean estVisible,
                    ArrayList<String> stereotype,
                    ArrayList<String> predefini)
    {
        this.nom = nom;
        this.visibilite = visibilite;
        this.type = type;
        this.valeurInit = valeurInit;
        this.multiplicite = multiplicite;
        this.portee = portee;
        this.estVisible = estVisible;

        this.stereotype = stereotype != null
            ? stereotype : new ArrayList<String>();

        this.predefini = predefini != null
            ? predefini : new ArrayList<String>();
    }

    public Attribut(String nom)
    {
        this(nom, "private", "int", null, null,
             "instance", true, null, null);
    }


    /* GETTERS */

    public String getNom() { return nom; }
    public String getVisibilite() { return visibilite; }
    public String getType() { return type; }
    public String getValeurInit() { return valeurInit; }
    public String getMultiplicite() { return multiplicite; }
    public String getPortee() { return portee; }

    public ArrayList<String> getStereotype() { return stereotype; }
    public ArrayList<String> getPredefini() { return predefini; }

    public boolean getEstVisible() { return estVisible; }


    /* SETTERS */

    public void setNom(String nom) { this.nom = nom; }
    public void setVisibilite(String v) { visibilite = v; }
    public void setType(String type) { this.type = type; }
    public void setValeurInit(String valeur) { valeurInit = valeur; }
    public void setMultiplicite(String m) { multiplicite = m; }
    public void setPortee(String p) { portee = p; }
    public void setEstVisible(boolean visible) { estVisible = visible; }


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
        String sRet = "";

        for (String s : stereotype)
            sRet += "«" + s + "» ";

        if ("public".equals(visibilite)) sRet += "+";
        else if ("protected".equals(visibilite)) sRet += "#";
        else if ("package".equals(visibilite)) sRet += "~";
        else sRet += "-";

        String nomAffiche = predefini.contains("gelé")
            ? nom.toUpperCase() : nom;

        sRet += " " + type + " " + nomAffiche;

        if (valeurInit != null)
            sRet += " = " + valeurInit;

        if (multiplicite != null)
            sRet += " [" + multiplicite + "]";

        if (!predefini.isEmpty())
            sRet += " {" + String.join(", ", predefini) + "}";

        return sRet;
    }
}

