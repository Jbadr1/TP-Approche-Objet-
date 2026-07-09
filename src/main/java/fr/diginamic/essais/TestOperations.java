package fr.diginamic.essais;

import fr.diginamic.operations.Operations;

public class TestOperations {

    public static void main(String[] args) {

        double addition = Operations.calcul(10, 5, '+');
        System.out.println("10 + 5 = " + addition);

        double soustraction = Operations.calcul(10, 5, '-');
        System.out.println("10 - 5 = " + soustraction);

        double multiplication = Operations.calcul(10, 5, '*');
        System.out.println("10 * 5 = " + multiplication);

        double division = Operations.calcul(10, 5, '/');
        System.out.println("10 / 5 = " + division);
    }
}
