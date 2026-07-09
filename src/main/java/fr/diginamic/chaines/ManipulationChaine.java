package fr.diginamic.chaines;

import fr.diginamic.entites.Salarie;

public class ManipulationChaine {

    public static void main(String[] args) {

        String chaine = "Durand;Marcel;2 523.5";

        // 1) Utilisez la méthode charAt(int index) pour afficher le premier caractère de la chaine de caractères.
        char premierCaractere = chaine.charAt(0);
        System.out.println("Premier caractère : " + premierCaractere);

        // 2) Utilisez la méthode length() pour afficher la longueur de la chaine de caractères
        System.out.println("Longueur : " + chaine.length());

        // 3) Utilisez la méthode indexOf(char c) pour afficher l’index du premier « ; » contenu dans la chaine de
        // caractères.
        int indexPointVirgule = chaine.indexOf(';');
        System.out.println("Index du premier ; : " + indexPointVirgule);

        // 4) La méthode substring(int start, int end) permet d’extraire une portion de chaine de caractères comprise
        // entre un index de début (inclus) et un index de fin (exclu).
        String nom = chaine.substring(0, indexPointVirgule);
        System.out.println("Nom de famille : " + nom);

        // 5) Utilisez la méthode toUpperCase() pour afficher le nom de famille en majuscules.
        System.out.println("En majuscules : " + nom.toUpperCase());

        // 6) Utilisez la méthode toLowerCase() pour afficher le nom de famille en minuscules.
        System.out.println("En minuscules : " + nom.toLowerCase());

        // 7) Utilisez la méthode split pour découper la chaine de caractères en morceaux. La méthode Le séparateur est
        // le caractère « ; ». Cette méthode retourne un tableau. Affichez le tableau ainsi obtenu.
        String[] morceaux = chaine.split(";");
        for (int i = 0; i < morceaux.length; i++) {
            System.out.println("Morceau " + i + " : " + morceaux[i]);
        }

        // 9) Créer un Salarie à partir des 3 morceaux
        // a) supprimer l'espace dans "2 523.5" avec replace
        String salaireTexte = morceaux[2].replace(" ", "");
        // b) transformer le texte en double
        double salaire = Double.parseDouble(salaireTexte);

        Salarie salarie = new Salarie(morceaux[0], morceaux[1], salaire);
        salarie.afficher();
    }
}
