package tn.esprit.gestiondepartement.entities;

import java.util.Objects;

public class Departement {
    private int id;
    private String nom;
    private int nbrEmployes;

    // Constructeur sans paramètre
    public Departement() {}

    // Constructeur avec paramètres
    public Departement(int id, String nom, int nbrEmployes) {
        this.id = id;
        this.nom = nom;
        this.nbrEmployes = nbrEmployes;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public int getNbrEmployes() { return nbrEmployes; }
    public void setNbrEmployes(int nbrEmployes) { this.nbrEmployes = nbrEmployes; }

    // Redéfinition equals (id et nom)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Departement)) return false;
        Departement that = (Departement) o;
        return id == that.id && Objects.equals(nom, that.nom);
    }

    // HashCode (important pour HashSet)
    @Override
    public int hashCode() {
        return Objects.hash(id, nom);
    }

    // Redéfinition toString
    @Override
    public String toString() {
        return "Departement{id=" + id + ", nom='" + nom + "', nbrEmployes=" + nbrEmployes + "}";
    }
}
