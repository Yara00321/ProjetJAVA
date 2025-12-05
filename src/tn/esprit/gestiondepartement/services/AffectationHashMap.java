package tn.esprit.gestiondepartement.services;

import tn.esprit.gestionemploye.entities.Employe;
import tn.esprit.gestiondepartement.entities.Departement;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Comparator;

public class AffectationHashMap {

    private HashMap<Employe, Departement> affectations;

    public AffectationHashMap() {
        affectations = new HashMap<>();
    }

    // Instruction 2
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e)) {
            System.out.println("⚠️ L'employé " + e.getNom() + " est déjà affecté à un département !");
        } else {
            affectations.put(e, d);
            System.out.println("✅ Employé " + e.getNom() + " affecté au département " + d.getNom());
        }
    }

    // Instruction 3
    public void afficherEmployesEtDepartements() {
        System.out.println("\n📌 Liste des employés et leurs départements :");
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println(" - " + entry.getKey() + " --> " + entry.getValue());
        }
    }

    // Instruction 4
    public void supprimerEmploye(Employe e) {
        if (affectations.remove(e) != null) {
            System.out.println("❌ Employé supprimé avec succès !");
        } else {
            System.out.println("⚠️ Cet employé n'existe pas dans la collection !");
        }
    }

    // Instruction 5
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e) && affectations.get(e).equals(d)) {
            affectations.remove(e);
            System.out.println("❌ Employé et département supprimés avec succès !");
        } else {
            System.out.println("⚠️ Cet employé n'est pas affecté à ce département !");
        }
    }

    // Instruction 6
    public void afficherEmployes() {
        System.out.println("\n👥 Liste des employés :");
        for (Employe e : affectations.keySet()) {
            System.out.println(" - " + e);
        }
    }

    // Instruction 7
    public void afficherDepartements() {
        System.out.println("\n🏢 Liste des départements :");
        for (Departement d : affectations.values()) {
            System.out.println(" - " + d);
        }
    }

    // Instruction 8
    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }

    // Instruction 9
    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }

    // Instruction 10
    public TreeMap<Employe, Departement> trierMap() {
        TreeMap<Employe, Departement> sorted =
                new TreeMap<>(Comparator.comparingInt(Employe::getId));

        sorted.putAll(affectations);
        return sorted;
    }
}
