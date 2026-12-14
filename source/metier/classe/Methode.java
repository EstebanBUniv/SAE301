package source.metier.classe;

import java.util.*;

public class Methode
{
    /* ATTRIBUTS */

    private String nom;
    private String visibilite;
    private String typeRenvoi;
    private String portee;

    private ArrayList<Attribut> arguments;
    private ArrayList<String> stereotype;
    private ArrayList<String> predefini;

    private boolean estVisible;


    /* CONSTRUCTEURS */

    public Methode(String nom, String visibilite, String typeRenvoi,
                   String portee, boolean estVisible,
                   ArrayList<Attribut> arguments,
                   ArrayList<String> stereotype,
                   ArrayList<String> predefini)
    {
        this.nom = nom;
        this.visibilite = visibilite;
        this.typeRenvoi = typeRenvoi;
        this.portee = portee;
        this.estVisible = estVisible;

        this.arguments = arguments != null
            ? arguments : new ArrayList<Attribut>();

        this.stereotype = stereotype != null
            ? stereotype : new ArrayList<String>();

        this.predefini = predefini != null
            ? predefini : new ArrayList<String>();
    }

    public Methode(String nom)
    {
        this(nom, "public", "void", "instance",
             true, null, null, null);
    }


    /* GETTERS */

    public String getNom() { return nom; }
    public String getVisibilite() { return visibilite; }
    public String getTypeRenvoi() { return typeRenvoi; }
    public String getPortee() { return portee; }

    public ArrayList<Attribut> getArguments() { return arguments; }

    public int getNbArguments() { return arguments.size(); }

    public ArrayList<String> getStereotype() { return stereotype; }
    public ArrayList<String> getPredefini() { return predefini; }

    public boolean getEstVisible() { return estVisible; }

    public boolean getEstConstructeur()
    {
        return stereotype.contains("create");
    }

    public boolean getEstStatique()
    {
        return "classe".equals(portee)
            || predefini.contains("static");
    }

    public boolean getEstAbstraite()
    {
        return predefini.contains("abstract");
    }


    /* SETTERS */

    public void setNom(String nom) { this.nom = nom; }
    public void setVisibilite(String v) { visibilite = v; }
    public void setTypeRenvoi(String t) { typeRenvoi = t; }
    public void setPortee(String p) { portee = p; }

    public void setArguments(ArrayList<Attribut> a)
    {
        arguments = a;
    }

    public void setEstVisible(boolean visible)
    {
        estVisible = visible;
    }


    /* GESTION DES ARGUMENTS */

    public void ajouterAttribut(String nomAttribut)
    {
        arguments.add(new Attribut(nomAttribut));
    }

    public void supprimerAttribut(int index)
    {
        arguments.remove(index);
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
        String sArgs = "";
        boolean argMasque = false;

        for (Attribut a : arguments)
        {
            if (!a.getEstVisible())
            {
                argMasque = true;
                continue;
            }

            if (!sArgs.isEmpty())
                sArgs += ", ";

            sArgs += a.getType() + " " + a.getNom();
        }

        if (argMasque)
            sArgs += sArgs.isEmpty() ? "..." : ", ...";

        String sRet = "";

        for (String s : stereotype)
            sRet += "«" + s + "» ";

        if ("public".equals(visibilite)) sRet += "+";
        else if ("protected".equals(visibilite)) sRet += "#";
        else if ("package".equals(visibilite)) sRet += "~";
        else sRet += "-";

        sRet += " " + nom + "(" + sArgs + ") :";

        if (!getEstConstructeur())
            sRet += " " + typeRenvoi;

        if (!predefini.isEmpty())
            sRet += " {" + String.join(", ", predefini) + "}";

        return sRet;
    }
}

