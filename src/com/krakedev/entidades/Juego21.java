package com.krakedev.entidades;

import java.util.ArrayList;
import com.krakedev.juegos.servicios.Dealer;

public class Juego21 {
    
    private ArrayList<Jugador> jugadores;
    private Dealer dealer;

    // Método inicializar
    public void inicializar() {
        dealer = new Dealer();   // Instancia el Dealer
        cargarValores();         // Invoca a cargarValores
        jugadores = new ArrayList<>(); // Inicializa la lista de jugadores
    }

    // Método cargarValores
    public void cargarValores() {
        for (Carta carta : dealer.getNaipe()) {
            String valor = carta.getValor();
            int valorJuego = 0;

            switch (valor) {
                case "A":
                    valorJuego = 11;
                    break;
                case "J":
                case "Q":
                case "K":
                    valorJuego = 10;
                    break;
                default:
                    valorJuego = Integer.parseInt(valor);
                    break;
            }
            carta.setValorJuego(valorJuego);
        }
    }

    // Método agregarJugador
    public void agregarJugador(Jugador jugador) {
        jugadores.add(jugador);
    }

    // Método repartirCarta
    public void repartirCarta(Jugador jugador) {
        Carta carta = dealer.entregarCarta(); // Pide una carta al Dealer
        jugador.recibirCarta(carta);          // Se la entrega al jugador
    }

    // Método repartirRonda
    public void repartirRonda() {
        for (Jugador jugador : jugadores) {
            repartirCarta(jugador); // Entrega una carta a cada jugador
        }
        calcularTotal(); // calcular puntajes después de repartir
    }

    // Método calcularTotal
    public void calcularTotal() {
        for (Jugador jugador : jugadores) {
            int total = 0;
            for (Carta carta : jugador.getCartas()) {
                total += carta.getValorJuego();
            }
            jugador.setPuntajeCartas(total);
        }
    }

    // Nuevo método validarGanador
    public ArrayList<Jugador> validarGanador() {
        ArrayList<Jugador> ganadores = new ArrayList<>();
        for (Jugador jugador : jugadores) {
            if (jugador.getPuntajeCartas() == 21) {
                ganadores.add(jugador);
            }
        }
        return ganadores;
    }
    
    public void jugar() {
        for (int ronda = 1; ronda <= 3; ronda++) {
            System.out.println("=== Ronda " + ronda + " ===");
            
            // 1. Repartir cartas a todos los jugadores
            repartirRonda();
            
            // 2. Validar ganadores
            ArrayList<Jugador> ganadores = validarGanador();
            
            if (!ganadores.isEmpty()) {
                System.out.println("¡Ganadores en la ronda " + ronda + "!");
                for (Jugador ganador : ganadores) {
                    ganador.imprimir();
                }
                // Si quieres terminar el juego al encontrar ganadores, puedes hacer break aquí
                // break;
            } else {
                System.out.println("No hubo ganadores en la ronda " + ronda);
            }
        }
    }

    public void reiniciarJuego() {
        // Reinicia las cartas y puntaje de cada jugador
        for (Jugador jugador : jugadores) {
            jugador.getCartas().clear();
            jugador.setPuntajeCartas(0);
        }
        // Reinicia el dealer para que vuelva a tener todas las cartas
        dealer = new Dealer();
        cargarValores();
    }

}
