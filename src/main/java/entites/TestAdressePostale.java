package entites;

public class TestAdressePostale {
    public static void main(String[] args) {
        AdressePostale adr1 = new AdressePostale(5, "des Maréchaux", 44100, "Nantes");
        AdressePostale adr2 = new AdressePostale(12, "des Tulipes", 14500, "Vire");

        System.out.println(adr1.ville);   // Nantes
        System.out.println(adr2.ville);   // Vire
    }
}