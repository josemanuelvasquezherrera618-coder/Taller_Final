package com.example.demo.repository;

import com.example.demo.model.Habitacion;

public interface HabitacionRepository {

    void registrarHabitacion(String numero);

    Habitacion consultarHabitacion(String numero);
}
