
package tn.esprit.gestionzoo.entities;

public class Zoo {
    protected final int nbrCage1 = 25; // max cages
    protected String name;
    protected  String city;
    protected Animal[] animals;
    protected int nbrAnimals = 0; // current animals


    public Zoo() {
        animals = new Animal[nbrCage1];
    }

    public Zoo(String name, String city) {
        this.name=name; // contrôle ici
        this.city = city;
        animals = new Animal[nbrCage1];
    }

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println(" You have to set a Name for the zoo it cannot be empty .");
            this.name = "Empty Name";
        } else {
            this.name = name;
        }
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getNbrAnimals() {
        return nbrAnimals;
    }

    public int getNbrCage1() {
        return nbrCage1;
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("tn.esprit.gestionzoo.entities.Zoo is full! Cannot add " + animal.getName());
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println(animal.getName() + " is already in the zoo!");
            return false;
        }
        animals[nbrAnimals] = animal;
        nbrAnimals++;
        return true;
    }

    public void displayAnimals() {
        System.out.println("Animals in " + name + " tn.esprit.gestionzoo.entities.Zoo:");
        for (int i = 0; i < nbrAnimals; i++) {
            System.out.println("- " + animals[i]);
        }
    }

    public void displayZoo() {
        System.out.println("tn.esprit.gestionzoo.entities.Zoo name: " + name);
        System.out.println("City: " + city);
        System.out.println("Number of cages: " + nbrCage1);
        System.out.println("Number of animals: " + nbrAnimals);
    }

    public int searchAnimal(Animal animal) {
        if (animal == null) return -1;
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].equals(animal)) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) return false;

        for (int i = index; i < nbrAnimals - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[nbrAnimals - 1] = null;
        nbrAnimals--;
        return true;
    }

    public boolean isZooFull() {
        return nbrAnimals >= nbrCage1;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.nbrAnimals > z2.nbrAnimals) return z1;
        else if (z2.nbrAnimals > z1.nbrAnimals) return z2;
        else return null;
    }

    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Zoo{name='" + name + "', city='" + city + "', nbrAnimals=" + nbrAnimals + "}";
    }
}
