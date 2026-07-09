package fr.diginamic.banque;

import fr.diginamic.banque.operations.*;

public class TestOperation {
    public static void main(String[] args) {
        Operation[] ops = new Operation[4];
        ops[0] = new Credit("01/01/2024", 100);
        ops[1] = new Debit ("02/01/2024", 40);
        ops[2] = new Credit("03/01/2024", 250);
        ops[3] = new Debit ("04/01/2024", 60);

        double global = 0;
        for (Operation op : ops) {
            System.out.println(op.getDate() + " - " + op.getMontant() + " € - " + op.getType());
            if (op.getType().equals("CREDIT")) {
                global += op.getMontant();
            } else {
                global -= op.getMontant();
            }
        }
        System.out.println("Montant global : " + global + " €");   // 250
    }
}