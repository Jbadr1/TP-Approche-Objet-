package fr.diginamic.essais;

import fr.diginamic.maison.*;

public class TestMaison {

    public static void main(String[] args) {

        Maison maison = new Maison();

        maison.ajouterPiece(new Chambre(12, 1));
        maison.ajouterPiece(new Chambre(10, 1));
        maison.ajouterPiece(new Cuisine(15, 0));
        maison.ajouterPiece(new Salon(25, 0));
        maison.ajouterPiece(new SalleDeBain(6, 1));
        maison.ajouterPiece(new WC(2, 0));

        // test des contrôles
        maison.ajouterPiece(null);
        maison.ajouterPiece(new Salon(-5, 0));

        System.out.println("Superficie totale : " + maison.getSuperficieTotale());
        System.out.println("Superficie RDC (étage 0) : " + maison.getSuperficieParEtage(0));
        System.out.println("Superficie 1er étage : " + maison.getSuperficieParEtage(1));

        System.out.println("Superficie des chambres : "
                + maison.getSuperficieParType(Chambre.class));
        System.out.println("Nombre de chambres : "
                + maison.getNombreParType(Chambre.class));
    }
}
