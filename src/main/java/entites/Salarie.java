package fr.diginamic.entites;

public class Salarie {
// 8) Créez une classe Salarie dans le package entites avec 3 attributs
    private String nom;
    private String prenom;
    private double salaire;

    public Salarie(String nom, String prenom, double salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.salaire = salaire;
    }

    // pour afficher joliment le salarié
    public void afficher() {
        System.out.println("Salarié : " + prenom + " " + nom
                + " - salaire : " + salaire);
    }
}
