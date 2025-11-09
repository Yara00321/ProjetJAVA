package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;
import tn.esprit.gestionzoo.exceptions.*;

public class ZooManagement {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Belvedere", "Tunis");

        try {
            Animal a1 = new Animal("Feline", "Lion", 5, true);
            zoo.addAnimal(a1);

            Animal a2 = new Animal("Bird", "Parrot", 2, false);
            zoo.addAnimal(a2);

            Animal a3 = new Animal("Reptile", "Snake", 4, false);
            zoo.addAnimal(a3);

            // Test ZooFullException
            Animal a4 = new Animal("Fish", "Goldfish", 1, false);
            zoo.addAnimal(a4); // should throw ZooFullException

        } catch (InvalidAgeException e) {
            System.out.println(" InvalidAgeException caught: " + e.getMessage());
        } catch (ZooFullException e) {
            System.out.println(" ZooFullException caught: " + e.getMessage());
        }

        zoo.displayAnimals();
    }
}
