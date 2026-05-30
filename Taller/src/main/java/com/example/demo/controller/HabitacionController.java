package com.example.demo.controller;

import com.example.demo.exception.HabitacionNoDisponibleException;
import com.example.demo.model.Habitacion;
import com.example.demo.service.HabitacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/habitacion")
public class HabitacionController {

    private final HabitacionService habitacionService;

    public HabitacionController(HabitacionService habitacionService) {
        this.habitacionService = habitacionService;
    }

    @PostMapping("/{numero}")
    public ResponseEntity<String> registrarHabitacion(@PathVariable String numero) {
        try {
            habitacionService.registrarHabitacion(numero);
            return ResponseEntity.ok("Habitación " + numero + " registrada exitosamente.");
        } catch (HabitacionNoDisponibleException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/{numero}")
    public ResponseEntity<?> consultarHabitacion(@PathVariable String numero) {
        try {
            Habitacion habitacion = habitacionService.consultarHabitacion(numero);
            return ResponseEntity.ok(habitacion);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}