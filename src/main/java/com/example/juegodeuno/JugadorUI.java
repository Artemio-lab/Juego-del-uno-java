package com.example.juegodeuno;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;

public class JugadorUI extends VBox {

    private Jugador jugador;
    private Label lblNombre;
    private HBox contenedorMano;
    private Carta cartaSeleccionada;

    public JugadorUI(Jugador jugador) {
        this.jugador = jugador;
        inicializarUI();
    }

    private void inicializarUI() {
        lblNombre = new Label(jugador.getNombre());
        lblNombre.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: white;");

        contenedorMano = new HBox(8);
        contenedorMano.setAlignment(Pos.CENTER);
        contenedorMano.setPadding(new Insets(10));

        actualizarMano();

        this.setSpacing(10);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(10));
        this.setStyle("-fx-border-color: black; -fx-background-color: #2E8B57; -fx-border-radius: 10;");

        this.getChildren().addAll(lblNombre, contenedorMano);
    }

    public void actualizarMano() {
        contenedorMano.getChildren().clear();

        if (jugador.getMano() != null) {
            for (Carta carta : jugador.getMano().getCartas()) {
                try {
                    Image img = new Image(getClass().getResourceAsStream("/CartasUno/" + carta.getUrl()));
                    ImageView imgView = new ImageView(img);
                    imgView.setFitWidth(70);
                    imgView.setFitHeight(110);
                    imgView.setPreserveRatio(true);

                    imgView.setOnMouseClicked(e -> {
                        cartaSeleccionada = carta;
                        System.out.println("Carta seleccionada: " + carta);

                        // Efecto visual de selección
                        contenedorMano.getChildren().forEach(n -> n.setEffect(null));
                        DropShadow glow = new DropShadow(20, Color.YELLOW);
                        imgView.setEffect(glow);
                    });

                    contenedorMano.getChildren().add(imgView);
                } catch (Exception e) {
                    System.err.println("No se pudo cargar la imagen de la carta: " + carta.getUrl());
                }
            }
        }
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Carta getCartaSeleccionada() {
        return cartaSeleccionada;
    }

    public void limpiarSeleccion() {
        cartaSeleccionada = null;
        contenedorMano.getChildren().forEach(n -> n.setEffect(null));
    }
}
