package org.uniquindio.edu.co.poo.app;

import org.uniquindio.edu.co.poo.model.Reproductor;


public class Main {
    public static void main(String[] args) {

        Reproductor reproductor = new Reproductor();
        reproductor.cargarCancion("Candela - Ñengo Flow");

        System.out.println("\n" + "=".repeat(50));

        reproductor.reproducir();  // detenido - reproduciendo
        reproductor.reproducir();  // pausado -  reproduciendo
        reproductor.detener();     // eproduciendo - detenido

        System.out.println("\n" + "=".repeat(50));

    }
}