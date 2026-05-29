package com.futbol.modelo;

import com.futbol.enums.Categoria;
import com.futbol.enums.Equipo;
import java.util.Deque;
import java.util.ArrayDeque;

public class Entrenador {
    private String nombre;
    private Categoria categoria;
    private Equipo equipo;
    private int partidosGanados;
    
    private Deque<Jugador> jugadores;

    
    public Entrenador() {
        this.jugadores = new ArrayDeque<>();
    }


    public Entrenador(String nombre, Categoria categoria, Equipo equipo, int partidosGanados) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.equipo = equipo;
        this.partidosGanados = partidosGanados;
        this.jugadores = new ArrayDeque<>();
    }

    
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }
    public void setPartidosGanados(int partidosGanados) { this.partidosGanados = partidosGanados; }

    
    public void agregarJugador(Jugador jugador) {
        this.jugadores.add(jugador);
    }

    
    public String getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
    public Equipo getEquipo() { return equipo; }
    public Deque<Jugador> getJugadores() { return jugadores; }
}