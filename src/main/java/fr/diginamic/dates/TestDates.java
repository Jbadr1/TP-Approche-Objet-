package fr.diginamic.dates;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TestDates {

    public static void main(String[] args) {

        // 1. Date d'aujourd'hui et premier format
        Date aujourdhui = new Date();
        SimpleDateFormat f1 = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println(f1.format(aujourdhui));

        // 2. Date spécifique (19 mai 2016 à 23:59:30)
        Date d = new Date(116, 4, 19, 23, 59, 30);
        SimpleDateFormat f2 = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        System.out.println(f2.format(d));

        // 3. Date système avec le deuxième format
        Date systeme = new Date();
        System.out.println(f2.format(systeme));

    } // <-- Cette accolade ferme obligatoirement la méthode main
} // <-- Cette accolade ferme obligatoirement la classe TestDates