# TP – La généricité en Java (application e-commerce)

Activité pratique du module **Programmation Orientée Objet Java** (ENSET).

Une application de gestion commerciale doit gérer des produits, des clients et des
commandes (ajouter, rechercher par identifiant, supprimer, lister). Plutôt que d'écrire
un repository par type (`ProduitRepository`, `ClientRepository`…), le projet utilise
**un seul repository générique** réutilisable.

## Structure du projet

```
TP-Generics/
└── src/ma/enset/generics/
    ├── Main.java                      ← Partie 5 : tests et validation
    ├── metier/
    │   ├── Entite.java                ← Partie 1 : classe mère (id)
    │   ├── Produit.java               ← nom, prix
    │   ├── Client.java                ← nom, email
    │   └── Commande.java              ← montant
    ├── repository/
    │   ├── Repository.java            ← Partie 3 : interface générique Repository<T>
    │   └── RepositoryMemoire.java     ← Partie 2 : classe générique <T extends Entite>
    └── utils/
        └── AffichageUtils.java        ← Partie 4 : méthode statique générique <T>
```

## Exécution

Avec IntelliJ IDEA : ouvrir le dossier du projet, puis lancer `Main.java` (▶).

En ligne de commande (JDK 17 ou plus) :

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out ma.enset.generics.Main
```

## Sortie obtenue

```
Liste des produits
1 - Ordinateur portable - 8500 DH
2 - Écran - 1500 DH
3 - Clavier - 250 DH
Liste des clients
1 - Ahmed - ahmed@example.com
2 - Sara - sara@example.com
Liste des commandes
1 - 8500 DH
2 - 1750 DH
Produit trouvé : Écran
Client supprimé avec succès.
Liste des clients après suppression
2 - Sara - sara@example.com
```

## Question 7 – Ajouter un client dans le repository des produits

```java
produits.ajouter(new Client(3, "Youssef", "youssef@example.com"));
```

Erreur de compilation :

```
error: incompatible types: Client cannot be converted to Produit
```

**Explication.** `produits` est déclaré `Repository<Produit>` : le paramètre de type
`T` vaut `Produit`, donc la méthode `ajouter(T element)` devient `ajouter(Produit element)`.
`Client` et `Produit` héritent tous deux d'`Entite`, mais ce sont deux classes « sœurs » :
un `Client` n'est pas un `Produit`. Le compilateur vérifie les types **avant l'exécution**
et refuse l'appel. C'est l'intérêt principal de la généricité : la **sécurité de type**.
Avec une liste non générique (`ArrayList<Object>`), l'ajout serait accepté et l'erreur
n'apparaîtrait qu'à l'exécution, sous forme de `ClassCastException`.

La ligne est présente en commentaire dans `Main.java` : la décommenter permet de
reproduire l'erreur.

## Notions mises en œuvre

| Notion du cours | Où dans le TP |
|---|---|
| Classe générique `Classe<T>` | `RepositoryMemoire<T>` |
| Contrainte sur le type (`T extends ...`) | `RepositoryMemoire<T extends Entite>` : permet d'appeler `getId()` sur un `T` |
| Interface générique | `Repository<T>` |
| Implémentation d'une interface générique | `RepositoryMemoire<T extends Entite> implements Repository<T>` |
| Méthode générique dans une classe non générique | `public static <T> void afficherListe(List<T> liste)` |
| Instanciation avec l'opérateur diamant `<>` | `new RepositoryMemoire<>()` dans `Main` |
