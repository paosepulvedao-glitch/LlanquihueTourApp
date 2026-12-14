package com.llanquihuetour.model;

public class PaseoLacustre extends ServicioTuristico{

    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, String tipo, int precio, int duracion, int cupos, String tipoEmbarcacion) {
        super(nombre, tipo, precio, duracion, cupos);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    //TO STRING
    /**
     * Imprime un encabezado con su tipo, llama a super.mostrarInformacion() para reutilizar
     * los datos comunes y agrega su atributo propio (tipo de embarcación)
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("--- Paseo Lacustre ---");
        super.mostrarInformacion();
        System.out.println("Tipo de embarcación: " + tipoEmbarcacion);
    }

    //MOSTRAR RESUMEN (contrato de la interfaz Registrable)
    @Override
    public void mostrarResumen() {
        System.out.println("[Paseo Lacustre] " + getNombre() + " | embarcación: " + tipoEmbarcacion + " | $" + getPrecio() + " por persona");
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo de Embarcacion: " + tipoEmbarcacion;
    }
}
