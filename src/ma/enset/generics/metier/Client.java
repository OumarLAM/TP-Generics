package ma.enset.generics.metier;

public class Client extends Entite {
    private String nom;
    private String email;

    public Client() {
    }

    public Client(int id, String nom, String email) {
        super(id);
        this.nom = nom;
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return getId() + " - " + nom + " - " + email;
    }
}
