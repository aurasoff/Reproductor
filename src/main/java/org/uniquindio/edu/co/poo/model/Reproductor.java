package org.uniquindio.edu.co.poo.model;

public class Reproductor {
    private Estado estado;
    private String cancionActual;
// se hacen los metodos dependinedo de la accion que queremos
    public Reproductor() {
        this.estado = new Detenido();
        this.cancionActual = "sin canción";
    }

    public void cambiarEstado(Estado nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("   estado: " + estado.getClass().getSimpleName());
    }

    public void cargarCancion(String cancion) {
        this.cancionActual = cancion;
        System.out.println(" canción cargada: " + cancion);
    }

    public void reproducir() {
        System.out.println(cancionActual);
        estado.reproducir(this);
    }

    public void detener() {
        System.out.println(cancionActual);
        estado.detener(this);
    }
}
