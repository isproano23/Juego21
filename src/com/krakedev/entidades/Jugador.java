package com.krakedev.entidades;

import java.util.ArrayList;

public class Jugador {
    
    private String nickname;
    private ArrayList<Carta> cartas = new ArrayList<>();
    private int puntajeCartas; // nuevo atributo

    public void recibirCarta(Carta carta) {
        cartas.add(carta);
    }

    // Método imprimir
    public void imprimir() {
        System.out.println("Jugador: " + nickname);
        System.out.println("Cartas:");
        for (Carta carta : cartas) {
            System.out.println(" - " + carta.getValor() + " (valor juego: " + carta.getValorJuego() + ")");
        }
        System.out.println("Puntaje total: " + puntajeCartas);
    }

    // Getter y Setter para nickname
    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    // Getter y Setter para puntajeCartas
    public int getPuntajeCartas() {
        return puntajeCartas;
    }

    public void setPuntajeCartas(int puntajeCartas) {
        this.puntajeCartas = puntajeCartas;
    }

    // Getter para cartas (útil para calcular puntaje)
    public ArrayList<Carta> getCartas() {
        return cartas;
    }
}
