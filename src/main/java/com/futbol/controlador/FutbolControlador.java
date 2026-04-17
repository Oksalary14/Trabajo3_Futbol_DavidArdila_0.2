package com.futbol.controlador;

import com.futbol.modelo.Jugador;
import com.futbol.enums.Categoria;
import com.futbol.enums.Equipo;
import com.futbol.modelo.Entrenador;
import com.futbol.servicio.FutbolServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import java.util.Stack;

@Controller
public class FutbolControlador {

    @Autowired
    private FutbolServicio servicio;

    @GetMapping("/")
    public String index(Model model) {
        // --- PUNTO 1 ---
        List<Jugador> jugadoresLista = servicio.crearJugadoresEnvigado();
        Entrenador entrenador = servicio.crearEntrenador(jugadoresLista);
        
        // Convertir a Stack (requerido por el documento para el Punto 2 y 3)
        Stack<Jugador> stackJugadores = new Stack<>();
        stackJugadores.addAll(jugadoresLista);

        // --- PUNTO 2 ---
        model.addAttribute("listaListIterator", servicio.mostrarConListIterator(stackJugadores));
        model.addAttribute("listaIterator", servicio.mostrarConIterator(entrenador));

        // --- PUNTO 3 ---
        // Agregamos un jugador NACIONAL para probar el filtro funcional
        Jugador jNacional = new Jugador("Mateo", Categoria.JUNIOR, Equipo.NACIONAL);
        jNacional.agregarGol(3);
        stackJugadores.add(jNacional);
        model.addAttribute("jugadoresNacional", servicio.filtrarJugadoresNacional(stackJugadores));

        // --- PUNTO 4 y 5 ---
        Jugador primerJugador = jugadoresLista.get(0);
        model.addAttribute("totalGoles", servicio.obtenerTotalGolesJugador(primerJugador));
        model.addAttribute("nombreJugador", primerJugador.getNombre());

        return "index";
    }
}