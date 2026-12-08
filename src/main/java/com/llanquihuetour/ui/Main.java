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


        // Se carga la colección polimórfica con objetos de las tres subclases
        gestor.cargarServicios();

        /**
         * Recorrido: un for-each sobre gestor.getServicios() usa una variable de tipo ServicioTuristico
         * y llama a servicio.mostrarInformacion().
         */
        for (ServicioTuristico servicio : gestor.getServicios()) {
            servicio.mostrarInformacion();
            System.out.println();
        }
    }
}