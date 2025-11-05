package org.uniquindio.edu.co.poo.model;


// SIN PATRÓN STATE if and else como un hp
// y en el patron state lo que se hace para no tener tanto descontrol,
// codigo mas limpio ^^
public class Sin {
    private String estado; // "DETENIDO", "REPRODUCIENDO", "PAUSADO"
    private String cancionActual;

    public Sin() {
        this.estado = "DETENIDO";
        this.cancionActual = "sin canción";
    }

    public void cargarCancion(String cancion) {
        this.cancionActual = cancion;
        System.out.println("canción cargada: " + cancion);
    }

    public void reproducir() {
        System.out.println(cancionActual);

        // MUCHOS IF/ELSE para cada acción
        if (estado.equals("DETENIDO")) {
            System.out.println(" iniciando reproducción...");
            estado = "REPRODUCIENDO";
        } else if (estado.equals("REPRODUCIENDO")) {
            System.out.println("ya está reproduciendo");
        } else if (estado.equals("PAUSADO")) {
            System.out.println(" reanudando reproducción...");
            estado = "REPRODUCIENDO";
        }

        System.out.println("   estado: " + estado);
    }

    public void pausar() {
        System.out.println(cancionActual);

        // MÁS IF/ELSE
        if (estado.equals("DETENIDO")) {
            System.out.println(" ya está detenido, no se puede pausar");
        } else if (estado.equals("REPRODUCIENDO")) {
            System.out.println("  pausando reproducción...");
            estado = "PAUSADO";
        } else if (estado.equals("PAUSADO")) {
            System.out.println(" ya está en pausa");
        }

        System.out.println("   estado: " + estado);
    }

    public void detener() {
        System.out.println(cancionActual);

        // MÁS IF/ELSE
        if (estado.equals("DETENIDO")) {
            System.out.println(" Ya está detenido");
        } else if (estado.equals("REPRODUCIENDO")) {
            System.out.println(" deteniendo reproducción...");
            estado = "DETENIDO";
        } else if (estado.equals("PAUSADO")) {
            System.out.println("deteniendo desde pausa...");
            estado = "DETENIDO";
        }

        System.out.println("   Estado: " + estado);
    }
}
