package com.example.juegodeuno;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {


    @Override
    public void start(Stage stage) {
        Controlador config = new Controlador(stage);
        Scene scene = new Scene(config, 400, 350);
        stage.setScene(scene);
        stage.setTitle("UNO - Configuración de juego");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
