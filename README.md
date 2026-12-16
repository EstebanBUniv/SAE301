# SAE301 - Éditeur de diagrammes de classes

## Installation et lancement

Prérequis : un JDK 17 ou plus récent (`javac -version` pour vérifier).
JDOM 2.0.6 est fourni dans `lib/`, il n'y a pas de `CLASSPATH` à configurer.

- Linux / macOS : `./lancement.sh`
- Windows : double-clic sur `lancement.bat`


## Écrire un fichier XML de diagramme

Le fichier XML décrit un diagramme de classes UML. Il doit respecter la DTD `diagramme.dtd`, placée dans le même dossier.

Un exemple à ouvrir : `source/metier/xml/exemple.xml`

## Structure

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE diagramme SYSTEM "diagramme.dtd">

<diagramme nom="NomDuDiagramme">

    <!-- Définition d'une classe -->
    <classe id="C1" nom="NomClasse" ...>

        <!-- Attributs de la classe -->
        <attribut .../>

        <!-- Stéréotypes et éléments prédéfinis -->
        <stereotype .../>
        <predefini .../>

        <!-- Méthode et ses paramètres -->
        <methode ...>
            <attribut .../>
            <stereotype .../>
            <predefini .../>
        </methode>

    </classe>

    <!-- Relations entre les classes -->
    <relation classeMere="C1" classeFille="C2" .../>

</diagramme>
```

L'ordre des éléments est imposé :

- Dans `diagramme` : les classes, puis les relations.
- Dans `classe` : les attributs, les stéréotypes, les éléments prédéfinis, puis les méthodes.
- Dans `attribut` : les stéréotypes, puis les éléments prédéfinis.
- Dans `methode` : les paramètres, les stéréotypes, puis les éléments prédéfinis.

Les paramètres d'une méthode sont représentés par la balise `attribut`.

## diagramme

Représente le diagramme dans son ensemble.

- `nom` (obligatoire) : nom du diagramme.

## classe

Représente une classe du diagramme.

- `id` (obligatoire) : identifiant XML unique utilisé dans les relations.
- `nom` (obligatoire) : nom de la classe.
- `visibilite` : `public`, `private`, `protected` ou `package`. Par défaut `public`.
- `x`, `y` : position dans le diagramme, en pixels. Par défaut `0`.
- `afficheAttributs` : affichage des attributs. Par défaut `true`.
- `afficheMethodes` : affichage des méthodes. Par défaut `true`.

```xml
<classe id="Eleve" nom="Eleve" x="100" y="200">
    <attribut nom="nom" type="String"/>
    <methode nom="getNom" typeRenvoi="String"/>
</classe>
```

## attribut

Représente un attribut de classe ou un paramètre de méthode.

- `nom` (obligatoire) : nom de l'attribut.
- `type` (obligatoire) : type de l'attribut.
- `visibilite` : `public`, `private`, `protected` ou `package`. Par défaut `private`.
- `portee` : `instance` ou `classe`. Par défaut `instance`.
- `affiche` : affichage de l'attribut. Par défaut `true`.
- `valeurDefaut` : valeur initiale.
- `multiplicite` : multiplicité de l'attribut (`1`, `0..1`, `0..*`, etc.).

```xml
<attribut nom="nom" type="String"/>
<attribut nom="MAX_NOTE" type="double" portee="classe" valeurDefaut="20"/>
<attribut nom="notes" type="Note" multiplicite="0..*"/>
```

Un attribut peut également contenir des stéréotypes et des éléments prédéfinis.

```xml
<attribut nom="id" type="int">
    <stereotype nom="clePrimaire"/>
</attribut>
```

Pour utiliser les caractères `<` et `>` dans un type générique, il est possible d'utiliser `&lt;` et `&gt;`, ou une notation telle que `Liste(Note)`.

## stereotype

Permet d'ajouter un stéréotype à une classe, un attribut ou une méthode.

- `nom` (obligatoire) : nom du stéréotype.

```xml
<stereotype nom="entity"/>
<stereotype nom="controller"/>
<stereotype nom="repository"/>
```

## predefini

Permet d'ajouter un élément prédéfini à une classe, un attribut ou une méthode.

- `nom` (obligatoire) : nom de l'élément prédéfini.

```xml
<predefini nom="abstract"/> <!-- classe ou méthode abstraite -->
<predefini nom="gelé"/>     <!-- attribut dont la valeur ne peut pas changer -->
<predefini nom="feuille"/>  <!-- classe qui ne peut pas avoir de sous-classe -->
```

`final` n'existe pas en UML : on utilise `gelé` (`frozen` en anglais) pour un attribut et `feuille` (`leaf` en anglais) pour une classe. Le nom d'un attribut `gelé` est affiché en majuscules dans le diagramme ; seule l'écriture exacte `gelé` déclenche cet affichage.

## methode

Représente une méthode de classe.

- `nom` (obligatoire) : nom de la méthode.
- `visibilite` : `public`, `private`, `protected` ou `package`. Par défaut `public`.
- `portee` : `instance` ou `classe`. Par défaut `instance`.
- `affiche` : affichage de la méthode. Par défaut `true`.
- `typeRenvoi` : type de retour. Par défaut `void`.

Une méthode peut contenir des paramètres, des stéréotypes et des éléments prédéfinis.

```xml
<methode nom="getNom" typeRenvoi="String"/>

