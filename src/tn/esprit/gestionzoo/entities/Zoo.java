package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionZoo.entities.Animal;

public class Zoo {
    private static final int maxCages = 25;
    private static final int maxAquatic = 10;

    private String name;
    private String city;
    private Animal[] animals;
    private Aquatic[] aquaticAnimals;
    private int nbrAnimals = 0;
    private int nbrAquatic = 0;

    public Zoo() {
        animals = new Animal[maxCages];
        aquaticAnimals = new Aquatic[maxAquatic];
    }

    public Zoo(String name, String city) {
        this();
        this.name = name;
        this.city = city;
    }

    public boolean addAnimal(Animal animal) {
        if (nbrAnimals >= maxCages) {
            System.out.println("Zoo is full!");
            return false;
        }
        animals[nbrAnimals++] = animal;
        System.out.println(animal.getName() + " added to the zoo.");
        return true;
    }

    // Instruction 26: Add aquatic animal
    public void addAquaticAnimal(Aquatic aquatic) {
        if (nbrAquatic >= maxAquatic) {
            System.out.println("No more space for aquatic animals!");
            return;
        }
        aquaticAnimals[nbrAquatic++] = aquatic;
        System.out.println(aquatic.getName() + " added to aquatic animals.");
    }

    // Instruction 27: Show swim() for all aquatics
    public void makeAquaticsSwim() {
        System.out.println("All aquatic animals are swimming:");
        for (int i = 0; i < nbrAquatic; i++) {
            aquaticAnimals[i].swim();
        }
    }

    // Instruction 29: Max swimming depth among penguins
    public float maxPenguinSwimmingDepth() {
        float maxDepth = 0;
        for (int i = 0; i < nbrAquatic; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                Penguin p = (Penguin) aquaticAnimals[i];
                if (p.getSwimmingDepth() > maxDepth) {
                    maxDepth = p.getSwimmingDepth();
                }
            }
        }
        return maxDepth;
    }

    // Instruction 30: Display number of dolphins and penguins
    public void displayNumberOfAquaticsByType() {
        int countDolphins = 0;
        int countPenguins = 0;
        for (int i = 0; i < nbrAquatic; i++) {
            if (aquaticAnimals[i] instanceof Dolphin) countDolphins++;
            else if (aquaticAnimals[i] instanceof Penguin) countPenguins++;
        }
        System.out.println("Number of dolphins: " + countDolphins);
        System.out.println("Number of penguins: " + countPenguins);
    }
}
