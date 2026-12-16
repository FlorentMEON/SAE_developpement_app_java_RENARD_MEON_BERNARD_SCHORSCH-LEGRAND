module com.example.sae_java {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.jshell;
    requires javafx.swing;


    opens com.example.sae_java to javafx.fxml;
    exports com.example.sae_java;
}