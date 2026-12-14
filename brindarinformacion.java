package com.eddy.main;

import javax.swing.JOptionPane;

public class brindarinformacion {
    public static void main(String[] args) {

        // 1. Solicitar el tema al usuario
        String tema = JOptionPane.showInputDialog(null,
                "Ingresa el nombre de un artista, película o serie:\n"
              + "Ej: Taylor Swift, Bad Bunny, Shrek, Stranger Things, BTS o Breaking Bad");

        if (tema == null) {
            return;
        }

        // Convertimos a minúsculas para que no importe si escribe con mayúsculas
        tema = tema.trim().toLowerCase();

        String info = "";

        // 2. Usar switch para mostrar la información
        switch (tema) {
            case "taylor swift":
                info = "Taylor Swift\n"
                     + "Cantante y compositora estadounidense.\n"
                     + "Conocida por: Shake It Off, Blank Space, Cruel Summer.\n"
                     + "Género: Pop / Country";
                break;

            case "bad bunny":
                info = "Bad Bunny\n"
                     + "Cantante y rapero puertorriqueño.\n"
                     + "Conocido por: Tití Me Preguntó, Dakiti, Un Verano Sin Ti.\n"
                     + "Género: Reguetón / Trap Latino";
                break;

            case "shrek":
                info = "Shrek (2001)\n"
                     + "Película animada de DreamWorks.\n"
                     + "Personajes: Shrek, Fiona, Burro.\n"
                     + "Género: Comedia / Fantasía";
                break;

            case "stranger things":
                info = "Stranger Things\n"
                     + "Serie de Netflix.\n"
                     + "Personajes: Eleven, Mike, Dustin, Will.\n"
                     + "Género: Ciencia ficción / Terror";
                break;

            case "bts":
                info = "BTS\n"
                     + "Grupo de K-Pop surcoreano.\n"
                     + "Integrantes: RM, Jin, Suga, J-Hope, Jimin, V, Jung Kook.\n"
                     + "Conocidos por: Dynamite, Butter, Permission to Dance.";
                break;

            case "breaking bad":
                info = "Breaking Bad\n"
                     + "Serie de drama criminal.\n"
                     + "Personaje principal: Walter White.\n"
                     + "Género: Drama / Crimen";
                break;

            default:
                info = "No tengo información sobre: " + tema + "\n"
                     + "Intenta con: Taylor Swift, Bad Bunny, Shrek, Stranger Things, BTS o Breaking Bad.";
                break;
        }

        // 3. Mostrar el resultado
        JOptionPane.showMessageDialog(null, info);
    }
}

