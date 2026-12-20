package ma.enset.generics.utils;

import java.util.List;

/**
 * Partie 4 : classe NON générique contenant une méthode statique générique.
 * Le <T> placé avant le type de retour (void) déclare le paramètre de type
 * propre à la méthode : elle accepte une List<Produit>, une List<Client>, etc.
 */
public class AffichageUtils {

    public static <T> void afficherListe(List<T> liste) {
        for (T element : liste) {
            System.out.println(element); // appelle le toString() redéfini
        }
    }
}
