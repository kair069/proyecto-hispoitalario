package com.example.demo;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    private Label usuarioLabel;

    private String nombreUsuario;

    public void setUsuario(String nombre) {
        this.nombreUsuario = nombre;
        usuarioLabel.setText("👤 " + nombre);
    }

    @FXML
    protected void onRegistroPacientes() {
        abrirVentana("hello-view.fxml", "Registro de Pacientes");
    }

    @FXML
    protected void onConsultarPacientes() {
        mostrarAlerta("Consultar Pacientes", "Funcionalidad en desarrollo");
    }

    @FXML
    protected void onReportes() {
        mostrarAlerta("Reportes", "Funcionalidad en desarrollo");
    }

    @FXML
    protected void onConfiguracion() {
        mostrarAlerta("Configuración", "Funcionalidad en desarrollo");
    }

    @FXML
    protected void onCerrarSesion() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("login-view.fxml"));
            Scene scene = new Scene(loader.load(), 500, 600);

            Stage stage = (Stage) usuarioLabel.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Login - Sistema Hospitalario");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirVentana(String fxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Scene scene = new Scene(loader.load(), 800, 600);

            Stage stage = (Stage) usuarioLabel.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle(titulo);

        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta("Error", "No se pudo cargar la ventana");
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}