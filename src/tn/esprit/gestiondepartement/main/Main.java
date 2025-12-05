package tn.esprit.gestiondepartement.main;

import tn.esprit.gestiondepartement.entities.Departement;
import tn.esprit.gestiondepartement.services.DepartementHashSet;
import tn.esprit.gestiondepartement.services.AffectationHashMap;
import tn.esprit.gestionemploye.entities.Employe;

public class Main {
    public static void main(String[] args) {

        DepartementHashSet dhs = new DepartementHashSet();

        Departement d1 = new Departement(1, "IT", 10);
        Departement d2 = new Departement(2, "Finance", 5);
        Departement d3 = new Departement(3, "HR", 8);

        dhs.ajouterDepartement(d1);
        dhs.ajouterDepartement(d2);
        dhs.ajouterDepartement(d3);

        System.out.println("Tous les départements :");
        dhs.displayDepartement();

        System.out.println("Rechercher 'Finance' : " + dhs.rechercherDepartement("Finance"));
        System.out.println("Rechercher d1 : " + dhs.rechercherDepartement(d1));

        dhs.supprimerDepartement(d2);

        System.out.println("Départements triés par ID :");
        dhs.trierDepartementById().forEach(System.out::println);

        AffectationHashMap affectation = new AffectationHashMap();


        Employe e1 = new Employe(1, "Hadj", "Yara", "IT", 3);
        Employe e2 = new Employe(2, "random1", "random", "Finance", 2);
        Employe e3 = new Employe(3, "Smith", "John", "IT", 4);


        Departement dep1 = new Departement(10, "Informatique", 12);
        Departement dep2 = new Departement(20, "Finance", 8);


        affectation.ajouterEmployeDepartement(e1, dep1);
        affectation.ajouterEmployeDepartement(e2, dep2);
        affectation.ajouterEmployeDepartement(e3, dep1);

        affectation.ajouterEmployeDepartement(e1, dep2);


        affectation.afficherEmployesEtDepartements();


        affectation.afficherEmployes();
        affectation.afficherDepartements();


        affectation.supprimerEmploye(e2);
        affectation.afficherEmployesEtDepartements();


        affectation.supprimerEmployeEtDepartement(e1, dep1);
        affectation.afficherEmployesEtDepartements();


        System.out.println("Employés triés par ID :");
        affectation.trierMap().forEach((emp, dep) ->
                System.out.println(emp + " -> " + dep)
        );
    }
}
