package ma.enset.generics.repository;

import ma.enset.generics.metier.Entite;

import java.util.ArrayList;
import java.util.List;

/**
 * Partie 2 : classe générique qui stocke des objets en mémoire.
 * Partie 3 : elle implémente l'interface générique Repository<T>.
 *
 * Contrainte "T extends Entite" : seuls Entite et ses sous-classes
 * (Produit, Client, Commande) sont acceptés comme type T.
 * Grâce à cette contrainte, le compilateur sait que tout objet T
 * possède la méthode getId() : on peut donc l'appeler dans rechercherParId.
 */
public class RepositoryMemoire<T extends Entite> implements Repository<T> {

    private final ArrayList<T> elements = new ArrayList<>();

    @Override
    public void ajouter(T element) {
        elements.add(element);
    }

    @Override
    public T rechercherParId(int id) {
        for (T element : elements) {
            if (element.getId() == id) {
                return element;
            }
        }
        return null; // aucun élément avec cet id
    }

    @Override
    public void supprimer(int id) {
        T element = rechercherParId(id);
        if (element != null) {
            elements.remove(element);
        }
    }

    @Override
    public List<T> trouverTous() {
        return elements;
    }
}
