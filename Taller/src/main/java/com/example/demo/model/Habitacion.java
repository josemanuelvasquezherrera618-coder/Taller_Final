package com.example.demo.model;

public class Habitacion {

    private String numero;
    private boolean disponible;

    public Habitacion() {}

    public Habitacion(String numero, boolean disponible) {
        this.numero = numero;
        this.disponible = disponible;
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return "Habitacion{numero='" + numero + "', disponible=" + disponible + "}";
    }
}
