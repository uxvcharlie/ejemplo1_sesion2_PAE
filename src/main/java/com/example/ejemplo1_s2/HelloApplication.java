package com.example.ejemplo1_s2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        VBox root = new VBox();


        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Ejemplo 1 - Sesion 2");
        stage.show();
    }
}
