package com.eddy.main;

import java.util.Scanner;

public class evaluaciondecalificacionesconletra {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu calificación numérica (0 - 100): ");
        int calificacion = scanner.nextInt();

        String letra;

        if (calificacion >= 90 && calificacion <= 100) {
            letra = "A";
        } else if (calificacion >= 80 && calificacion <= 89) {
            letra = "B";
        } else if (calificacion >= 70 && calificacion <= 79) {
            letra = "C";
        } else if (calificacion >= 60 && calificacion <= 69) {
            letra = "D";
        } else if (calificacion >= 0 && calificacion < 60) {
            letra = "F";
        } else {
            letra = "Calificación no válida";
        }

        System.out.println("Tu calificación es: " + letra);

        scanner.close();
    }
}

