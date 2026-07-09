package fr.diginamic.essais;

import fr.diginamic.operations.CalculMoyenne;

public class TestMoyenne {

    public static void main(String[] args) {

        // Test 1
        CalculMoyenne test1 = new CalculMoyenne();
        test1.ajout(10);
        test1.ajout(20);
        test1.ajout(30);
        System.out.println("Moyenne test 1 = " + test1.calcul()); // 20.0

        // Test 2
        CalculMoyenne test2 = new CalculMoyenne();
        test2.ajout(5);
        test2.ajout(15);
        System.out.println("Moyenne test 2 = " + test2.calcul()); // 10.0
    }
}
