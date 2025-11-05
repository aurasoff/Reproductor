package org.uniquindio.edu.co.poo.model;

public class Detenido implements Estado {
    @Override
    public void reproducir(Reproductor reproductor) {
        System.out.println("iniciando reproducción...");
        reproductor.cambiarEstado(new Reproduciendo());
    }



    @Override
    public void detener(Reproductor reproductor) {
        System.out.println("ya está detenido");
    }
}
