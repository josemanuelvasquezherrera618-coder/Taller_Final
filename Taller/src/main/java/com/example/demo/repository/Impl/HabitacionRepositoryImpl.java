package com.example.demo.repository.Impl;

import com.example.demo.model.Habitacion;
import com.example.demo.repository.HabitacionRepository;
import com.example.demo.util.HabitacionesUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class HabitacionRepositoryImpl implements HabitacionRepository {

    private final Map<String, Habitacion> habitaciones = new HashMap<>();

    @PostConstruct
    public void cargarHabitaciones() {
        for (Habitacion habitacion : HabitacionesUtil.generarHabitaciones()) {
            habitaciones.put(habitacion.getNumero(), habitacion);
        }
    }

    @Override
    public void registrarHabitacion(String numero) {
        habitaciones.get(numero).setDisponible(false);
    }

    @Override
    public Habitacion consultarHabitacion(String numero) {
        return habitaciones.get(numero);
    }
}
