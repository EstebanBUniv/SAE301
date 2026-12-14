# SAE301 - Écrire un fichier XML de diagramme

Le fichier XML décrit un diagramme de classes UML. Il doit respecter la DTD `diagramme.dtd`, placée dans le même dossier.

## Structure

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE diagramme SYSTEM "diagramme.dtd">

<diagramme nom="NomDuDiagramme">

    <!-- Définition d'une classe -->
    <classe id="C1" nom="NomClasse" ...>

        <!-- Attributs de la classe -->
        <attribut .../>

        <!-- Stéréotypes et propriétés prédéfinies -->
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

L'ordre est imposé :

- dans `diagramme` : toutes les classes, puis toutes les relations ;
- dans `classe` : tous les attributs, puis tous les stéréotypes, puis toutes les implémentations, puis tous les éléments prédéfinis, puis toutes les méthodes ;
- dans `attribut` : tous les stéréotypes ;
- dans `methode` : tous les paramètres, puis tous les stéréotypes.

Pour chaque classe, on donne ses attributs et ses méthodes. Pour chaque méthode, on donne ses paramètres, écrits avec la balise `attribut`.

## diagramme

- `nom` (obligatoire) : nom du diagramme.

## classe

- `id` (obligatoire) : identifiant unique, utilisé par `herite`, `implemente` et `relation`. Il doit respecter les règles des identifiants XML.
- `nom` (obligatoire) : nom de la classe.
- `visibilite` : `public`, `private`, `protected` ou `package`. Par défaut `private`.
- `herite` : id de la classe mère.
- `x`, `y` : position dans le diagramme, en pixels. Par défaut `0`.

## attribut

Directement dans une classe, c'est un attribut de la classe. Dans une méthode, c'est un paramètre de la méthode. La balise peut contenir des stéréotypes.

- `nom` (obligatoire)
- `type` (obligatoire) : `int`, `String`, `Liste(Attribut)`...
- `visibilite` : par défaut `private`.
- `statique` : `true` ou `false`. Par défaut `false`.
- `constante` : `true` ou `false`. Par défaut `false`.
- `valeurDefaut` : valeur initiale.
- `multiplicite` : par exemple `1`, `0..1`, `0..*`.

Les caractères `<` et `>` ne sont pas autorisés dans une valeur : écrire `&lt;` et `&gt;`, ou utiliser la notation `Liste(String)`.

```xml
<attribut nom="nbRoues" type="int" valeurDefaut="4"/>
<attribut nom="MAX" type="int" visibilite="public" statique="true" constante="true"/>
<attribut nom="options" type="Liste(Option)" multiplicite="0..*"/>
```

Un attribut peut également contenir des stéréotypes :

```xml
<attribut nom="id" type="int">
    <stereotype nom="primaryKey"/>
</attribut>
```

## stereotype

Permet d'ajouter un stéréotype à une classe, un attribut ou une méthode.

- `nom` (obligatoire) : nom du stéréotype.

```xml
<stereotype nom="entity"/>
<stereotype nom="controller"/>
<stereotype nom="repository"/>
```

## implemente

Permet d'indiquer qu'une classe implémente une interface.

- `classe` (obligatoire) : id de la classe représentant l'interface implémentée.

Une classe peut implémenter plusieurs interfaces.

```xml
<implemente classe="Serializable"/>
<implemente classe="Comparable"/>
```

## predefini

Permet d'ajouter un élément prédéfini à une classe.

- `nom` (obligatoire) : nom de l'élément prédéfini.

```xml
<predefini nom="Serializable"/>
```

## methode

- `nom` (obligatoire)
- `visibilite` : par défaut `public`.
- `constructeur` : `true` ou `false`. Par défaut `false`.
- `statique` : `true` ou `false`. Par défaut `false`.
- `abstraite` : `true` ou `false`. Par défaut `false`.
- `typeRenvoi` : type de retour de la méthode. Par défaut `void`.

Une méthode sans paramètre peut se fermer directement avec `/>`.

```xml
<methode nom="getNom" typeRenvoi="String"/>

<methode nom="setNom">
    <attribut nom="nom" type="String"/>
</methode>

<methode nom="Personne" constructeur="true">
    <attribut nom="nom" type="String"/>
    <attribut nom="age" type="int"/>
</methode>
```

Une méthode peut également contenir des stéréotypes :

```xml
<methode nom="getNom" typeRenvoi="String">
    <stereotype nom="getter"/>
</methode>
```

## relation

Relie deux classes déjà déclarées. La balise est vide.

- `classeMere` (obligatoire) : id de la première classe.
- `classeFille` (obligatoire) : id de la seconde classe.
- `multipliciteClMere` : multiplicité côté classe mère.
- `multipliciteClFille` : multiplicité côté classe fille.
- `type` : type de relation. Par défaut `multiplicite`.

Les types de relations possibles sont :

- `multiplicite` : relation classique entre deux classes.
- `implementation` : relation d'implémentation.
- `heritage` : relation d'héritage.

Les multiplicités peuvent être `1`, `0..1`, `0..*`, `1..*`, etc.

```xml
<relation classeMere="Garage" classeFille="Voiture" multipliciteClMere="1" multipliciteClFille="0..*" type="multiplicite"/>
```

```xml
<relation classeMere="Animal" classeFille="Chien" type="heritage"/>
```

```xml
<relation classeMere="Serializable" classeFille="Personne" type="implementation"/>
```

## Exemple complet

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE diagramme SYSTEM "diagramme.dtd">

<diagramme nom="SAE301">

    <classe id="Personne" nom="Personne" visibilite="public" x="0" y="0">
        <attribut nom="nom" type="String"/>
        <attribut nom="age" type="int"/>

        <stereotype nom="entity"/>
        <implemente classe="Serializable"/>
        <predefini nom="Comparable"/>

        <methode nom="Personne" constructeur="true">
            <attribut nom="nom" type="String"/>
            <attribut nom="age" type="int"/>
        </methode>
        <methode nom="getNom" typeRenvoi="String"/>
        <methode nom="setNom">
            <attribut nom="nom" type="String"/>
        </methode>
    </classe>

    <classe id="Etudiant" nom="Etudiant" herite="Personne" x="500" y="100">
        <attribut nom="numeroEtudiant" type="int"/>

        <methode nom="getNumeroEtudiant" typeRenvoi="int"/>
    </classe>

    <classe id="Serializable" nom="Serializable"/>

    <relation classeMere="Personne" classeFille="Etudiant" type="heritage"/>
    <relation classeMere="Serializable" classeFille="Personne" type="implementation"/>

</diagramme>
```

## Vérifier un fichier

```bash
xmllint --valid --noout mon_fichier.xml
```

Si la commande n'affiche rien, le fichier est valide. Sinon, elle indique la ligne et la nature de l'erreur.

Un fichier invalide ne sera pas affiché par l'application.
