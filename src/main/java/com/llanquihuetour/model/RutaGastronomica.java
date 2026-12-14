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


    //TO STRING
    /**
     * Imprime un encabezado con su tipo, llama a super.mostrarInformacion() para reutilizar
     * los datos comunes y agrega su atributo propio (número de paradas)
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("--- Ruta Gastronómica ---");
        super.mostrarInformacion();
        System.out.println("Número de paradas: " + numeroDeParadas);
    }

    //MOSTRAR RESUMEN (contrato de la interfaz Registrable)
    @Override
    public void mostrarResumen() {
        System.out.println("[Ruta Gastronómica] " + getNombre() + " | " + numeroDeParadas + " paradas | $" + getPrecio() + " por persona");
    }

        @Override
        public String toString () {
            return super.toString() + " | paradas: " + numeroDeParadas;
        }
    }
