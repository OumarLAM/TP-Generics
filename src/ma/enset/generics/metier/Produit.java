package ma.enset.generics.metier;

public class Produit extends Entite {
    private String nom;
    private double prix;

    public Produit() {
    }

    public Produit(int id, String nom, double prix) {
        super(id);
        this.nom = nom;
        this.prix = prix;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    @Override
    public String toString() {
        // %.0f : affiche le prix sans décimales (8500 DH au lieu de 8500.0 DH)
        return String.format("%d - %s - %.0f DH", getId(), nom, prix);
    }
}
