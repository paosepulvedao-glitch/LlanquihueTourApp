package com.llanquihuetour.ui;

import com.llanquihuetour.data.GestorServicios;
import com.llanquihuetour.model.ServicioTuristico;


/**
 *Esta es la clase main donde se llama a GestorServicios
 * muestra toda la informacion recopilada de las clases
 */

public class Main {

    public static void main(String[] args) {

        GestorServicios gestor = new GestorServicios();

        gestor.ejecutarConsultas();

        System.out.println("\n");
        System.out.println(" EJEMPLOS DE LAS SUBCLASES ");

        // Paso 3: mostrar los objetos de las subclases con su toString()

        for (ServicioTuristico servicio : gestor.crearServicios()) {
            System.out.println(servicio);
        }

    }
}