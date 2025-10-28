package com.example.juegodeuno;

import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

/**
 * Representación visual de una carta del juego UNO.
 * Muestra la imagen si está disponible en recursos, o un diseño de color/valor.
 */
public class CartaUI extends StackPane {

    private final Carta carta;
    private final ImageView imagenCarta;
    private final Rectangle fondo;
    private final Label lblValor;

    public CartaUI(Carta carta) {
        this.carta = carta;
        this.setAlignment(Pos.CENTER);

        double width = 80;
        double height = 120;

        Image image = cargarImagenDesdeRecursos(carta.getUrl(), width, height);

        if (image != null) {
            // Si se encontró la imagen
            imagenCarta = new ImageView(image);
            fondo = null;
            lblValor = null;
            this.getChildren().add(imagenCarta);
        } else {
            // Si no hay imagen, dibuja una carta de color con texto
            imagenCarta = null;
            fondo = new Rectangle(width, height);
            fondo.setArcWidth(15);
            fondo.setArcHeight(15);
            fondo.setStroke(Color.BLACK);
            fondo.setStrokeWidth(2);
            fondo.setFill(colorToPaint(carta.getColor()));

            lblValor = new Label(String.valueOf(carta.getValor()));
            lblValor.setFont(new Font("Arial Black", 24));
            lblValor.setTextFill(Color.WHITE);

            this.getChildren().addAll(fondo, lblValor);
        }

        // Estilo visual
        this.setCursor(Cursor.HAND);
        this.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 6, 0, 2, 2);");
    }

    private Image cargarImagenDesdeRecursos(String url, double width, double height) {
        try {
            if (url == null || url.isEmpty()) return null;

            Image image;

            // Si la URL contiene "CartasUno", asumimos que está en resources
            if (url.contains("CartasUno")) {
                // Usa getResource (funciona al ejecutar desde .jar o IDE)
                var recurso = getClass().getResource("/" + url.replace("\\", "/"));
                if (recurso != null)
                    image = new Image(recurso.toExternalForm(), width, height, true, true);
                else
                    image = null;
            } else {
                // Intenta crear imagen directamente desde la URL externa
                image = new Image(url, width, height, true, true);
            }

            return image.isError() ? null : image;

        } catch (Exception e) {
            System.out.println("⚠️ No se pudo cargar imagen: " + url + " → " + e.getMessage());
            return null;
        }
    }

    /** Devuelve el color visual según el texto del color. */
    private Color colorToPaint(String color) {
        return switch (color.toLowerCase()) {
            case "rojo", "red" -> Color.CRIMSON;
            case "azul", "blue" -> Color.DODGERBLUE;
            case "verde", "green" -> Color.LIMEGREEN;
            case "amarillo", "yellow" -> Color.GOLD;
            default -> Color.DARKGRAY;
        };
    }

    public Carta getCarta() {
        return carta;
    }

    /** Resalta la carta (por ejemplo, al seleccionarla). */
    public void resaltar(boolean activo) {
        if (fondo != null) {
            fondo.setStroke(activo ? Color.GOLD : Color.BLACK);
            fondo.setStrokeWidth(activo ? 4 : 2);
        } else if (imagenCarta != null) {
            imagenCarta.setOpacity(activo ? 0.8 : 1.0);
        }
    }
}
