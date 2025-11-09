package tn.esprit.gestionemploye.services;

import tn.esprit.gestionemploye.entities.Employe;
import tn.esprit.gestionemploye.interfaces.IGestion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SocieteArrayList implements IGestion<Employe> {

    private ArrayList<Employe> employes = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe e) {
        employes.add(e);
        System.out.println(e.getNom() + " ajouté à la société.");
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : employes) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe t) {
        return employes.contains(t);
    }

    @Override
    public void supprimerEmploye(Employe t) {
        if (employes.remove(t)) {
            System.out.println(t.getNom() + " supprimé de la société.");
        } else {
            System.out.println("Employé non trouvé !");
        }
    }

    @Override
    public void displayEmploye() {
        System.out.println("Liste des employés:");
        for (Employe e : employes) {
            System.out.println(e);
        }
    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(employes, Comparator.comparingInt(Employe::getId));
        System.out.println("Employés triés par ID.");
    }

    @Override
    public void trierEmployeParNomDépartementEtGrade() {
        employes.sort(Comparator
                .comparing(Employe::getNom)
                .thenComparing(Employe::getDepartement)
                .thenComparingInt(Employe::getGrade));
        System.out.println("Employés triés par nom, département et grade.");
    }
}
