package tn.esprit.gestionZoo.entities;

public class Zoo {
    private static final int maxCages = 25;
    private String name;
    private String city;
    private Animal[] animals;
    private int nbrAnimals = 0;

    // Default constructor
    public Zoo() {
        animals = new Animal[maxCages];
        this.name = "Unknown Zoo";
        this.city = "Unknown City";
    }

    // Constructor with parameters
    public Zoo(String name, String city) {
        setName(name);
        setCity(city);
        animals = new Animal[maxCages];
    }

    // Getter/Setter for name with validation
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Zoo name cannot be empty! Setting to 'Unknown Zoo'.");
            this.name = "Unknown Zoo";
        } else {
            this.name = name;
        }
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            this.city = "Unknown City";
        } else {
            this.city = city;
        }
    }

    public int getNbrAnimals() {
        return nbrAnimals;
    }

    // Add an animal to the zoo
    public boolean addAnimal(Animal animal) {
        if (nbrAnimals >= maxCages) {
            System.out.println("The zoo is full, cannot add more animals!");
            return false;
        }
        if (animal == null) {
            System.out.println("Cannot add null animal!");
            return false;
        }
        animals[nbrAnimals++] = animal;
        System.out.println(animal.getName() + " added to the zoo.");
        return true;
    }

    // Display all animals
    public void displayAnimals() {
        System.out.println("Animals in " + name + " (" + city + "):");
        for (int i = 0; i < nbrAnimals; i++) {
            System.out.println(" - " + animals[i]);
        }
    }

    @Override
    public String toString() {
        return "Zoo{name='" + name + "', city='" + city + "', number of animals=" + nbrAnimals + "}";
    }
}
