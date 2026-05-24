package com.krakedev.juegos.test;

import com.krakedev.entidades.Juego21;
import com.krakedev.entidades.Jugador;
import java.util.ArrayList;

public class TestJuego21 {
    public static void main(String[] args) {
        // Instanciar Juego21
        Juego21 juego = new Juego21();
        juego.inicializar();

        // Crear jugadores
        Jugador j1 = new Jugador();
        j1.setNickname("Alice");
        juego.agregarJugador(j1);

        Jugador j2 = new Jugador();
        j2.setNickname("Bob");
        juego.agregarJugador(j2);

        Jugador j3 = new Jugador();
        j3.setNickname("Charlie");
        juego.agregarJugador(j3);

        // Primera prueba: ejecutar jugar()
        System.out.println("=== Primera prueba ===");
        juego.jugar();

        // Segunda prueba: ejecutar varias veces hasta que existan ganadores
        System.out.println("\n=== Segunda prueba ===");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Iteración " + i);
            juego.reiniciarJuego(); // reinicia puntajes y cartas
            juego.jugar();

            ArrayList<Jugador> ganadores = juego.validarGanador();
            if (!ganadores.isEmpty()) {
                System.out.println("Se encontraron ganadores en la iteración " + i);
                for (Jugador g : ganadores) {
                    g.imprimir();
                }
                break; // detener el ciclo al encontrar ganadores
            } else {
                System.out.println("No hubo ganadores en la iteración " + i);
            }
        }
    }
}
