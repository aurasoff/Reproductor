package org.uniquindio.edu.co.poo.app;

import org.uniquindio.edu.co.poo.model.Reproductor;


public class Main {
    public static void main(String[] args) {

        Reproductor reproductor = new Reproductor();
        reproductor.cargarCancion("Bohemian Rhapsody - Queen");

        System.out.println("\n" + "=".repeat(50));

        reproductor.reproducir();  // Detenido → Reproduciendo
        reproductor.reproducir();  // Pausado → Reproduciendo
        reproductor.detener();     // Reproduciendo → Detenido

        System.out.println("\n" + "=".repeat(50));

    }
}