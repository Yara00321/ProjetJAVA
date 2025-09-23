class ZooManagement {
    public static void main(String[] args) {
        Zoo zoo1 = new Zoo("Belvédère", "Tunis");
        Zoo zoo2 = new Zoo("Carthage", "Carthage");
        Animal tiger = new Animal();
        tiger.name="simba";
        Animal chat = new Animal();
        chat.name="hutchi";
        Animal chien = new Animal();
        chien.name="hutch";
        Animal  giraffe= new Animal();
        giraffe.name="giraffe";
        zoo1.addAnimal(tiger);
        zoo1.addAnimal(chat);
        zoo1.addAnimal(chien);
        zoo1.addAnimal(giraffe);
        zoo1.displayZoo();
        zoo1.displayAnimals();

        int index = zoo1.searchAnimal(tiger);

        System.out.println("Index of " + tiger.name + " in zoo1: " + index);
        Animal rubbet= new Animal();
        rubbet.name="bunny";
        int idx2 = zoo1.searchAnimal(rubbet);
        System.out.println("Index of Rex in zoo1: " + idx2);


        boolean removed = zoo1.removeAnimal(chat);
        System.out.println("Removed " + chat.name + ": " + removed);
        zoo1.displayAnimals();

        Zoo biggerZoo = Zoo.comparerZoo(zoo1, zoo2);
        System.out.println("Zoo with more animals: " + biggerZoo.name);
    }
}
