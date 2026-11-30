package com.llanquihuetour.data;

import com.llanquihuetour.model.ServicioTuristico;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * Clase encargada de leer los datos de los tours desde un archivo de texto
 * y convertirlos en objetos {@link ServicioTuristico}.
 * Cada línea del archivo debe tener el formato:
 * nombre;tipo;precio;duracion;cupos
 */

public class GestorTour {

    public ArrayList<ServicioTuristico> cargarTour(Path rutaArchivo) throws IOException {

        ArrayList<ServicioTuristico> listaDeTours = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {
            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                // Se ignoran las líneas vacías
                if (linea.isBlank()) {
                    continue;
                }

                //conserva campos vacíos al final de la línea
                String[] campos = linea.split(";", -1);
                if (campos.length != 5) {
                    System.err.println("Se omite la línea " + numeroLinea + ": debe tener 5 campos");
                    continue;
                }

                try {
                    String nombre = campos[0].trim();
                    String tipo = campos[1].trim();
                    int precio = Integer.parseInt(campos[2].trim());
                    int duracion = Integer.parseInt(campos[3].trim());
                    int cupos = Integer.parseInt(campos[4].trim());

                    ServicioTuristico tour = new ServicioTuristico(nombre, tipo, precio, duracion, cupos);
                    listaDeTours.add(tour);
                } catch (IllegalArgumentException e) {
                    System.err.println("Se omite la línea " + numeroLinea + ": " + e.getMessage());
                }
            }
        }

        return listaDeTours;
    }
}