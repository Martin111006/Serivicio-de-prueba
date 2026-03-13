package com.example.demo.service;

import com.example.demo.model.Jugador;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class JugadorService {
    private List<Jugador> jugadores = new ArrayList<>();

    public JugadorService() {
        jugadores.add(new Jugador(1, "Menssi", "Aston Birria", 1000));
        jugadores.add(new Jugador(2, "Cristiano Penaldo", "Chivas", 7));
        jugadores.add(new Jugador(3, "Juan Pablo", "Jaivas Bravas", 1));
        jugadores.add(new Jugador(4, "Martin", "Pumas", 10));
    }

    public List<Jugador> obtenerJugadores() {
        return jugadores;
    }

    public Jugador obtenerJugadorPorId(int id) {
        for (Jugador j : jugadores) {
            if (j.getId() == id) {
                return j;
            }
        }
        return null;
    }
}