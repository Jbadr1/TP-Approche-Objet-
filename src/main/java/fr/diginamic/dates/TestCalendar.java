package fr.diginamic.dates;

import java.util.Calendar;
import java.util.Locale;
import java.util.Date;
import java.text.SimpleDateFormat;

public class   TestCalendar {

    public static void main(String[] args) {
    Calendar cal = Calendar.getInstance();
    cal.set(2016, 4, 19, 23, 59, 30);   // mois : mai = 4
    Date date2016 = cal.getTime();
    System.out.println(new SimpleDateFormat("dd/MM/yyyy").format(date2016));

    Date auj = Calendar.getInstance().getTime();
    System.out.println(new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").format(auj));

    // Noms des jours/mois selon la langue (Locale)
    String motif = "EEEE dd MMMM yyyy";
    System.out.println(new SimpleDateFormat(motif, Locale.FRANCE).format(auj));
    System.out.println(new SimpleDateFormat(motif, new Locale("ru")).format(auj));
    System.out.println(new SimpleDateFormat(motif, Locale.CHINA).format(auj));
    System.out.println(new SimpleDateFormat(motif, Locale.GERMANY).format(auj));

    }
}

