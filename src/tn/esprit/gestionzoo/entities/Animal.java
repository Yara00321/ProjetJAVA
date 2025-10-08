package tn.esprit.gestionZoo.entities;

public class Animal {
    private String family;
    private String name;
    private int age;
    private boolean isMammal;
    private static int nbrAnimals = 0; // total number of Animal objects

    // Default constructor
    public Animal() {
        nbrAnimals++;
    }

    // Constructor with parameters
    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        setAge(age);  // use setter to validate age
        this.isMammal = isMammal;
        nbrAnimals++;
    }

    // Getters and setters
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Age cannot be negative! Setting to 0.");
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Animal name cannot be empty! Setting to 'Unknown'.");
            this.name = "Unknown";
        } else {
            this.name = name;
        }
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        if (family == null || family.trim().isEmpty()) {
            this.family = "Unknown";
        } else {
            this.family = family;
        }
    }

    public boolean isMammal() {
        return isMammal;
    }

    public void setMammal(boolean mammal) {
        this.isMammal = mammal;
    }

    public static int getNbrAnimals() {
        return nbrAnimals;
    }

    @Override
    public String toString() {
        return "Animal{name='" + name + "', family='" + family + "', age=" + age +
                ", isMammal=" + isMammal + "}";
    }
}
