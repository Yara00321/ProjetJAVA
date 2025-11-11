package tn.esprit.gestiondepartement.main;

import tn.esprit.gestiondepartement.entities.Departement;
import tn.esprit.gestiondepartement.services.DepartementHashSet;

public class Main {
    public static void main(String[] args) {
        DepartementHashSet dhs = new DepartementHashSet();

        Departement d1 = new Departement(1, "IT", 10);
        Departement d2 = new Departement(2, "Finance", 5);
        Departement d3 = new Departement(3, "HR", 8);

        dhs.ajouterDepartement(d1);
        dhs.ajouterDepartement(d2);
        dhs.ajouterDepartement(d3);

        System.out.println("\nTous les départements :");
        dhs.displayDepartement();

        System.out.println("\nRechercher 'Finance' : " + dhs.rechercherDepartement("Finance"));
        System.out.println("Rechercher d1 : " + dhs.rechercherDepartement(d1));

        dhs.supprimerDepartement(d2);

        System.out.println("\nDépartements triés par ID :");
        dhs.trierDepartementById().forEach(System.out::println);
    }
}
