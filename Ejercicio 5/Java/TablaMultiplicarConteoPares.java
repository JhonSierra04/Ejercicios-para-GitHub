package org.example;

import javax.swing.*;

public class TablaMultiplicarConteoPares {

    public static void main(String[] args) {
        int num = 0, resultado;
        int pares = 0;

        Integer.parseInt(JOptionPane.showInputDialog("Digite el numero:"));

        for (int i = 1; i <= 10; i++) {
            resultado = num * i;

            if (resultado % 2 == 0) {
                pares = pares + 1;
            }

            JOptionPane.showMessageDialog(null, num + " * " + i + " = " + resultado + "\nLos numeros pares son: " + pares);
        }
    }
}
