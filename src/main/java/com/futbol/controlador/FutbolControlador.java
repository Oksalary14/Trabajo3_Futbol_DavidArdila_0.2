package com.futbol.controlador;

import com.futbol.enums.Categoria;
import com.futbol.enums.Equipo;
import com.futbol.modelo.Jugador;
import com.futbol.modelo.Entrenador;
import com.futbol.servicio.FutbolServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

@Controller
public class FutbolControlador {

    @Autowired
    private FutbolServicio servicio;

    @GetMapping("/")
    public String index(Model model) {
        System.out.println("=== CARGANDO FORMULARIO ===");
        model.addAttribute("equipos", Equipo.values());
        model.addAttribute("categorias", Categoria.values());
        return "index";
    }

    @PostMapping("/crearJugadores")
    public String crearJugadores(
            @RequestParam("nombre1") String nombre1,
            @RequestParam("categoria1") String categoria1,
            @RequestParam("equipo1") String equipo1,
            @RequestParam("nombre2") String nombre2,
            @RequestParam("categoria2") String categoria2,
            @RequestParam("equipo2") String equipo2,
            @RequestParam("nombre3") String nombre3,
            @RequestParam("categoria3") String categoria3,
            @RequestParam("equipo3") String equipo3,
            @RequestParam("nombre4") String nombre4,
            @RequestParam("categoria4") String categoria4,
            @RequestParam("equipo4") String equipo4,
            @RequestParam("nombre5") String nombre5,
            @RequestParam("categoria5") String categoria5,
            @RequestParam("equipo5") String equipo5,
            Model model) {
        
        System.out.println("=== PROCESANDO FORMULARIO ===");
        
        try {
            // Crear jugadores con CONSTRUCTOR (Punto 1)
            Jugador j1 = new Jugador(nombre1, Categoria.valueOf(categoria1), Equipo.valueOf(equipo1));
            Jugador j2 = new Jugador(nombre2, Categoria.valueOf(categoria2), Equipo.valueOf(equipo2));
            Jugador j3 = new Jugador(nombre3, Categoria.valueOf(categoria3), Equipo.valueOf(equipo3));
            Jugador j4 = new Jugador(nombre4, Categoria.valueOf(categoria4), Equipo.valueOf(equipo4));
            Jugador j5 = new Jugador(nombre5, Categoria.valueOf(categoria5), Equipo.valueOf(equipo5));
            
            // Agregar goles
            j1.agregarGol(1); j1.agregarGol(0); j1.agregarGol(2); j1.agregarGol(1); j1.agregarGol(0);
            j2.agregarGol(2); j2.agregarGol(1); j2.agregarGol(0); j2.agregarGol(0); j2.agregarGol(1);
            j3.agregarGol(0); j3.agregarGol(0); j3.agregarGol(1); j3.agregarGol(2); j3.agregarGol(1);
            j4.agregarGol(1); j4.agregarGol(1); j4.agregarGol(1); j4.agregarGol(0); j4.agregarGol(0);
            j5.agregarGol(3); j5.agregarGol(0); j5.agregarGol(1); j5.agregarGol(1); j5.agregarGol(2);
            
            // Stack de jugadores
            Stack<Jugador> stackJugadores = new Stack<>();
            stackJugadores.add(j1);
            stackJugadores.add(j2);
            stackJugadores.add(j3);
            stackJugadores.add(j4);
            stackJugadores.add(j5);
            
            // Entrenador con CONSTRUCTOR (Punto 1)
            Entrenador entrenador = new Entrenador("Profe Envigado", Categoria.JUNIOR, Equipo.ENVIGADO, 10);
            entrenador.agregarJugador(j1);
            entrenador.agregarJugador(j2);
            entrenador.agregarJugador(j3);
            entrenador.agregarJugador(j4);
            entrenador.agregarJugador(j5);
            
            // Punto 2
            model.addAttribute("listaListIterator", servicio.mostrarConListIterator(stackJugadores));
            model.addAttribute("listaIterator", servicio.mostrarConIterator(entrenador));
            
            // Punto 3
            List<String> nacionales = servicio.filtrarJugadoresNacional(stackJugadores);
            if (nacionales == null) nacionales = new ArrayList<>();
            model.addAttribute("jugadoresNacional", nacionales);
            
            // Punto 4 y 5
            model.addAttribute("totalGoles", servicio.obtenerTotalGolesJugador(j1));
            model.addAttribute("nombreJugador", j1.getNombre());
            
            System.out.println("=== REDIRECCIONANDO A RESULTADOS ===");
            return "resultados";
            
        } catch (Exception e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Error: " + e.getMessage());
            return "index";
        }
    }
}