package set;

import java.util.TreeSet;

public interface IDepartement<T>{

    public void ajouterDepartement(T t);
    public boolean rechercherDepartement(String nom);
    public boolean rechercherDepartement(T t);
    public void supprimerDepartement(T t);
    public void displayDepartement();
    public TreeSet<T> trierDepartementById();

    // Noms demandes par le Prosit 9 (anciens noms conserves).
    public void afficherDepartements();
    public void trierDepartementsParId();
    public void trierDepartementsParNomEtNombreEmployes();
}
