package com.example.juegodeuno;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class SelectorColor {

    public static String mostrarSelector() {
        final String[] colorElegido = {null};

        // Ventana modal
        Stage ventana = new Stage();
        ventana.initModality(Modality.APPLICATION_MODAL);
        ventana.setTitle("Elegir color");

        Text texto = new Text("Elige un color:");

        Button rojo = new Button("Rojo");
        Button azul = new Button("Azul");
        Button verde = new Button("Verde");
        Button amarillo = new Button("Amarillo");

        rojo.setOnAction(e -> {
            colorElegido[0] = "rojo";
            ventana.close();
        });
        azul.setOnAction(e -> {
            colorElegido[0] = "azul";
            ventana.close();
        });
        verde.setOnAction(e -> {
            colorElegido[0] = "verde";
            ventana.close();
        });
        amarillo.setOnAction(e -> {
            colorElegido[0] = "amarilla";
            ventana.close();
        });

        HBox botones = new HBox(10, rojo, azul, verde, amarillo);
        botones.setAlignment(Pos.CENTER);
        VBox layout = new VBox(15, texto, botones);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 20;");

        Scene escena = new Scene(layout, 300, 150);
        ventana.setScene(escena);
        ventana.showAndWait();

        return colorElegido[0]; // Devuelve el color elegido como String
    }
}

