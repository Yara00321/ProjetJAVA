package tn.esprit.gestionemploye.main;

package tn.esprit.gestionemploye.main;

import tn.esprit.gestionemploye.entities.Employe;
import tn.esprit.gestionemploye.services.SocieteArrayList;

public class EmployeManagement {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(1, "Hadj", "Yara", "IT", 3);
        Employe e2 = new Employe(2, "Amor", "Hatem", "Finance", 2);
        Employe e3 = new Employe(3, "Smith", "John", "IT", 4);
        Employe e4 = new Employe(4, "Brown", "Sarah", "HR", 1);

        // Add employees
        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);
        societe.ajouterEmploye(e4);

        // Display all
        societe.displayEmploye();

        // Search examples
        System.out.println("Recherche par nom 'Hadj' : " + societe.rechercherEmploye("Hadj"));
        System.out.println("Recherche par objet e2 : " + societe.rechercherEmploye(e2));

        // Remove one
        societe.supprimerEmploye(e3);

        // Sort
        societe.trierEmployeParId();
        societe.displayEmploye();

        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();
    }
}
