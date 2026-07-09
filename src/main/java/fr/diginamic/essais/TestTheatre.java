package fr.diginamic.essais;

import fr.diginamic.entites.Theatre;

public class TestTheatre {

    public static void main(String[] args) {

        Theatre theatre = new Theatre("Le Grand Théâtre", 100);

        theatre.inscrire(40, 15);
        theatre.inscrire(30, 15);
        theatre.inscrire(50, 15);

        System.out.println("Total clients inscrits : " + theatre.getTotalClients());
        System.out.println("Recette totale : " + theatre.getRecetteTotale());
    }
}
