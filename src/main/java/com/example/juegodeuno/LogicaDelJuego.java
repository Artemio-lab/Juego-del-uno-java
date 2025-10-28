package com.example.juegodeuno;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class LogicaDelJuego {
    private  Mazo mazo;
    private ArrayList<Jugador> jugadores;
    private int cantidadJugadores;
    private  int rondaJugador;
    private ArrayList<Carta> pozo;
    private Carta cartaActual;

    public LogicaDelJuego(int cantidadJugadores) {
        mazo = new Mazo();
        pozo = new ArrayList<>();
        this.jugadores = new ArrayList<>();
        this.cantidadJugadores = cantidadJugadores;
        rondaJugador = 0;
        mazo.barajear();
    }

    public LogicaDelJuego(ArrayList<String> nombres) {
        mazo = new Mazo();
        pozo = new ArrayList<>();
        this.jugadores = new ArrayList<>();
        rondaJugador = 0;
        mazo.barajear();;
        for (String nombre : nombres) {
            Jugador jugador = new Jugador(nombre);
            jugador.setMano(mazo.darCartas(7));
            jugadores.add(jugador);
        }
        pozo.add(mazo.darCarta());
        cartaActual = pozo.get(0);
    }

    public  void inicializarJugadores(String nombre) {
        jugadores.add(new Jugador(nombre));
        for (int i=0; i<cantidadJugadores; i++) {
            jugadores.get(i).setMano(mazo.darCartas(7));
        }
    }

    public void agregarJugador(String  nombre) {
        Jugador jugador = new Jugador(nombre);
        jugador.setMano(mazo.darCartas(7));
        jugadores.add(jugador);
    }

    public void darCarta() {
        if(!mazo.estaVacio()) {
            jugadores.get(turnoJugador()).getMano().agregarCarta(mazo.darCarta());
        }
    }

    public boolean pasarTurno(){
        boolean pasarTurno = false;
        if(mazo.estaVacio()){
            pasarTurno = true;
        }
        return pasarTurno;
    }

    public void verificarUno(){
        if(!jugadores.get(turnoJugador()).esUno()){
            jugadores.get(turnoJugador()).getMano().agregarCarta(mazo.darCarta());
            jugadores.get(turnoJugador()).getMano().agregarCarta(mazo.darCarta());
            jugadores.get(turnoJugador()).setUno(false);
            sumarRonda();
        }
    }

    public void decirUno(Mano mano) {
        if(mano.getCartas().size()==1) {
            jugadores.get(turnoJugador()).setUno(true);
        }
    }

    public boolean sePuedeAgregarCarta(Carta carta) {
        boolean sePuedePoner=false;
        if(cartaActual.esJugable(carta)){
            sePuedePoner=true;
        }
        return sePuedePoner;
    }
    //Agrega la carta al pozo y se activan los poderes
    public void ponerCarta(Carta carta){
        if(carta.esEspecial()){
            activarPoder(carta);
            pozo.add(carta);
            cambiarColor(carta.getColor());
        }else{
            pozo.add(carta);
            cambiarColor(carta.getColor());
            rondaJugador++;
        }
        cambiarCartaActual(carta);

    }

    public void cambiarCartaActual(Carta carta){
        cartaActual = carta;
    }

    public Carta getCartaActual(){
        return cartaActual;
    }

    public void activarPoder(Carta carta){
        switch(carta.devolverPoder()){
            case 1:
                rondaJugador++;
                darNCartas(2);
                rondaJugador++;
                break;
            case 2:
                rondaJugador++;
                darNCartas(4);
                rondaJugador++;
                break;
            case 3:
                rondaJugador++;
                rondaJugador++;
                Collections.reverse(jugadores);
                break;
            case 4:
                rondaJugador++;
                rondaJugador++;
                break;
            case 5:
                rondaJugador++;
                cartaActual.setValor(-1);
                break;
            default:
        }
    }

    public void cambiarColor(String color){
        this.cartaActual.setColor(color);
    }

    public void darNCartas(int n){
        for(int i = 0;i<n;i++){
            darCarta();
        }
    }

    public boolean darGanador(Jugador jugador){
        boolean ganador=false;
        if(jugador.getMano().getCartas().isEmpty()){
            ganador=true;
        }
        return ganador;
    }

    public int turnoJugador(){
        return (rondaJugador+1)%cantidadJugadores;
    }
    public void sumarRonda(){
        rondaJugador++;
    }
    public int getCantidadJugadores() {
        return  cantidadJugadores;
    }
    public void setCantidadJugadores(int cantidadJugadores) {
        this.cantidadJugadores = cantidadJugadores;
    }
    public ArrayList<Jugador> getJugadores(){
        return jugadores;
    }
    public ArrayList<Carta> getPozo(){
        return pozo;
    }
    public Jugador getJugadorActual(){
        return jugadores.get(turnoJugador());
    }
}
