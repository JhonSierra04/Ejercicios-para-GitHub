package org.example;

import javax.swing.*;

public class DeterminaciónParidadYSignoNúmero {

    public static void main(String[] args) {
        int numer = 0;

        Integer.parseInt(JOptionPane.showInputDialog("Digite el numero:"));


        if (numer > 0) {
            JOptionPane.showMessageDialog(null, "El numero es positivo");
        } else if (numer < 0) {
            JOptionPane.showMessageDialog(null, "El numero es negativo");
        } else {
            JOptionPane.showMessageDialog(null, "El numero es cero");
        }


        if (numer % 2 == 0) {
            JOptionPane.showMessageDialog(null, numer + " es un numero par");
        } else {
            JOptionPane.showMessageDialog(null, numer + " es un numero impar");
        }
    }
}