package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;
import tn.esprit.gestionzoo.enums.Food;

public class ZooManagement {
    public static void main(String[] args) {
        // Create aquatic and terrestrial animals
        Penguin penguin = new Penguin("Bird", "Pingu", 3, false, "Antarctica", 30);
        Dolphin dolphin = new Dolphin("Mammal", "Dolly", 6, true, "Sea", 20);
        Terrestrial lion = new Terrestrial("Feline", "Simba", 5, true, 4);

        // Test implemented interface methods
        System.out.println("--- Feeding Aquatic animals ---");
        penguin.eatMeat(Food.MEAT);
        dolphin.eatMeat(Food.BOTH);

        System.out.println("\n--- Feeding Terrestrial animals ---");
        lion.eatMeat(Food.MEAT);
        lion.eatPlant(Food.PLANT);
        lion.eatPlantAndMeat(Food.BOTH);
    }
}
