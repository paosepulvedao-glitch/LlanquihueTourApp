package com.llanquihuetour.model;

public class PaseoLacustre extends ServicioTuristico{

    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, String tipo, int precio, int duracion, int cupos, String tipoEmbarcacion) {
        super(nombre, tipo, precio, duracion, cupos);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo de Embarcacion: " + tipoEmbarcacion;
    }
}
