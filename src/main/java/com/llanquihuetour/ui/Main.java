package com.llanquihuetour.ui;

import com.llanquihuetour.data.GestorTour;
import com.llanquihuetour.data.GestorTrabajadores;
import com.llanquihuetour.model.Tour;
import com.llanquihuetour.model.Trabajadores;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * Clase principal de la aplicacion LlanquihueTourApp.
 * Carga tours desde el archivo tours.txt mediante GestorTour y trabajadores desde
 * el archivo trabajadores.xlsx mediante GestorTrabajadores.
 * Muestra por consola el listado completo de tours, listados filtrados
 * por tipo, cupos disponibles y precio, el listado de trabajadores
 * y una búsqueda simple de un tour por nombre.
 */

public class Main {

    public static void main(String[] args){

        // Rutas a los archivos de datos, dentro de la carpeta resources de Maven
        Path ruta = Path.of("resources", "tours.txt");
        Path rutaExcel = Path.of("resources", "trabajadores.xlsx");

        GestorTour gestor = new GestorTour();
        GestorTrabajadores gestorTrabajadores = new GestorTrabajadores();

        try {
            ArrayList<Tour> listaDeTours = gestor.cargarTour(ruta);
            ArrayList<Trabajadores> listaDeTrabajadores = gestorTrabajadores.cargarTrabajadores(rutaExcel);

            System.out.println("======= LISTADO DE TOURS ======");
            System.out.println("Tours disponibles: " + listaDeTours.size());

            //Recorrido de la lista
            System.out.println("\n 1.- TODOS LOS TOURS DISPONIBLES");
            for(Tour tour : listaDeTours){
                System.out.println(tour);
            }

            /**
             * Creando Filtros
             * Esto es para imprimir solamente el conjunto de tours que cumplan cierta condicion
             */

            //Este es un filtro para que me muestre los tours que solamente sean de senderismo
            System.out.println("\n 2.- TOURS DE TIPO SENDERISMO");
            boolean hayToursDeSenderismo = false;
            for (Tour tour : listaDeTours){
                if (tour.getTipo().equalsIgnoreCase("senderismo")){
                    System.out.println(tour);
                    hayToursDeSenderismo = true;
                }
            }

            if(!hayToursDeSenderismo){
                System.out.println("No se encontraron Tours de ese tipo.");
            }

            //Este es un filtro para que me muestre tours que contengan 10 o más cupos disponibles
            System.out.println("\n 3.- TOURS CON DISPONIBILIDAD DE 10 CUPOS O MAS");
            boolean hay10CuposOMAS = false;
            for (Tour tour : listaDeTours){
                if (tour.getCupos() >= 10){
                    System.out.println(tour);
                    hay10CuposOMAS = true;
                }
            }

            if(!hay10CuposOMAS){
                System.out.println("No se encontraron Tours con 10 cupos o mas.");
            }

            //Este es un filtro para que me muestre tours que sean de precio $25000 o menos
            System.out.println("\n 4.- TOURS CUYO PRECIO SEA $25000 O MENOS POR PERSONA");
            boolean precioMenorA25000 = false;
            for (Tour tour : listaDeTours){
                if (tour.getPrecio() <= 25000){
                    System.out.println(tour);
                    precioMenorA25000 = true;
                }
            }

            if(!precioMenorA25000){
                System.out.println("No se encontraron Tours cuyo precio sea de $25000 o menos.");
            }

            //Listado de trabajadores cargados desde el Excel
            System.out.println("\n 5.- TRABAJADORES REGISTRADOS (" + listaDeTrabajadores.size() + ")");
            for (Trabajadores t : listaDeTrabajadores) {
                System.out.println(t);
            }


            // Búsqueda simple 1: trabajador por nombre (coincidencia parcial)
            String nombreBuscado = "Paulina";
            System.out.println("\n 6.- BUSQUEDA DE TRABAJADOR POR NOMBRE: " + nombreBuscado);
            boolean encontrado = false;
            for (Trabajadores trabajadores : listaDeTrabajadores) {
                if (trabajadores.getNombre().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    System.out.println(trabajadores);
                    encontrado = true;
                }
            }

            if (!encontrado) {
                System.out.println("No se encontró ningún trabajador con ese nombre.");
            }

            // Búsqueda simple 2: trabajadores que hablan un idioma
            String idiomaBuscado = "Portugues";
            System.out.println("\n 7.- TRABAJADORES QUE HABLAN: " + idiomaBuscado);
            boolean hayIdioma = false;
            for (Trabajadores trabajadores : listaDeTrabajadores) {
                if (trabajadores.getIdioma().toLowerCase().contains(idiomaBuscado.toLowerCase())) {
                    System.out.println(trabajadores);
                    hayIdioma = true;
                }
            }

            if (!hayIdioma) {
                System.out.println("No se encontraron trabajadores que hablen ese idioma.");
            }

        } catch (IOException e){
            System.err.println("No se pudo leer el archivo: " + e.getMessage());
        }

    }
}