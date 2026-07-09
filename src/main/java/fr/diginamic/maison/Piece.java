package fr.diginamic.maison;

// classe mère
public abstract class Piece {

    private double superficie;
    private int etage; // 0 = RDC, 1 = 1er étage, etc.

    public Piece(double superficie, int etage) {
        this.superficie = superficie;
        this.etage = etage;
    }
    public double getSuperficie() {
        return superficie;
    }
    public int getEtage() {
        return etage;
    }
}
