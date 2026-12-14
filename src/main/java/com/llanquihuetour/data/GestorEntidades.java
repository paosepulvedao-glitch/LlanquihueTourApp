package com.llanquihuetour.data;

import com.llanquihuetour.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que guarda en una sola colección objetos de distintas clases
 * que implementan la interfaz Registrable (servicios turísticos, trabajadores y reservas).
 * Se recorre la lista usando Registrable y con instanceof, se identifica
 * el tipo real de cada objeto para aplicar lógica.
 */
public class GestorEntidades {

    //ATRIBUTO CLASE
    private List<Registrable> entidades = new ArrayList<>();

    /**
     * Carga la colección con objetos de distintas clases creados manualmente.
     * Todos se guardan como Registrable, aunque cada uno sea de una clase diferente.
     */
    public void cargarEntidades() {

        // Servicios turísticos
        RutaGastronomica ruta = new RutaGastronomica("Ruta Cerveza Artesanal", "gastronomico", 60000, 6, 8, 4);
        PaseoLacustre paseo = new PaseoLacustre("Lago Todos los Santos", "lacustre", 65000, 12, 10, "Bote");
        ExcursionCultural excursion = new ExcursionCultural("Paseo Volcan Osorno", "excursion", 45000, 12, 8, "Volcan Osorno");
        ServicioTuristico kayak = new ServicioTuristico("Kayak Laguna La Poza", "acuatico", 32000, 6, 8);

        // Trabajadores
        Trabajadores guia = new Trabajadores("Claudio Johano", "Portugues, Español", "Guia Turistico(a)", 39, 720000);
        Trabajadores recepcionista = new Trabajadores("Paulina Romero", "Español", "Recepcionista", 45, 600000);

        // Reservas
        Reserva reserva1 = new Reserva("Camila Soto", 3, ruta);
        Reserva reserva2 = new Reserva("Pedro Rojas", 2, paseo);

        entidades.add(ruta);
        entidades.add(paseo);
        entidades.add(excursion);
        entidades.add(kayak);
        entidades.add(guia);
        entidades.add(recepcionista);
        entidades.add(reserva1);
        entidades.add(reserva2);
    }

    /**
     * Recorre la colección con un for-each. Cada objeto ejecuta su propia versión de mostrarResumen()
     * y luego, con instanceof, se identifica su tipo real y se muestra en pantalla.
     */
    public void recorrerEntidades() {
        for (Registrable r : entidades) {
            r.mostrarResumen();

            // Se identifica el tipo real del objeto
            if (r instanceof RutaGastronomica) {
                System.out.println("→ Tipo: Ruta gastronómica");
            } else if (r instanceof PaseoLacustre) {
                System.out.println("→ Tipo: Paseo lacustre");
            } else if (r instanceof ExcursionCultural) {
                System.out.println("→ Tipo: Excursión cultural");
            } else if (r instanceof ServicioTuristico) {
                System.out.println("→ Tipo: Servicio turístico general");
            } else if (r instanceof Trabajadores) {
                System.out.println("→ Tipo: Trabajador");
            } else if (r instanceof Reserva) {
                System.out.println("→ Tipo: Reserva");
            }

            System.out.println();
        }
    }

    public List<Registrable> getEntidades() {
        return entidades;
    }

}