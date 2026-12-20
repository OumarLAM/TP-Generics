package ma.enset.generics;

import ma.enset.generics.metier.Client;
import ma.enset.generics.metier.Commande;
import ma.enset.generics.metier.Produit;
import ma.enset.generics.repository.Repository;
import ma.enset.generics.repository.RepositoryMemoire;
import ma.enset.generics.utils.AffichageUtils;

public class Main {
    public static void main(String[] args) {

        // Partie 3 : on déclare les variables avec le type de l'interface
        Repository<Produit> produits = new RepositoryMemoire<>();
        Repository<Client> clients = new RepositoryMemoire<>();
        Repository<Commande> commandes = new RepositoryMemoire<>();

        // 1. Ajouter trois produits
        produits.ajouter(new Produit(1, "Ordinateur portable", 8500));
        produits.ajouter(new Produit(2, "Écran", 1500));
        produits.ajouter(new Produit(3, "Clavier", 250));

        // 2. Ajouter deux clients
        clients.ajouter(new Client(1, "Ahmed", "ahmed@example.com"));
        clients.ajouter(new Client(2, "Sara", "sara@example.com"));

        // 3. Ajouter deux commandes
        commandes.ajouter(new Commande(1, 8500));
        commandes.ajouter(new Commande(2, 1750));

        // 4. Afficher les différentes listes (Partie 4 : même méthode générique pour les 3 types)
        System.out.println("Liste des produits");
        AffichageUtils.afficherListe(produits.trouverTous());

        System.out.println("Liste des clients");
        AffichageUtils.afficherListe(clients.trouverTous());

        System.out.println("Liste des commandes");
        AffichageUtils.afficherListe(commandes.trouverTous());

        // 5. Rechercher un produit par son identifiant
        Produit p = produits.rechercherParId(2);
        if (p != null) {
            // Pas besoin de cast : le compilateur sait que c'est un Produit
            System.out.println("Produit trouvé : " + p.getNom());
        }

        // 6. Supprimer un client et afficher la liste actualisée
        clients.supprimer(1);
        System.out.println("Client supprimé avec succès.");
        System.out.println("Liste des clients après suppression");
        AffichageUtils.afficherListe(clients.trouverTous());

        // 7. Essayer d'ajouter un client dans le repository des produits.
        // Décommenter la ligne suivante provoque une ERREUR DE COMPILATION :
        //
        // produits.ajouter(new Client(3, "Youssef", "youssef@example.com"));
        //
        // error: incompatible types: Client cannot be converted to Produit
        //
        // Explication : produits est de type Repository<Produit>, donc sa méthode
        // ajouter attend un paramètre de type Produit. Client et Produit héritent
        // tous les deux d'Entite, mais Client n'est PAS un Produit. Le compilateur
        // vérifie le type à la compilation et refuse l'appel : c'est la sécurité
        // de type (type safety) apportée par la généricité. Sans généricité
        // (une ArrayList<Object>), l'ajout serait accepté et l'erreur n'apparaîtrait
        // qu'à l'exécution (ClassCastException).
    }
}
