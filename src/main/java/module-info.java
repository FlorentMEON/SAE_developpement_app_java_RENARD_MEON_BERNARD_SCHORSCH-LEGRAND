module com.example.sae_java {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sae_java to javafx.fxml;
    exports com.example.sae_java;
}