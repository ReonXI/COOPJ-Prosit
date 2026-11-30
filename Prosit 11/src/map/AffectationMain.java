package map;

import list.Employe;
import set.Departement;

public class AffectationMain {
    public static void main(String[] args) {
        AffectationHashMap gestion = new AffectationHashMap();

        Employe e1 = new Employe(2, 1, "Ali", "Ahmed", "Informatique");
        Employe e2 = new Employe(1, 2, "Sami", "Amine", "RH");
        Employe e3 = new Employe(3, 1, "Nour", "Meriem", "Informatique");
        Departement informatique = new Departement(10, 2, "Informatique");
        Departement rh = new Departement(20, 1, "RH");

        gestion.ajouterEmployeDepartement(e1, informatique);
        gestion.ajouterEmployeDepartement(e2, rh);
        gestion.ajouterEmployeDepartement(e3, informatique);
        System.out.println("Affectations initiales :");
        gestion.afficherEmployesEtDepartements();

        // Un HashMap remplace l'ancien departement pour une cle existante.
        gestion.ajouterEmployeDepartement(e1, rh);
        System.out.println("\nApres reaffectation de Ali :");
        gestion.afficherEmployesEtDepartements();

        System.out.println("\nEmployes :");
        gestion.afficherEmployes();
        System.out.println("Departements :");
        gestion.afficherDepartements();
        System.out.println("Ali present : " + gestion.rechercherEmploye(e1));
        System.out.println("RH present : " + gestion.rechercherDepartement(rh));

        gestion.supprimerEmployeEtDepartement(e1, informatique); // Ne supprime rien : Ali est dans RH.
        gestion.supprimerEmployeEtDepartement(e1, rh);
        gestion.supprimerEmploye(e3);

        System.out.println("\nAffectations triees par id d'employe :");
        gestion.trierMap().forEach((e, d) -> System.out.println(e + " -> " + d));
    }
}
