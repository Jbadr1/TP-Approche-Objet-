package utils;

public class TestMethodeStatic {
    public static void main(String[] args) {
        String chaine = "12";
        int nombre = Integer.parseInt(chaine);   // "12" -> 12
        System.out.println("Entier converti : " + nombre);

        int a = 8, b = 15;
        int max = Integer.max(a, b);
        System.out.println("Maximum : " + max); // 15

    }
}
