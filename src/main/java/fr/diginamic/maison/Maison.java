package fr.diginamic.maison;

public class Maison {

    private Piece[] pieces = new Piece[0];

    // ajoute une pièce, avec des contrôles de sécurité
    public void ajouterPiece(Piece piece) {

        // contrôle 1 : (refuser nul)
        if (piece == null) {
            System.out.println("Erreur : impossible d'ajouter une pièce null.");
            return;
        }
        // contrôle 2 : refuser (superficie ou étage négatif)
        if (piece.getSuperficie() < 0 || piece.getEtage() < 0) {
            System.out.println("Erreur : superficie ou étage négatif.");
            return;
        }
        // agrandissement du tableau
        Piece[] nouveau = new Piece[pieces.length + 1];
        for (int i = 0; i < pieces.length; i++) {
            nouveau[i] = pieces[i];
        }
        nouveau[pieces.length] = piece;
        pieces = nouveau;
    }
    // superficie totale de la maison
    public double getSuperficieTotale() {
        double total = 0;
        for (int i = 0; i < pieces.length; i++) {
            total = total + pieces[i].getSuperficie();
        }
        return total;
    }
    // superficie d'un étage donée
    public double getSuperficieParEtage(int etage) {
        double total = 0;
        for (int i = 0; i < pieces.length; i++) {
            if (pieces[i].getEtage() == etage) {
                total = total + pieces[i].getSuperficie();
            }
        }
        return total;
    }
    // superficie globale pour un type de pièce donné
    public double getSuperficieParType(Class type) {
        double total = 0;
        for (int i = 0; i < pieces.length; i++) {
            if (pieces[i].getClass() == type) {
                total = total + pieces[i].getSuperficie();
            }
        }
        return total;
    }
    // nombre de pièces d'un type donné
    public int getNombreParType(Class type) {
        int nombre = 0;
        for (int i = 0; i < pieces.length; i++) {
            if (pieces[i].getClass() == type) {
                nombre = nombre + 1;
            }
        }
        return nombre;
    }
}
