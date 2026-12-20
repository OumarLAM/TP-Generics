package ma.enset.generics.metier;

/**
 * Classe mère de toutes les classes métier.
 * Elle contient l'identifiant commun (id).
 */
public class Entite {
    private int id;

    public Entite() {
    }

    public Entite(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return String.valueOf(id);
    }
}
