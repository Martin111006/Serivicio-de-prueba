package com.example.demo.model;

public class Jugador {
    private int id;
    private String nombre;
    private String equipo;
    private int numero;

    public Jugador(int id, String nombre, String equipo, int numero) {
        this.id = id;
        this.nombre = nombre;
        this.equipo = equipo;
        this.numero = numero;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEquipo() { return equipo; }
    public int getNumero() { return numero; }
}