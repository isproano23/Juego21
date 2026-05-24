package com.krakedev.juegos.servicios;

import java.util.ArrayList;
import java.util.Random;

import com.krakedev.entidades.Carta;

public class Dealer {
	
	private ArrayList<Carta> naipe;

	public ArrayList<Carta> getNaipe() {
		return naipe;
	}

	public void setNaipe(ArrayList<Carta> naipe) {
		this.naipe = naipe;
	}
	public Dealer() {
	    naipe = new ArrayList<>();
	    generarNaipe();
	}

	private ArrayList<Carta> cartas = new ArrayList<>();
	
	public void generarNaipe() {
	    ArrayList<String> palos = new ArrayList<>();
	    palos.add("T");
	    palos.add("CN");
	    palos.add("CR");
	    palos.add("D");

	    String[] valores = {"A","2","3","4","5","6","7","8","9","10","J","Q","K"};

	    for (String palo : palos) {
	        for (String valor : valores) {
	            Carta carta = new Carta(); // Crear objeto Carta
	            carta.setValor(valor);
	            carta.setPalo(palo);
	            carta.setValorJuego(0); // aún no se asigna valor de juego
	            naipe.add(carta);       // agregar al ArrayList
	        }
	    }
	}

	
	public int generarAleatorio(int maximo) {
        Random random = new Random();
        return random.nextInt(maximo + 1); // incluye el valor máximo
    }
	
	
	public Carta entregarCarta() {
        // 1. Generar número aleatorio entre 0 y tamaño-1
        int posicion = generarAleatorio(naipe.size() - 1);

        // 2. Recuperar la carta en esa posición
        Carta cartaSeleccionada = naipe.get(posicion);

        // 3. Eliminar la carta del ArrayList
        naipe.remove(posicion);

        // 4. Retornar la carta elegida
        return cartaSeleccionada;
    }
	
	public void ImprimirNaipe() {
	
		for(Carta carta: naipe) {
			
			carta.Imprimir();
			
		}
	}
}
