package com.example.juegodeuno;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;

public class Controlador extends VBox {

    private final Stage stage;
    private final VBox contenido;
    private Spinner<Integer> spinnerJugadores;
    private ArrayList<TextField> camposNombres;

    public Controlador(Stage stage) {
        this.stage = stage;

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(20));

        Label titulo = new Label("Configuración del juego UNO");
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        contenido = new VBox(15);
        contenido.setAlignment(Pos.CENTER);

        mostrarSeleccionCantidad();

        getChildren().addAll(titulo, contenido);
    }

    private void mostrarSeleccionCantidad() {
        contenido.getChildren().clear();

        Label lbl = new Label("Selecciona la cantidad de jugadores:");
        spinnerJugadores = new Spinner<>(2, 4, 2);

        Button btnContinuar = new Button("Continuar");
        btnContinuar.setOnAction(e -> mostrarCamposNombres(spinnerJugadores.getValue()));

        contenido.getChildren().addAll(lbl, spinnerJugadores, btnContinuar);
    }

    private void mostrarCamposNombres(int cantidad) {
        contenido.getChildren().clear();
        camposNombres = new ArrayList<>();

        Label lbl = new Label("Ingresa los nombres de los jugadores:");
        contenido.getChildren().add(lbl);

        for (int i = 1; i <= cantidad; i++) {
            TextField tf = new TextField();
            tf.setPromptText("Jugador " + i);
            camposNombres.add(tf);
            contenido.getChildren().add(tf);
        }

        Button btnAtras = new Button("← Volver");
        btnAtras.setOnAction(e -> mostrarSeleccionCantidad());

        Button btnEmpezar = new Button("Empezar juego");
        btnEmpezar.setOnAction(e -> iniciarJuego());

        HBox botones = new HBox(10, btnAtras, btnEmpezar);
        botones.setAlignment(Pos.CENTER);

        contenido.getChildren().addAll(botones);
    }

    private void iniciarJuego() {
        ArrayList<String> nombres = new ArrayList<>();
        for (TextField tf : camposNombres) {
            String nombre = tf.getText().trim().isEmpty() ? "Jugador" + (nombres.size() + 1) : tf.getText();
            nombres.add(nombre);
        }

        LogicaDelJuego logica = new LogicaDelJuego(nombres);
        logica.setCantidadJugadores(nombres.size());
        Tablero tablero = new Tablero(logica);

        tablero.getCentroDelTablero().setOnJugarCarta(() -> {
            int turno = logica.turnoJugador();
            JugadorUI jugadorUI = tablero.getJugadorUI(turno);
            Carta carta = jugadorUI.getCartaSeleccionada();

            if (logica.sePuedeAgregarCarta(carta) && carta != null) {
                logica.ponerCarta(carta);
                jugadorUI.getJugador().getMano().getCartas().remove(carta);
                jugadorUI.limpiarSeleccion();
                jugadorUI.actualizarMano();
                if(carta.devolverPoder() ==2 || carta.devolverPoder() ==5){
                    String color = SelectorColor.mostrarSelector();
                    logica.cambiarColor(color);
                    tablero.getCentroDelTablero().actualizarCentro();
                }

                if(carta.devolverPoder()==3){
                    tablero.reverseUI();
                }

                ArrayList<JugadorUI> jugadorUIS=tablero.getJugadoresUI();
                for(JugadorUI jugador:jugadorUIS){
                    jugador.limpiarSeleccion();
                    jugador.actualizarMano();
                }
                tablero.getCentroDelTablero().actualizarCentro();
                logica.turnoJugador();
            }
            for(Jugador jugador:logica.getJugadores()){
                if(logica.darGanador(jugador)){
                    tablero.getCentroDelTablero().darGanador(jugador);
                }
            }
        });

        tablero.getCentroDelTablero().setOnPasarTurno(() -> {
            if (logica.pasarTurno()){
                logica.sumarRonda();
                tablero.getCentroDelTablero().actualizarCentro();
            }
        });

        tablero.getCentroDelTablero().setOnTomarCarta(() -> {
            logica.darCarta();

            JugadorUI jugadorUI = tablero.getJugadorUI(logica.turnoJugador());
            jugadorUI.actualizarMano();

            jugadorUI.limpiarSeleccion();

            tablero.getCentroDelTablero().actualizarCentro();
        });

        Scene escenaTablero = new Scene(tablero, 900, 600);
        stage.setScene(escenaTablero);

    }

}
