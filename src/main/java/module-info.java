module org.example.ejercicio1_archivos {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.ejercicio1_archivos to javafx.fxml;
    exports org.example.ejercicio1_archivos;
}