package com.example.juegodeuno;

import java.util.ArrayList;

public class Jugador {

    private boolean uno=false;
    private String nombre;
    private Mano mano;

    public Jugador(String nombre, Mano mano) {
        this.nombre = nombre;
        this.mano = mano;
    }

    public Jugador(String nombre) {
        this.nombre = nombre;
        mano = new Mano();
    }

    public void setMano(ArrayList<Carta> cartas) {
        mano.setCartas(cartas);
    }
    public Mano getMano(){
        return mano;
    }
    public boolean esUno() {
        return uno;
    }
    public void setUno(boolean uno) {
        this.uno = uno;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

}
