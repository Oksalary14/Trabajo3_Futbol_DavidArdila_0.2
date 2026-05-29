package com.futbol.modelo;

import com.futbol.enums.Categoria;
import com.futbol.enums.Equipo;
import java.util.Stack;
import java.util.function.Function;

public class Jugador {
    private String nombre;
    private Categoria categoria;
    private Equipo equipo;
    
    private Stack<Integer> goles;

    
    public Jugador() {
        this.goles = new Stack<>();
    }

    
    public Jugador(String nombre, Categoria categoria, Equipo equipo) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.equipo = equipo;
        this.goles = new Stack<>();
    }

    
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }

    
    public void agregarGol(int gol) {
        this.goles.push(gol);
    }

    
    public String getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
    public Equipo getEquipo() { return equipo; }
    public Stack<Integer> getGoles() { return goles; }

    
    public void verTotalGoles(Function<Jugador, Integer> funcionGoles) {
        Integer total = funcionGoles.apply(this);
        System.out.println("Total de goles de " + nombre + ": " + total);
    }
}