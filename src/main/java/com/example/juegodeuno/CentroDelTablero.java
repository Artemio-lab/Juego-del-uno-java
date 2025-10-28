package com.example.juegodeuno;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class CentroDelTablero extends VBox {

    private Label turnoLabel;
    private Button btnJugarCarta;
    private Button btnTomarCarta;
    private Button btnDecirUno;
    private Button btnPasarTurno;
    private LogicaDelJuego logica;
    private CartaUI cartaActualUI;
    private Runnable accionJugarCarta;
    private Runnable accionTomarCarta;
    private Runnable accionPasarTurno;
    private Runnable accionDecirUno;

    public CentroDelTablero(LogicaDelJuego logica) {
        this.logica = logica;
        setAlignment(Pos.CENTER);
        setSpacing(15);

        turnoLabel = new Label("Turno de: "+logica.getJugadorActual().getNombre());
        turnoLabel.setStyle("-fx-font-size: 32px; -fx-text-fill: #e848ff; -fx-font-weight: bold;");

        cartaActualUI = new CartaUI(logica.getCartaActual());

        btnJugarCarta = new Button("Jugar carta");
        btnTomarCarta = new Button("Tomar carta");
        btnDecirUno = new Button("Decir UNO");
        btnPasarTurno = new Button("Pasar Turno");

        getChildren().addAll(turnoLabel, cartaActualUI, btnJugarCarta, btnTomarCarta, btnDecirUno, btnPasarTurno);

        inicializarEventos();
    }

    public void actualizarCentro() {
        // Actualizar el label del turno
        turnoLabel.setText("Turno de: " + logica.getJugadorActual().getNombre());

        // Crear nueva carta UI con la carta actual
        CartaUI nuevaCartaUI = new CartaUI(logica.getCartaActual());

        // Buscar la carta anterior en la vista y reemplazarla
        int index = getChildren().indexOf(cartaActualUI);
        if (index != -1) {
            getChildren().set(index, nuevaCartaUI); // reemplaza en el VBox
        } else {
            getChildren().add(1, nuevaCartaUI); // si no está, la inserta después del label
        }

        // Actualizar la referencia
        cartaActualUI = nuevaCartaUI;
    }





    public void setOnJugarCarta(Runnable accion) {
        this.accionJugarCarta = accion;
    }

    private void inicializarEventos() {
        btnJugarCarta.setOnAction(e -> {
            if (accionJugarCarta != null) accionJugarCarta.run();
        });

        btnTomarCarta.setOnAction(e -> {
            if (accionTomarCarta != null) accionTomarCarta.run();
        });

        btnDecirUno.setOnAction(e -> {
            if (accionDecirUno != null) accionDecirUno.run();
        });

        btnPasarTurno.setOnAction(e -> {
            if (accionPasarTurno != null) accionPasarTurno.run();
        });
    }


    public void darGanador(Jugador jugador){
        getChildren().clear();
        Label ganador;
        ganador= new Label("El jugador: : "+jugador.getNombre()+" ha ganado la copa piston");
        ganador.setStyle("-fx-font-size: 32px; -fx-text-fill: #00ff04; -fx-font-weight: bold;");

        getChildren().add(ganador);
    }



    public void setOnTomarCarta(Runnable accion) {
        this.accionTomarCarta = accion;
    }

    public void setOnDecirUno(Runnable accion) {
        this.accionDecirUno = accion;
    }

    public void setOnPasarTurno(Runnable accion) {
        this.accionPasarTurno = accion;
    }

}
