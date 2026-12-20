package ma.enset.generics.metier;

public class Commande extends Entite {
    private double montant;

    public Commande() {
    }

    public Commande(int id, double montant) {
        super(id);
        this.montant = montant;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    @Override
    public String toString() {
        return String.format("%d - %.0f DH", getId(), montant);
    }
}
