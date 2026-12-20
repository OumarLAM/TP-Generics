package ma.enset.generics.repository;

import java.util.List;

/**
 * Partie 3 : interface générique.
 * T est un paramètre de type : il sera remplacé par Produit, Client, Commande...
 */
public interface Repository<T> {
    void ajouter(T element);

    T rechercherParId(int id);

    void supprimer(int id);

    List<T> trouverTous();
}
