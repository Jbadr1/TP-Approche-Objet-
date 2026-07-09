package fr.diginamic.operations;

public class CalculMoyenne {

    private double[] valeurs = new double[0];

    public void ajout(double nombre) {

        double[] nouveau = new double[valeurs.length + 1];

        for (int i = 0; i < valeurs.length; i++) {
            nouveau[i] = valeurs[i];
        }

        nouveau[valeurs.length] = nombre;

        valeurs = nouveau;
    }

    public double calcul() {
        if (valeurs.length == 0) {
            return 0; // pas de division par zéro
        }

        double somme = 0;
        for (int i = 0; i < valeurs.length; i++) {
            somme = somme + valeurs[i];
        }

        return somme / valeurs.length;
    }
}
