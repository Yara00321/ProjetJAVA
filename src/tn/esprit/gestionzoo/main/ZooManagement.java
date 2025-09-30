package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class ZooManagement {
    public static void main(String[] args) {
        Zoo zoo1 = new Zoo("Belvédère", "Tunis");
        Zoo zoo2 = new Zoo("Carthage", "Carthage");

        Animal tiger = new Animal();
        tiger.setName("simba");

        Animal chat = new Animal();
        chat.setName("hutchi");

        Animal chien = new Animal();
        chien.setName("hutch");

        Animal giraffe = new Animal();
        giraffe.setName("giraffe");

        zoo1.addAnimal(tiger);
        zoo1.addAnimal(chat);
        zoo1.addAnimal(chien);
        zoo1.addAnimal(giraffe);

        zoo1.displayZoo();
        zoo1.displayAnimals();

        int index = zoo1.searchAnimal(tiger);
        System.out.println("Index of " + tiger.getName() + " in zoo1: " + index);

        Animal rubbet = new Animal();
        rubbet.setName("bunny");

        int idx2 = zoo1.searchAnimal(rubbet);
        System.out.println("Index of " + rubbet.getName() + " in zoo1: " + idx2);

        boolean removed = zoo1.removeAnimal(chat);
        System.out.println("Removed " + chat.getName() + ": " + removed);

        zoo1.displayAnimals();

        Zoo biggerZoo = Zoo.comparerZoo(zoo1, zoo2);
        if (biggerZoo != null) {
            System.out.println("Zoo with more animals: " + biggerZoo.getName());
        } else {
            System.out.println("Both zoos have the same number of animals.");
        }
    }
}
