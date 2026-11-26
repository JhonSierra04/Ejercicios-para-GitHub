package org.example;

import javax.swing.*;

public class AcumulaciónYPromedioCondiciónParada {

    public static void main(String[] args) {
        double num = 0, suma = 0, contador = 0, promedio;

        Double.parseDouble(JOptionPane.showInputDialog("Digite un número mayor o igual a cero:"));

        while (num >= 0) {
            suma = suma + num;
            contador = contador + 1;

            Double.parseDouble(JOptionPane.showInputDialog("Ingrese otro número:"));
        }

        if (contador > 0) {
            promedio = suma / contador;
            JOptionPane.showMessageDialog(null, "Cantidad de números válidos: " + contador + "\nSuma total: " + suma + "\nPromedio: " + promedio);
        } else {
            JOptionPane.showMessageDialog(null, "No se ingresaron números válidos");
        }
    }
}
