class Zoo {
    final int nbrCage1= 25; // constant max cages/animals
    String name;
    String city;
    Animal[] animals;
    int nbrAnimals = 0; // current number of animals

    // Constructors
    Zoo() {
        animals = new Animal[nbrCage1];
    }

    Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        animals = new Animal[nbrCage1];
    }


    boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Zoo is full! Cannot add " + animal.name);
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println(animal.name + " is already in the zoo!");
            return false;
        }
        animals[nbrAnimals] = animal;
        nbrAnimals++;
        return true;
    }


    void displayAnimals() {
        System.out.println("Animals in " + name + " Zoo:");
        for (int i = 0; i < nbrAnimals; i++) {
            System.out.println("- " + animals[i]);
        }
    }


    void displayZoo() {
        System.out.println("Zoo name: " + name);
        System.out.println("City: " + city);
        System.out.println("Number of cages: " + nbrCage1);
        System.out.println("Number of animals: " + nbrAnimals);
    }


    int searchAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].name.equals(animal.name)) {
                return i;
            }
        }
        return -1;
    }


    boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) return false;

        // Shift all animals left to fill the gap
        for (int i = index; i < nbrAnimals - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[nbrAnimals - 1] = null;
        nbrAnimals--;
        return true;
    }

    boolean isZooFull() {
        return nbrAnimals >= nbrCage1;
    }


    static Zoo comparerZoo(Zoo z1, Zoo z2) {
        return (z1.nbrAnimals >= z2.nbrAnimals) ? z1 : z2;
    }

    @Override
    public String toString() {
        return "Zoo{name='" + name + "', city='" + city + "', nbrAnimals=" + nbrAnimals + "}";
    }
}
