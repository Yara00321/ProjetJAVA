package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class ZooManagement {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Belvedere", "Tunis");

        Penguin p1 = new Penguin("Bird", "Pingouin1", 5, false, "Arctic", 30);
        Penguin p2 = new Penguin("Bird", "Pingouin2", 3, false, "Antarctic", 40);
        Dolphin d1 = new Dolphin("Mammal", "Dauphin1", 7, true, "Sea", 25);

        zoo.addAquaticAnimal(p1);
        zoo.addAquaticAnimal(p2);
        zoo.addAquaticAnimal(d1);

        zoo.makeAquaticsSwim();

        System.out.println("Max penguin swimming depth: " + zoo.maxPenguinSwimmingDepth());
        zoo.displayNumberOfAquaticsByType();
    }
}
