package tn.esprit.gestionzoo.entities;

public class Animal {
    protected  String family;
    protected String name;
    protected  int age;
    protected boolean isMammal;
    static int nbrAnimals = 0; // global counter

    public Animal() {
        nbrAnimals++;
    }

    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
        nbrAnimals++;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("The age of an animal can not be negative.");
            this.age = 0;
        } else {
            this.age = age;
        }
    }
    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Animal{name='" + name + "', family='" + family + "', age=" + age +
                ", isMammal=" + isMammal + "}";
    }
}
