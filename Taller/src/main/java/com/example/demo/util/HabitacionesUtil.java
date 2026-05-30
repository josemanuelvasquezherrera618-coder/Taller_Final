package com.example.demo.util;

import com.example.demo.model.Habitacion;

import java.util.ArrayList;
import java.util.List;

public class HabitacionesUtil {

    public static List<Habitacion> generarHabitaciones() {
        List<Habitacion> habitaciones = new ArrayList<>();
        for (int i = 100; i <= 130; i++) {
            habitaciones.add(new Habitacion(String.valueOf(i), true));
        }
        return habitaciones;
    }
}
