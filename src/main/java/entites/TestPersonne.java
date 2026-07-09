package entites;

import entites2.Personne;

public class TestPersonne {
    public static void main(String[] args) {
        AdressePostale adr1 = new AdressePostale(5, "des Maréchaux", 44100, "Nantes");

        Personne p1 = new Personne("Durand", adr1, "Paul");
        Personne p2 = new Personne("Martin", adr1, "Julie");

        p1.afficher();   // Paul DURAND
        p2.afficher();   // Julie MARTIN
    }
}