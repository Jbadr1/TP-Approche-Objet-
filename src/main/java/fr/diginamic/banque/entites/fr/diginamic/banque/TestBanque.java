package fr.diginamic.banque.entites.fr.diginamic.banque;

import fr.diginamic.banque.entites.Compte;
import fr.diginamic.banque.entites.CompteTaux;

public class TestBanque {
    public static void main(String[] args) {
        Compte[] comptes = new Compte[2];
        comptes[0] = new Compte("FR-001", 1000.0);
        comptes[1] = new CompteTaux("FR-002", 2000.0, 1.5);

        for (Compte c : comptes) {
            System.out.println(c);
    }
}
}