package tn.esprit.gestionZoo.main;

import tn.esprit.gestionZoo.entities.*;

public class ZooManagement {
    public static void main(String[] args) {

        // Instruction 21: create default constructors
        Aquatic aquatic1 = new Aquatic();
        Terrestrial terrestrial1 = new Terrestrial();
        Dolphin dolphin1 = new Dolphin();
        Penguin penguin1 = new Penguin();

        // Instruction 22: use parameterized constructors
        Aquatic aquatic2 = new Aquatic("Fish", "Shark", 5, false, "Ocean");
        Terrestrial terrestrial2 = new Terrestrial("Feline", "Lion", 10, true, 4);
        Dolphin dolphin2 = new Dolphin("Mammal", "Dolphin", 8, true, "Sea", 25.5f);
        Penguin penguin2 = new Penguin("Bird", "Penguin", 4, false, "Antarctica", 20.3f);

        // Instruction 23: print toString() output
        System.out.println(aquatic2);
        System.out.println(terrestrial2);
        System.out.println(dolphin2);
        System.out.println(penguin2);

        // Instruction 24: test swim() polymorphism
        aquatic2.swim();   // Aquatic version
        dolphin2.swim();   // Overridden Dolphin version
        penguin2.swim();   // Inherited Aquatic version
        Zoo zoo1 = new Zoo("Belvédère", "Tunis");
        zoo1.addAnimal(dolphin2);
        zoo1.addAnimal(penguin2);
        zoo1.addAnimal(terrestrial2);

        System.out.println("\n=== Zoo Content ===");
        zoo1.displayAnimals();

        // Observation:
        // - Dolphin overrides swim(), so it prints a specific message.
        // - Aquatic and Penguin use the same version from Aquatic (inheritance).
}
}
