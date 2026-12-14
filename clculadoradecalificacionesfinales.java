package com.eddy.main;

import java.util.Scanner;

public class clculadoradecalificacionesfinales {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double parciales = leerCalificacion(scanner, "Ingresa la calificación de Parciales (0 - 100): ");
        double proyecto = leerCalificacion(scanner, "Ingresa la calificación del Proyecto (0 - 100): ");
        double examenFinal = leerCalificacion(scanner, "Ingresa la calificación del Examen final (0 - 100): ");

        double promedioFinal = (parciales * 0.40) + (proyecto * 0.30) + (examenFinal * 0.30);

        System.out.printf("El promedio final es: %.2f%n", promedioFinal);

        scanner.close();
    }

    private static double leerCalificacion(Scanner scanner, String mensaje) {
        double calificacion;
        while (true) {
            System.out.print(mensaje);
            if (scanner.hasNextDouble()) {
                calificacion = scanner.nextDouble();
                if (calificacion >= 0 && calificacion <= 100) {
                    return calificacion;
                }
                System.out.println("Error: la calificación debe estar entre 0 y 100.");
            } else {
                System.out.println("Error: ingresa un número válido.");
                scanner.next();
            }
        }
    }
}

