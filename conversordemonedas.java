package com.eddy.main;

import javax.swing.JOptionPane;

public class conversordemonedas {
    public static void main(String[] args) {

        // 1. Solicitar la cantidad en pesos mexicanos
        String entrada = JOptionPane.showInputDialog(null,
                "Ingresa la cantidad en pesos mexicanos (MXN):");

        double pesos = Double.parseDouble(entrada);

        // 2. Mostrar el menú de opciones
        String menu = "Elige a qué moneda quieres convertir:\n"
                    + "1. Dólar (USD)\n"
                    + "2. Euro (EUR)\n"
                    + "3. Bath (THB)\n"
                    + "4. Yen (JPY)\n"
                    + "5. Won (KRW)\n"
                    + "6. Dólar Australiano (AUD)\n"
                    + "7. Sol (PEN)\n"
                    + "8. Dólar Canadiense (CAD)\n"
                    + "9. Bolívar (VES)";

        String opcionTexto = JOptionPane.showInputDialog(null, menu);
        int opcion = Integer.parseInt(opcionTexto);

        double resultado = 0;
        String moneda = "";

        // 3. Usar switch para realizar la conversión
        // Tipos de cambio aproximados, solo para el ejercicio
        switch (opcion) {
            case 1:
                resultado = pesos * 0.058;
                moneda = "USD - Dólares";
                break;
            case 2:
                resultado = pesos * 0.053;
                moneda = "EUR - Euros";
                break;
            case 3:
                resultado = pesos * 2.05;
                moneda = "THB - Bath";
                break;
            case 4:
                resultado = pesos * 8.85;
                moneda = "JPY - Yenes";
                break;
            case 5:
                resultado = pesos * 80.50;
                moneda = "KRW - Wones";
                break;
            case 6:
                resultado = pesos * 0.089;
                moneda = "AUD - Dólares Australianos";
                break;
            case 7:
                resultado = pesos * 0.21;
                moneda = "PEN - Soles";
                break;
            case 8:
                resultado = pesos * 0.080;
                moneda = "CAD - Dólares Canadienses";
                break;
            case 9:
                resultado = pesos * 2.10;
                moneda = "VES - Bolívares";
                break;
            default:
                JOptionPane.showMessageDialog(null,
                        "Opción no válida. Elige un número del 1 al 9.");
                return;
        }

        // 4. Imprimir el resultado
        JOptionPane.showMessageDialog(null,
                pesos + " MXN equivalen a: " + String.format("%.2f", resultado) + " " + moneda);
    }
}

