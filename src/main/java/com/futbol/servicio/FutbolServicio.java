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

    // --- PUNTO 1 ---
    // Cree 5 jugadores ENVIGADO + JUNIOR + Stack de goles (últimos 5 partidos)
    public List<Jugador> crearJugadoresEnvigado() {
        List<Jugador> lista = new ArrayList<>();
        String[] nombres = {"Juan", "Carlos", "Andres", "Luis", "David"};
        
        for (int i = 0; i < 5; i++) {
            Jugador j = new Jugador(nombres[i], Categoria.JUNIOR, Equipo.ENVIGADO);
            // Asignar goles aleatorios simples (simulando últimos 5 partidos)
            j.agregarGol(1); j.agregarGol(0); j.agregarGol(2); j.agregarGol(1); j.agregarGol(0);
            lista.add(j);
        }
        return lista;
    }

    // Cree 1 entrenador ENVIGADO + JUNIOR con Deque de jugadores
    public Entrenador crearEntrenador(List<Jugador> jugadores) {
        Entrenador ent = new Entrenador("Profe Envigado", Categoria.JUNIOR, Equipo.ENVIGADO, 10);
        for (Jugador j : jugadores) {
            ent.agregarJugador(j);
        }
        return ent;
    }

    // --- PUNTO 2 ---
    // ListIterator con el Stack jugadores
    public List<String> mostrarConListIterator(Stack<Jugador> stackJugadores) {
        List<String> resultado = new ArrayList<>();
        // Usamos ListIterator como pide el documento
        ListIterator<Jugador> listIterator = stackJugadores.listIterator();
        while (listIterator.hasNext()) {
            Jugador j = listIterator.next();
            resultado.add("Nombre: " + j.getNombre() + " | Categoria: " + j.getCategoria() + " | Equipo: " + j.getEquipo());
        }
        return resultado;
    }

    // Iterator con el Deque del entrenador
    public List<String> mostrarConIterator(Entrenador entrenador) {
        List<String> resultado = new ArrayList<>();
        // Usamos iterator() como pide la ayuda del documento
        Iterator<Jugador> iterator = entrenador.getJugadores().iterator();
        while (iterator.hasNext()) {
            Jugador j = iterator.next();
            resultado.add("Nombre: " + j.getNombre() + " | Categoria: " + j.getCategoria() + " | Equipo: " + j.getEquipo());
        }
        return resultado;
    }

    // --- PUNTO 3 ---
    // Convertir Stack a Deque + Funcional para filtrar NACIONAL
    public List<String> filtrarJugadoresNacional(Stack<Jugador> stackJugadores) {
        // Código exacto del documento para convertir
        Deque<Jugador> dequeJugadores = new ArrayDeque<>(stackJugadores);
        
        // Programación funcional para filtrar NACIONAL e imprimir nombres
        return dequeJugadores.stream()
            .filter(j -> j.getEquipo() == Equipo.NACIONAL)
            .map(Jugador::getNombre)
            .collect(Collectors.toList());
    }

    // --- PUNTO 4 ---
    // Function<T,R> que suma los goles de un jugador
    public Function<Jugador, Integer> funcionSumarGoles() {
        return jugador -> {
            int suma = 0;
            for (Integer gol : jugador.getGoles()) {
                suma += gol;
            }
            return suma;
        };
    }

    // --- PUNTO 5 ---
    // Ejecutar verTotalGoles en un jugador
    public Integer obtenerTotalGolesJugador(Jugador jugador) {
        Function<Jugador, Integer> funcion = funcionSumarGoles();
        // jugador.verTotalGoles(funcion); // Esto imprime en consola
        return funcion.apply(jugador); // Retornamos el valor para la web
    }
}