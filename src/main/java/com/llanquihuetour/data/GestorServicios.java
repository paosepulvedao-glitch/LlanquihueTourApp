package com.llanquihuetour.data;

import com.llanquihuetour.model.*;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class GestorServicios {


    private List<ServicioTuristico> servicios = new ArrayList<>();


    public void ejecutarConsultas() {

        // Rutas a los archivos de datos, dentro de la carpeta resources de Maven
        Path ruta = Path.of("resources", "tours.txt");
        Path rutaExcel = Path.of("resources", "trabajadores.xlsx");

        GestorTour gestor = new GestorTour();
        GestorTrabajadores gestorTrabajadores = new GestorTrabajadores();

        try {
            ArrayList<ServicioTuristico> listaDeTours = gestor.cargarTour(ruta);
            ArrayList<Trabajadores> listaDeTrabajadores = gestorTrabajadores.cargarTrabajadores(rutaExcel);

            System.out.println("======= LISTADO DE TOURS ======");
            System.out.println("Tours disponibles: " + listaDeTours.size());

            //Recorrido de la lista
            System.out.println("\n 1.- TODOS LOS TOURS DISPONIBLES");
            for(ServicioTuristico tour : listaDeTours){
                System.out.println(tour);
            }

            /**
             * Creando Filtros
             * Esto es para imprimir solamente el conjunto de tours que cumplan cierta condicion
             */

            //Este es un filtro para que me muestre los tours que solamente sean de senderismo
            System.out.println("\n 2.- TOURS DE TIPO SENDERISMO");
            boolean hayToursDeSenderismo = false;
            for (ServicioTuristico tour : listaDeTours){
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
            for (ServicioTuristico tour : listaDeTours){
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
            for (ServicioTuristico tour : listaDeTours){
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

        try {
            ArrayList<ServicioTuristico> listaDeTours = gestor.cargarTour(ruta);

            // Reservas de ejemplo (composición: cada Reserva contiene un ServicioTuristico)
            ArrayList<Reserva> listaDeReservas = new ArrayList<>();
            try {
                listaDeReservas.add(new Reserva("Camila Soto", 3, listaDeTours.get(6)));
                listaDeReservas.add(new Reserva("Pedro Rojas", 2, listaDeTours.get(7)));
            } catch (IllegalArgumentException e) {
                System.err.println("No se pudo crear la reserva: " + e.getMessage());
            }

            System.out.println("\n 8.- RESERVAS REGISTRADAS (" + listaDeReservas.size() + ")");
            for (Reserva r : listaDeReservas) {
                System.out.println(r);
            }

        } catch (IOException e) {
            System.err.println("No se pudo leer el archivo: " + e.getMessage());
        }
    }


    /**
     *Aqui van 2 ejemplos de cada subclase
     * Se utilizan los atributos de super(ServicioTuristico) + los atributos de cada subclase
     */
    public ServicioTuristico[] crearServicios() {
        RutaGastronomica rutagastronomica1 = new RutaGastronomica("Ruta Cerveza Artesanal", "gastronomico", 60000, 6, 8, 4);
        RutaGastronomica rutagastronomica2 = new RutaGastronomica("Sabores del Lago", "gastronomico", 74000, 8, 12, 5);
        PaseoLacustre paseolacustre1 = new PaseoLacustre("Lago todos los Santos", "lacustre", 65000, 12, 10, "Bote");
        PaseoLacustre paseolacustre2 = new PaseoLacustre("Vuelta al Lago Llanquihue", "lacustre", 35000, 8, 16, "Barco mediano");
        ExcursionCultural excursioncultural1 = new ExcursionCultural("Paseo Volcan Osorno", "excursion", 45000, 12, 8, "Volcan Osorno");
        ExcursionCultural excursioncultural2 = new ExcursionCultural("Historia de Llanquihue", "excursion", 20000, 3, 15, "Museo Llanquihue");

        return new ServicioTuristico[] { rutagastronomica1, rutagastronomica2, paseolacustre1, paseolacustre2, excursioncultural1, excursioncultural2};
    }


    /**
     * Carga la colección polimórfica con 2 objetos de las tres subclases.
     * Todos se guardan como ServicioTuristico, aunque cada uno sea una subclase distinta.
     */
    public void cargarServicios() {
        servicios.add(new RutaGastronomica("Ruta Cerveza Artesanal", "gastronomico", 60000, 6, 8, 4));
        servicios.add(new RutaGastronomica("Sabores del Lago", "gastronomico", 74000, 8, 12, 5));
        servicios.add(new PaseoLacustre("Lago Todos los Santos", "lacustre", 65000, 12, 10, "Bote"));
        servicios.add(new PaseoLacustre("Vuelta al Lago Llanquihue", "lacustre", 35000, 8, 16, "Barco mediano"));
        servicios.add(new ExcursionCultural("Paseo Volcan Osorno", "excursion", 45000, 12, 8, "Volcan Osorno"));
        servicios.add(new ExcursionCultural("Historia de Llanquihue", "excursion", 20000, 3, 15, "Museo Llanquihue"));
    }

    public List<ServicioTuristico> getServicios() {
        return servicios;
    }

}
