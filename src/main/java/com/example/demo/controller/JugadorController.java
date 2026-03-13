package com.example.demo.controller;

import com.example.demo.model.Jugador;
import com.example.demo.service.JugadorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/jugadores")
public class JugadorController {

    private final JugadorService jugadorService;

    public JugadorController(JugadorService jugadorService) {
        this.jugadorService = jugadorService;
    }

    @GetMapping
    public List<Jugador> obtenerJugadores() {
        return jugadorService.obtenerJugadores();
    }

    @GetMapping("/{id}")
    public Jugador obtenerJugadorPorId(@PathVariable int id) {
        return jugadorService.obtenerJugadorPorId(id);
    }
}