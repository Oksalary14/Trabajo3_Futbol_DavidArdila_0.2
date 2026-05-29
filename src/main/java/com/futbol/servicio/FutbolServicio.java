package com.futbol.servicio;

import com.futbol.enums.Categoria;
import com.futbol.enums.Equipo;
import com.futbol.modelo.Jugador;
import com.futbol.modelo.Entrenador;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class FutbolServicio {

    
    public List<Jugador> crearJugadoresEnvigado() {
        List<Jugador> lista = new ArrayList<>();
        String[] nombres = {"Juan", "Carlos", "Andres", "Luis", "David"};
        java.util.Random rnd = new java.util.Random();
        for (int i = 0; i < 5; i++) {
            Jugador j = new Jugador(nombres[i], Categoria.JUNIOR, Equipo.ENVIGADO);
            // Generar 5 goles aleatorios entre 1 y 6
            for (int k = 0; k < 5; k++) {
                j.agregarGol(rnd.nextInt(6) + 1);
            }
            lista.add(j);
        }
        return lista;
    }

    
    public Entrenador crearEntrenador(List<Jugador> jugadores) {
        Entrenador ent = new Entrenador("Profe Envigado", Categoria.JUNIOR, Equipo.ENVIGADO, 10);
        for (Jugador j : jugadores) {
            ent.agregarJugador(j);
        }
        return ent;
    }

    
    public List<String> mostrarConListIterator(Stack<Jugador> stackJugadores) {
        List<String> resultado = new ArrayList<>();
        
        ListIterator<Jugador> listIterator = stackJugadores.listIterator();
        while (listIterator.hasNext()) {
            Jugador j = listIterator.next();
            resultado.add("Nombre: " + j.getNombre() + " | Categoria: " + j.getCategoria() + " | Equipo: " + j.getEquipo());
        }
        return resultado;
    }

    
    public List<String> mostrarConIterator(Entrenador entrenador) {
        List<String> resultado = new ArrayList<>();
        
        Iterator<Jugador> iterator = entrenador.getJugadores().iterator();
        while (iterator.hasNext()) {
            Jugador j = iterator.next();
            resultado.add("Nombre: " + j.getNombre() + " | Categoria: " + j.getCategoria() + " | Equipo: " + j.getEquipo());
        }
        return resultado;
    }

    
    public List<String> filtrarJugadoresNacional(Stack<Jugador> stackJugadores) {
        
        Deque<Jugador> dequeJugadores = new ArrayDeque<>(stackJugadores);
        
        
        return dequeJugadores.stream()
            .filter(j -> j.getEquipo() == Equipo.NACIONAL)
            .map(Jugador::getNombre)
            .collect(Collectors.toList());
    }


    public Function<Jugador, Integer> funcionSumarGoles() {
        return jugador -> {
            int suma = 0;
            for (Integer gol : jugador.getGoles()) {
                suma += gol;
            }
            return suma;
        };
    }

    
    public Integer obtenerTotalGolesJugador(Jugador jugador) {
        Function<Jugador, Integer> funcion = funcionSumarGoles();
        jugador.verTotalGoles(funcion); 
        return funcion.apply(jugador);
    }
}