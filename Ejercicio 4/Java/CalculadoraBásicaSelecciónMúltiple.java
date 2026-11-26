package org.example;

import javax.swing.*;

public class CalculadoraBásicaSelecciónMúltiple {

    public static void main(String[] args) {
        double nr1 = 0, nr2 = 0, r = 0;
        int ocp;
        String operacion = "";

        ocp = Integer.parseInt(JOptionPane.showInputDialog("bienvenido ingrese su opcion\n1: SUMAR, 2: RESTAR, 3: MULTIPLICAR, 4: DIVIDIR"));

        Double.parseDouble(JOptionPane.showInputDialog("Ingrese el primer numero:"));
        Double.parseDouble(JOptionPane.showInputDialog("Ingrese el segundo numero:"));

        if (ocp == 1) {
            r = nr1 + nr2;
            operacion = "suma";
        } else if (ocp == 2) {
            r = nr1 - nr2;
            operacion = "resta";
        } else if (ocp == 3) {
            r = nr1 * nr2;
            operacion = "multiplicacion";
        } else if (ocp == 4) {
            r = nr1 / nr2;
            operacion = "division";
        } else {
            JOptionPane.showMessageDialog(null, "La opcion seleccionada no es valida");
            return;
        }

        JOptionPane.showMessageDialog(null, "El resultado de la oprecion " + operacion + " es: " + r);
    }
}

