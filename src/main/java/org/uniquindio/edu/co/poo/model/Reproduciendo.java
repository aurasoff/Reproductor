package org.uniquindio.edu.co.poo.model;

public class Reproduciendo implements Estado {
    @Override
    public void reproducir(Reproductor reproductor) {
        System.out.println(" ya está reproduciendo");
    }


    @Override
    public void detener(Reproductor reproductor) {
        System.out.println("deteniendo reproducción...");
        reproductor.cambiarEstado(new Detenido());
    }
}
