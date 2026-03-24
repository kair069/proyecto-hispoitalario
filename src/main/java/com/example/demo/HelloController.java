package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class HelloController {

    @FXML
    private TextField nombreTextField;

    @FXML
    private TextField edadTextField;

    @FXML
    private TextField dniTextField;

    @FXML
    private TextField telefonoTextField;

    @FXML
    private TextField diagnosticoTextField;

    @FXML
    private Label resultadoLabel;

    @FXML
    private TextArea listaPacientesArea;

    @FXML
    protected void onRegistrarClick() {
        String nombre = nombreTextField.getText().trim();
        String edad = edadTextField.getText().trim();
        String dni = dniTextField.getText().trim();
        String telefono = telefonoTextField.getText().trim();
        String diagnostico = diagnosticoTextField.getText().trim();

        // Validar campos vacíos
        if (nombre.isEmpty() || edad.isEmpty() || dni.isEmpty() ||
                telefono.isEmpty() || diagnostico.isEmpty()) {
            resultadoLabel.setText("❌ ERROR: Todos los campos son obligatorios");
            resultadoLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // Validar edad
        int edadNum;
        try {
            edadNum = Integer.parseInt(edad);
            if (edadNum < 0 || edadNum > 120) {
                resultadoLabel.setText("❌ ERROR: Edad inválida");
                resultadoLabel.setStyle("-fx-text-fill: red;");
                return;
            }
        } catch (NumberFormatException e) {
            resultadoLabel.setText("❌ ERROR: La edad debe ser un número");
            resultadoLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // Guardar en MySQL
        try (Connection conn = DatabaseConnection.getConnection()) {
            String query = "INSERT INTO pacientes (nombre_completo, edad, dni, telefono, diagnostico) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, nombre);
            stmt.setInt(2, edadNum);
            stmt.setString(3, dni);
            stmt.setString(4, telefono);
            stmt.setString(5, diagnostico);

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas > 0) {
                resultadoLabel.setText("✅ Paciente registrado exitosamente en la base de datos");
                resultadoLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");

                limpiarCampos();
                cargarPacientes();
            }

        } catch (Exception e) {
            resultadoLabel.setText("❌ ERROR: " + e.getMessage());
            resultadoLabel.setStyle("-fx-text-fill: red;");
            e.printStackTrace();
        }
    }

    @FXML
    protected void onLimpiarClick() {
        limpiarCampos();
        resultadoLabel.setText("");
    }

    private void limpiarCampos() {
        nombreTextField.clear();
        edadTextField.clear();
        dniTextField.clear();
        telefonoTextField.clear();
        diagnosticoTextField.clear();
        nombreTextField.requestFocus();
    }

    private void cargarPacientes() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String query = "SELECT * FROM pacientes ORDER BY fecha_registro DESC";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            StringBuilder lista = new StringBuilder();
            int contador = 0;

            while (rs.next()) {
                contador++;
                lista.append(String.format(
                        "Paciente #%d:\n" +
                                "  Nombre: %s\n" +
                                "  Edad: %d años\n" +
                                "  DNI: %s\n" +
                                "  Teléfono: %s\n" +
                                "  Diagnóstico: %s\n" +
                                "  Fecha: %s\n" +
                                "------------------------\n",
                        contador,
                        rs.getString("nombre_completo"),
                        rs.getInt("edad"),
                        rs.getString("dni"),
                        rs.getString("telefono"),
                        rs.getString("diagnostico"),
                        rs.getTimestamp("fecha_registro")
                ));
            }

            listaPacientesArea.setText(lista.toString());

        } catch (Exception e) {
            listaPacientesArea.setText("Error al cargar pacientes: " + e.getMessage());
        }
    }

    @FXML
    public void initialize() {
        // Cargar pacientes al abrir la ventana
        cargarPacientes();
    }
}