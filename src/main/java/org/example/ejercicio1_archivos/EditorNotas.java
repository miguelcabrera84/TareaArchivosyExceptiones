package org.example.ejercicio1_archivos;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class EditorNotas {
    private final File nombreArchivo;

    public EditorNotas(String nombreArchivo) {
        this.nombreArchivo = new File(nombreArchivo);
    }

    public String cargar() {
        if (!this.nombreArchivo.exists()) {
            return "El archivo no existe todavía.";
        }

        StringBuilder contenido = new StringBuilder();
        try (FileReader reader = new FileReader(this.nombreArchivo)) {
            int caracter;
            while ((caracter = reader.read()) != -1) {
                contenido.append((char) caracter);
            }
        } catch (IOException e) {
            return "Error al leer el archivo: " + e.getMessage();
        }
        return contenido.toString();
    }

    public void guardar(String texto) {
        try (FileWriter writer = new FileWriter(this.nombreArchivo)) {
            writer.write(texto);
            System.out.println("Archivo guardado con éxito.");
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }

    public void agregar(String texto) {
        try (FileWriter writer = new FileWriter(this.nombreArchivo, true)) {
            writer.write("\n" + texto);
            System.out.println("Texto agregado con éxito.");
        } catch (IOException e) {
            System.err.println("Error al añadir texto: " + e.getMessage());
        }
    }

    public void editar(String nuevoTexto) {
        guardar(nuevoTexto);
        System.out.println("Contenido editado.");
    }
}