package tn.esprit.gestionzoo.entities;

public class Aquatic extends Animal {
    protected String habitat; // lieu de vie

    // Default constructor
    public Aquatic() {
        super();
        this.habitat = "Unknown";
    }

    // Parameterized constructor
    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    // Getter and setter
    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        if (habitat == null || habitat.trim().isEmpty()) {
            this.habitat = "Unknown";
        } else {
            this.habitat = habitat;
        }
    }

    // Aquatic behavior
    public void swim() {
        System.out.println(getName() + " is swimming.");
    }

    @Override
    public String toString() {
        return super.toString() + ", habitat='" + habitat + "'";
    }
}
