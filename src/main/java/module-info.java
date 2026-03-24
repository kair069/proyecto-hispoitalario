module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;
    requires java.sql;        // 👈 agrega esta línea

    opens com.example.demo to javafx.fxml;
    exports com.example.demo;
}