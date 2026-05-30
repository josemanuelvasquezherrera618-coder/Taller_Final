package com.example.demo.service;

import com.example.demo.exception.HabitacionNoDisponibleException;
import com.example.demo.model.Habitacion;
import com.example.demo.repository.HabitacionRepository;
import org.springframework.stereotype.Service;

@Service
public class HabitacionService {

    private final HabitacionRepository habitacionRepository;

    public HabitacionService(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    public void registrarHabitacion(String numero) {
        validarNumero(numero);

        Habitacion habitacion = habitacionRepository.consultarHabitacion(numero);

        if (!habitacion.isDisponible()) {
            throw new HabitacionNoDisponibleException(numero);
        }

        habitacionRepository.registrarHabitacion(numero);
    }

    public Habitacion consultarHabitacion(String numero) {
        validarNumero(numero);
        return habitacionRepository.consultarHabitacion(numero);
    }

    private void validarNumero(String numero) {
        if (numero == null || numero.isEmpty()) {
            throw new IllegalArgumentException("El número de habitación no puede ser nulo o vacío.");
        }

        int num;
        try {
            num = Integer.parseInt(numero);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El número de habitación debe ser un valor numérico.");
        }

        if (num < 100 || num > 130) {
            throw new IllegalArgumentException("El número " + numero + " no pertenece al hotel. Las habitaciones van del 100 al 130.");
        }
    }
}