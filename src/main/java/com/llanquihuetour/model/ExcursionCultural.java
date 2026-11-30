package com.llanquihuetour.model;

public class ExcursionCultural extends ServicioTuristico{

    private String lugarHistorico;

    public ExcursionCultural(String nombre, String tipo, int precio, int duracion, int cupos, String lugarHistorico) {
        super(nombre, tipo, precio, duracion, cupos);
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public String toString() {
        return super.toString() + " | Lugar Historico: " + lugarHistorico;
    }
}
