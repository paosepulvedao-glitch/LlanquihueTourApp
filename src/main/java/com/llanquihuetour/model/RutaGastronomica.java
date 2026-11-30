package com.llanquihuetour.model;

public class RutaGastronomica extends ServicioTuristico {

    private int numeroDeParadas;

    public RutaGastronomica(String nombre, String tipo, int precio, int duracion, int cupos, int numeroDeParadas) {
        super(nombre, tipo, precio, duracion, cupos);
        setNumeroDeParadas(numeroDeParadas);
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        if (numeroDeParadas <= 0) {
            throw new IllegalArgumentException("El numero de paradas del tour no puede ser 0 o negativo");
        }
        this.numeroDeParadas = numeroDeParadas;
    }

        @Override
        public String toString () {
            return super.toString() + " | paradas: " + numeroDeParadas;
        }
    }