<methode nom="setNom">
    <attribut nom="nom" type="String"/>
</methode>

<methode nom="calculerMoyenne" typeRenvoi="double">
    <stereotype nom="calcul"/>
</methode>
```

## relation

Permet de relier des classes déjà déclarées dans le diagramme.

- `classeMere` (obligatoire) : identifiant de la classe mère.
- `classeFille` (obligatoire) : identifiant de la classe fille.
- `multipliciteClMere` : multiplicité côté classe mère.
- `multipliciteClFille` : multiplicité côté classe fille.
- `roleClMere` : rôle côté classe mère.
- `roleClFille` : rôle côté classe fille.
- `type` : type de relation. Par défaut `association`.
- `sens` : sens de la relation. Par défaut `bidirectionnel`.
- `classeAssociation` : identifiant de la classe d'association.

Les types de relations possibles sont :

- `association` : association entre deux classes.
- `implementation` : implémentation d'une interface.
- `heritage` : héritage entre deux classes.

Les sens possibles sont :

- `bidirectionnel` : dans les deux sens.
- `versMere` : vers la classe mère.
- `versFille` : vers la classe fille.

```xml
<relation classeMere="Domaine" classeFille="Matiere"
          multipliciteClMere="1" multipliciteClFille="0..*"
          type="association"/>

<relation classeMere="Personne" classeFille="Eleve"
          type="heritage"/>

<relation classeMere="Serializable" classeFille="Eleve"
          type="implementation"/>

<relation classeMere="Eleve" classeFille="Matiere"
          classeAssociation="Note" type="association"/>
```

## Exemple complet

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE diagramme SYSTEM "diagramme.dtd">

<diagramme nom="Gestion des notes">

    <!-- Domaine d'enseignement -->
    <classe id="Domaine" nom="Domaine" x="100" y="100">
        <attribut nom="nom" type="String"/>

        <methode nom="getNom" typeRenvoi="String"/>
    </classe>

    <!-- Matière enseignée -->
    <classe id="Matiere" nom="Matiere" x="500" y="100">
        <attribut nom="nom" type="String"/>
        <attribut nom="coefficient" type="double" valeurDefaut="1"/>

        <methode nom="getCoefficient" typeRenvoi="double"/>
    </classe>

    <!-- Informations de l'élève -->
    <classe id="Eleve" nom="Eleve" x="100" y="400">
        <attribut nom="nom" type="String"/>
        <attribut nom="prenom" type="String"/>

        <stereotype nom="entity"/>

        <methode nom="calculerMoyenne" typeRenvoi="double"/>
    </classe>

    <!-- Note obtenue par un élève -->
    <classe id="Note" nom="Note" x="500" y="400">
        <attribut nom="valeur" type="double"/>
        <attribut nom="MAX_NOTE" type="double" portee="classe" valeurDefaut="20">
            <predefini nom="gelé"/>
        </attribut>

        <methode nom="getValeur" typeRenvoi="double"/>

        <methode nom="setValeur">
            <attribut nom="valeur" type="double"/>
        </methode>
    </classe>

    <!-- Relations entre les classes -->
    <relation classeMere="Domaine" classeFille="Matiere"
              multipliciteClMere="1" multipliciteClFille="0..*"
              type="association"/>

    <relation classeMere="Matiere" classeFille="Note"
              multipliciteClMere="1" multipliciteClFille="0..*"
              type="association"/>

    <relation classeMere="Eleve" classeFille="Note"
              multipliciteClMere="1" multipliciteClFille="0..*"
              type="association"/>

</diagramme>
```

## Vérifier un fichier

```bash
xmllint --valid --noout mon_fichier.xml
```

Si la commande n'affiche rien, le fichier est valide. Sinon, elle indique la ligne et la nature de l'erreur.

Un fichier invalide ne sera pas affiché par l'application.
