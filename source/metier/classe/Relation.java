package source.metier.classe;

public class Relation
{
    /* ATTRIBUTS */

    private Classe classeMere;
    private Classe classeFille;
    private Classe classeAssociation;

    private String multipliciteClMere;
    private String multipliciteClFille;

    private String roleClMere;
    private String roleClFille;

    private String typeRel;
    private String sens;


    /* CONSTRUCTEUR */

    public Relation(Classe classeMere, Classe classeFille,
                    String multipliciteClMere,
                    String multipliciteClFille,
                    String roleClMere,
                    String roleClFille,
                    String typeRel,
                    String sens,
                    Classe classeAssociation)
    {
        this.classeMere = classeMere;
        this.classeFille = classeFille;
        this.multipliciteClMere = multipliciteClMere;
        this.multipliciteClFille = multipliciteClFille;
        this.roleClMere = roleClMere;
        this.roleClFille = roleClFille;
        this.typeRel = typeRel;
        this.sens = sens;
        this.classeAssociation = classeAssociation;
    }


    /* GETTERS */

    public Classe getClasseMere() { return classeMere; }
    public Classe getClasseFille() { return classeFille; }
    public Classe getClasseAssociation() { return classeAssociation; }

    public String getMultipliciteClMere()
    {
        return multipliciteClMere;
    }

    public String getMultipliciteClFille()
    {
        return multipliciteClFille;
    }

    public String getRoleClMere() { return roleClMere; }
    public String getRoleClFille() { return roleClFille; }

    public String getTypeRel() { return typeRel; }
    public String getSens() { return sens; }


    /* SETTERS */

    public void setClasseMere(Classe c) { classeMere = c; }
    public void setClasseFille(Classe c) { classeFille = c; }

    public void setClasseAssociation(Classe c)
    {
        classeAssociation = c;
    }

    public void setMultipliciteClMere(String m)
    {
        multipliciteClMere = m;
    }

    public void setMultipliciteClFille(String m)
    {
        multipliciteClFille = m;
    }

    public void setRoleClMere(String r) { roleClMere = r; }
    public void setRoleClFille(String r) { roleClFille = r; }

    public void setTypeRel(String type) { typeRel = type; }
    public void setSens(String sens) { this.sens = sens; }


    /* AFFICHAGE */

    @Override
    public String toString()
    {
        return classeMere.getNom() + " (" + multipliciteClMere
             + ") ---- " + classeFille.getNom()
             + " (" + multipliciteClFille + ")"
             + " [" + typeRel + ", " + sens + "]";
    }
}

