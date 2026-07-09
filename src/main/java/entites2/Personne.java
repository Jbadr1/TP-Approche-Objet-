package entites2;

import entites.AdressePostale;

public class Personne {
    public String nom;
    public String prenom;
    public AdressePostale adresse;

    public Personne(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }
    public Personne(String nom, AdressePostale adresse, String prenom) {
        this.nom = nom;
        this.adresse = adresse;
        this.prenom = prenom;
    }
    public void afficher() {
        System.out.println(prenom + " " + nom.toUpperCase());
    }
    public String getNom() {
        return nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public AdressePostale getAdresse() {
        return adresse;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    public void setAdresse(AdressePostale adresse) {
        this.adresse = adresse;
    }
}