package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.exceptions.ZooFullException;

public class Zoo {
    private static final int MAX_CAGES = 3; // reduced to 3 as per instruction 33

    private String name;
    private String city;
    private Animal[] animals;
    private int nbrAnimals = 0;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.animals = new Animal[MAX_CAGES];
    }

    public int getNbrAnimals() {
        return nbrAnimals;
    }

    // Instruction 32–33: changed to void and throws ZooFullException
    public void addAnimal(Animal animal) throws ZooFullException {
        if (nbrAnimals >= MAX_CAGES) {
            throw new ZooFullException("Zoo is full! Cannot add more animals.");
        }
        animals[nbrAnimals++] = animal;
        System.out.println(animal.getName() + " added successfully. Total animals: " + nbrAnimals);
    }

    public void displayAnimals() {
        System.out.println("Animals in zoo " + name + ":");
        for (int i = 0; i < nbrAnimals; i++) {
            System.out.println(" - " + animals[i]);
        }
    }
}
