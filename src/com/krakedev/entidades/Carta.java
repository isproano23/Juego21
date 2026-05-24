package com.krakedev.entidades;

public class Carta {
	
	private String valor;
	private int valorJuego;
	private String palo;
	
	
	public String getValor() {
		return valor;
	}
	public void setValor(String valor) {
		this.valor = valor;
	}
	public int getValorJuego() {
		return valorJuego;
	}
	public void setValorJuego(int valorJuego) {
		this.valorJuego = valorJuego;
	}
	public String getPalo() {
		return palo;
	}
	public void setPalo(String palo) {
		this.palo = palo;
	}
	
	public void Imprimir() {
		
		String mensaje;
		
		mensaje= " El valor  de la carta es : "  + valor + " , " + " Valor de juego es  : " +  valorJuego  +
				" El palo es: " + palo ;
		
		System.out.println(mensaje);
		
	}
	

}
