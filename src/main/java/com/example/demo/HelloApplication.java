package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Iniciar con la ventana de Login
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 600);
        stage.setTitle("Login - Sistema Hospitalario");
        stage.setScene(scene);
        stage.show();

        // Probar conexión a la base de datos
        DatabaseConnection.testConnection();
    }

    public static void main(String[] args) {
        launch();
    }
}
