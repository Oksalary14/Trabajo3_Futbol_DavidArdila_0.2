package com.futbol.modelo;

import com.futbol.enums.Categoria;
import com.futbol.enums.Equipo;
import java.util.Stack;
import java.util.function.Function;

public class Jugador {
    private String nombre;
    private Categoria categoria;
    private Equipo equipo;
    // Punto 1: Stack de enteros que se llame goles
    private Stack<Integer> goles;

    // Constructor vacío
    public Jugador() {
        this.goles = new Stack<>();
    }

    // Constructor con parámetros (nombre, categoría, equipo)
    public Jugador(String nombre, Categoria categoria, Equipo equipo) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.equipo = equipo;
        this.goles = new Stack<>();
    }

    // Métodos Set (requeridos en el documento)
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }

    // Método para agregar goles al Stack
    public void agregarGol(int gol) {
        this.goles.push(gol);
    }

    // Getters
    public String getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
    public Equipo getEquipo() { return equipo; }
    public Stack<Integer> getGoles() { return goles; }

    // Punto 5: Método verTotalGoles que recibe la función del Punto 4
    public void verTotalGoles(Function<Jugador, Integer> funcionGoles) {
        Integer total = funcionGoles.apply(this);
        System.out.println("Total de goles de " + nombre + ": " + total);
    }
}