package com.eddy.main;

import javax.swing.JOptionPane;

public class convertidordegrados {
    public static void main(String[] args) {

        // 1. Solicitar la temperatura en grados Celsius
        String entrada = JOptionPane.showInputDialog(null, 
                "Ingresa la temperatura en grados Celsius:");

        double celsius = Double.parseDouble(entrada);

        // 2. Mostrar un menú de opciones
        String menu = "Elige una opción de conversión:\n"
                    + "1. Celsius a Fahrenheit\n"
                    + "2. Celsius a Kelvin";

        String opcionTexto = JOptionPane.showInputDialog(null, menu);
        int opcion = Integer.parseInt(opcionTexto);

        double resultado = 0;
        String unidad = "";

        // 3. Usar switch para realizar la conversión
        switch (opcion) {
            case 1:
                resultado = (celsius * 9 / 5) + 32;
                unidad = "°F";
                break;
            case 2:
                resultado = celsius + 273.15;
                unidad = "K";
                break;
            default:
                JOptionPane.showMessageDialog(null, 
                        "Opción no válida. Elige 1 o 2.");
                return; // Termina el programa si la opción es incorrecta
        }

        // 4. Imprimir el resultado
        JOptionPane.showMessageDialog(null, 
                celsius + " °C equivalen a: " + resultado + " " + unidad);
    }
}

