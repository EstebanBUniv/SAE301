# SAE301 - Écrire un fichier XML de diagramme

Le fichier XML décrit un diagramme de classes UML. Il doit respecter la DTD `diagramme.dtd`, placée dans le même dossier.

## Structure

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE diagramme SYSTEM "diagramme.dtd">

<diagramme nom="NomDuDiagramme">

	<classe ...>
		<attribut .../>
		<methode ...>
			<attribut .../>
		</methode>
	</classe>

	<relation .../>

</diagramme>
```

L'ordre est imposé :

- dans `diagramme` : toutes les classes, puis toutes les relations ;
- dans `classe` : tous les attributs, puis toutes les méthodes.

Pour chaque classe, on donne ses attributs et ses méthodes. Pour chaque méthode, on donne ses paramètres, écrits avec la balise `attribut`.

## diagramme

- `nom` (obligatoire) : nom du diagramme.

## classe

- `id` (obligatoire) : identifiant unique, utilisé par `herite`, `implemente` et `relation`. Pas d'espace, ne commence pas par un chiffre. Le plus simple est de reprendre le nom de la classe.
- `nom` (obligatoire) : nom de la classe.
- `accessibilite` : `public`, `private`, `protected` ou `package`. Par défaut `private`.
- `type` : `classe`, `abstraite`, `interface` ou `enumeration`. Par défaut `classe`.
- `herite` : id de la classe mère.
- `implemente` : id de l'interface implémentée.
- `stereotype` : texte libre, par exemple `entity` ou `controller`.
- `x`, `y` : position dans le diagramme, en pixels. Par défaut `0`.

## attribut

Directement dans une classe, c'est un attribut de la classe. Dans une méthode, c'est un paramètre de la méthode. La balise est vide et se ferme avec `/>`.

- `nom` (obligatoire)
- `type` (obligatoire) : `int`, `String`, `Liste(Attribut)`...
- `accessibilite` : par défaut `private`.
- `statique` : `true` ou `false`. Par défaut `false`.
- `constante` : `true` ou `false`. Par défaut `false`.
- `valeurDefaut` : valeur initiale.
- `multiplicite` : par exemple `1`, `0..1`, `0..*`.

Les caractères `<` et `>` ne sont pas autorisés dans une valeur : écrire `&lt;` et `&gt;`, ou utiliser la notation `Liste(String)`.

```xml
<attribut nom="nbRoues" type="int" valeurDefaut="4"/>
<attribut nom="MAX" type="int" accessibilite="public" statique="true" constante="true"/>
<attribut nom="options" type="Liste(Option)" multiplicite="0..*"/>
```

## methode

- `nom` (obligatoire)
- `accessibilite` : par défaut `public`.
- `typeRenvoi` : par défaut `void`.
- `constructeur` : `true` ou `false`. Par défaut `false`.
- `statique` : `true` ou `false`. Par défaut `false`.
- `abstraite` : `true` ou `false`. Par défaut `false`.

Une méthode sans paramètre peut se fermer directement avec `/>`.

```xml
<methode nom="getNom" typeRenvoi="String"/>

<methode nom="setNom">
	<attribut nom="nom" type="String"/>
</methode>

<methode nom="Voiture" constructeur="true">
	<attribut nom="marque" type="String"/>
	<attribut nom="nbRoues" type="int"/>
</methode>
```

## relation

Relie deux classes déjà déclarées. La balise est vide.

- `classeMere` (obligatoire) : id de la première classe.
- `classeFille` (obligatoire) : id de la seconde classe.
- `multipliciteClMere` : multiplicité côté classe mère.
- `multipliciteClFille` : multiplicité côté classe fille.

Les id doivent correspondre exactement à ceux des classes, majuscules comprises.

```xml
<relation classeMere="Garage" classeFille="Voiture" multipliciteClMere="1" multipliciteClFille="0..*"/>
```

## Exemple complet

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE diagramme SYSTEM "diagramme.dtd">

<diagramme nom="SAE301">

	<classe id="ClasseMere" nom="ClasseMere" type="classe" x="0" y="0">
		<attribut nom="nom" type="String"/>
		<attribut nom="accessibilite" type="String"/>

		<methode nom="ClasseMere" constructeur="true">
			<attribut nom="nom" type="String"/>
		</methode>
		<methode nom="getNom" typeRenvoi="String"/>
		<methode nom="getAccessibilite" typeRenvoi="String"/>
		<methode nom="setNom">
			<attribut nom="nom" type="String"/>
		</methode>
	</classe>

	<classe id="ClasseFille" nom="ClasseFille" type="classe" herite="ClasseMere" x="500" y="100">
		<attribut nom="prenom" type="String"/>

		<methode nom="getPrenom" typeRenvoi="String"/>
		<methode nom="getEstConstructeur" typeRenvoi="boolean"/>
	</classe>

	<relation classeMere="ClasseMere" classeFille="ClasseFille" multipliciteClMere="0..*" multipliciteClFille="1"/>

</diagramme>
```

## Vérifier un fichier

```bash
xmllint --valid --noout mon_fichier.xml
```

Si la commande n'affiche rien, le fichier est valide. Sinon, elle indique la ligne et la nature de l'erreur. Un fichier invalide ne sera pas affiché par l'application.
