package org.example.ejercicio1_archivos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class HelloApplication extends Application {

    private TextArea areaTexto;
    private EditorNotas editor;

    @Override
    public void start(Stage stage) {
        areaTexto = new TextArea();
        areaTexto.setPromptText("Escribe tus notas aquí...");
        areaTexto.setWrapText(true);

        Button abrir = new Button("Abrir");
        Button guardar = new Button("Guardar");
        Button agregar = new Button("Agregar");
        Button editar = new Button("Editar");

        abrir.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos TXT", "*.txt"));
            File archivo = chooser.showOpenDialog(stage);

            if (archivo != null) {
                editor = new EditorNotas(archivo.getAbsolutePath());
                areaTexto.setText(editor.cargar());
            }
        });

        guardar.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos TXT", "*.txt"));
            File archivo = chooser.showSaveDialog(stage);

            if (archivo != null) {
                editor = new EditorNotas(archivo.getAbsolutePath());
                editor.guardar(areaTexto.getText());
            }
        });

        agregar.setOnAction(e -> {
            if (editor != null) {
                editor.agregar(areaTexto.getText());
            }
        });

        editar.setOnAction(e -> {
            if (editor != null) {
                editor.editar(areaTexto.getText());
            }
        });

        HBox barraBotones = new HBox(10);
        barraBotones.getChildren().addAll(abrir, guardar, agregar, editar);
        barraBotones.setPadding(new Insets(0, 0, 10, 0));

        VBox contenedorPrincipal = new VBox();
        contenedorPrincipal.setPadding(new Insets(15));
        contenedorPrincipal.getChildren().addAll(barraBotones, areaTexto);
        VBox.setVgrow(areaTexto, javafx.scene.layout.Priority.ALWAYS);

        Scene scene = new Scene(contenedorPrincipal, 600, 400);
        stage.setTitle("Editor de Notas - Práctica");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
