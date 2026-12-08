package com.llanquihuetour.model;

public class ExcursionCultural extends ServicioTuristico{

    private String lugarHistorico;

    public ExcursionCultural(String nombre, String tipo, int precio, int duracion, int cupos, String lugarHistorico) {
        super(nombre, tipo, precio, duracion, cupos);
        this.lugarHistorico = lugarHistorico;
    }


    //TO STRING
    /**
     * Imprime un encabezado con su tipo, llama a super.mostrarInformacion() para reutilizar
     * los datos comunes y agrega su atributo propio (lugar histórico)
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("--- Excursión Cultural ---");
        super.mostrarInformacion();
        System.out.println("Lugar histórico: " + lugarHistorico);
    }

    @Override
    public String toString() {
        return super.toString() + " | Lugar Historico: " + lugarHistorico;
    }
}
