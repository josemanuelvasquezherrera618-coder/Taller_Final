package com.example.demo.exception;

public class HabitacionNoDisponibleException extends RuntimeException {

    public HabitacionNoDisponibleException(String numero) {
        super("La habitación " + numero + " no está disponible, ya se encuentra ocupada.");
    }
}
