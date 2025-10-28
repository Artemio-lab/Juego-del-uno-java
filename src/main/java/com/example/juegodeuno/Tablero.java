package com.example.juegodeuno;

import javafx.geometry.Insets;
import javafx.scene.layout.BorderPane;

import java.util.ArrayList;
import java.util.Collections;

public class Tablero extends BorderPane {

    private final LogicaDelJuego logica;
    private final CentroDelTablero centro;
    private final ArrayList<JugadorUI> jugadoresUI;

    public Tablero(LogicaDelJuego logica) {
        this.logica = logica;
        this.jugadoresUI = new ArrayList<>();
        for(Jugador jugador: logica.getJugadores()){
            jugadoresUI.add(new JugadorUI(jugador));
        }

        // Centro: pozo y mazo
        centro = new CentroDelTablero(logica);
        this.setCenter(centro);

        // Crear jugadores alrededor del tablero
        inicializarJugadores();

        this.setPadding(new Insets(20));
        this.setStyle("-fx-background-color: #1E1E1E;");
    }

    public CentroDelTablero getCentroDelTablero() {
        return centro;
    }


    private void inicializarJugadores() {
        var jugadores = logica.getJugadores();

        if (jugadores.size() > 0) this.setBottom(jugadoresUI.get(0)); // jugador principal
        if (jugadores.size() > 1) this.setTop(jugadoresUI.get(1));    // oponente
        if (jugadores.size() > 2) this.setLeft(jugadoresUI.get(2));
        if (jugadores.size() > 3) this.setRight(jugadoresUI.get(3));
    }

    public JugadorUI getJugadorUI(int turno) {
        return jugadoresUI.get(turno);
    }

    public ArrayList<JugadorUI>  getJugadoresUI() {
        return jugadoresUI;
    }

    public void reverseUI(){
        Collections.reverse(jugadoresUI);
    }

}
