package geometrie;

public class TestObjetGeometrique {

    public static void main(String[] args) {
        ObjetGeometrique[] objets = new ObjetGeometrique[2];
        objets[0] = new Cercle(3);
        objets[1] = new Rectangle(4, 5);

        for (ObjetGeometrique o : objets) {
            System.out.println("Périmètre = " + o.perimetre() + ", Surface = " + o.surface());
        }
    }
}