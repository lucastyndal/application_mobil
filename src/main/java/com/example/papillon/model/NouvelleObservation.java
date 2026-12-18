package com.example.papillon.model;

public class NouvelleObservation {
    private final int idPapillon;
    private final String nombre, latlng;

    public NouvelleObservation(int idPapillon, int nombre, double lat, double lon) {
        this.idPapillon = idPapillon;
        this.nombre = String.valueOf(nombre);
        this.latlng = lat + "," + lon;
    }
}
