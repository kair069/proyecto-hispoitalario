package com.example.demo;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML
    private TextField usuarioField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label mensajeLabel;

    @FXML
    protected void onLoginClick() {
        String usuario = usuarioField.getText().trim();
        String password = passwordField.getText().trim();

        // Validar campos vacíos
        if (usuario.isEmpty() || password.isEmpty()) {
            mensajeLabel.setText("❌ Complete todos los campos");
            return;
        }

        // Verificar en base de datos
        try (Connection conn = DatabaseConnection.getConnection()) {
            String query = "SELECT nombre_completo FROM usuarios WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, usuario);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String nombreCompleto = rs.getString("nombre_completo");

                // Login exitoso - Ir al menú
                abrirMenu(nombreCompleto);

            } else {
                mensajeLabel.setText("❌ Usuario o contraseña incorrectos");
            }

        } catch (Exception e) {
            mensajeLabel.setText("❌ Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void abrirMenu(String nombreUsuario) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("menu-view.fxml"));
            Scene scene = new Scene(loader.load(), 800, 600);

            // Pasar el nombre del usuario al menú
            MenuController menuController = loader.getController();
            menuController.setUsuario(nombreUsuario);

            // Obtener el Stage actual y cambiar la escena
            Stage stage = (Stage) usuarioField.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Menú Principal - Hospital");

        } catch (Exception e) {
            e.printStackTrace();
            mensajeLabel.setText("❌ Error al cargar el menú");
        }
    }
}