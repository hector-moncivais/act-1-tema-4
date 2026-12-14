package com.eddy.main;

import java.util.Scanner;

public class calculodepreciocondescuento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el precio original del producto: ");
        double precio = scanner.nextDouble();

        double descuento = 0;

        if (precio <= 100) {
            descuento = 0;
            System.out.println("Sin descuento");
        } else if (precio > 100 && precio <= 200) {
            descuento = 0.10;
            System.out.println("Descuento aplicado: 10%");
        } else if (precio > 200 && precio <= 500) {
            descuento = 0.20;
            System.out.println("Descuento aplicado: 20%");
        } else if (precio > 500) {
            descuento = 0.25;
            System.out.println("Descuento aplicado: 25%");
        }

        double montoDescuento = precio * descuento;
        double precioFinal = precio - montoDescuento;

        System.out.println("Monto de descuento: $" + montoDescuento);
        System.out.println("Precio final: $" + precioFinal);

        scanner.close();
    }
}