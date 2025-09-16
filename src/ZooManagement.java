import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ZooManagement {
    public static void main(String[] args) {

        Animal lyon = new Animal();
        lyon.name="simba";
        lyon.age=10;
        lyon.isMammal=true;
        Zoo myZoo= new Zoo();
        myZoo.name="belvider";
        myZoo.city="Tunis";
        myZoo.nbrCages=25;
        myZoo.animals= new Animal[25];
        System.out.println("Welcome to the Zoo Management ");
        myZoo.displayZoo();

        System.out.println(myZoo);             // Appelle automatiquement toString()
        System.out.println(myZoo.toString());  // Même résultat


    }    }
