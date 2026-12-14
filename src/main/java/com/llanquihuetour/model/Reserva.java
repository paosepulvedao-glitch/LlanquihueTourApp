package com.llanquihuetour.model;

public class Reserva implements Registrable {

    //ATRIBUTOS CLASE
    private String nombreCliente;
    private int cantidadPersonas;
    private ServicioTuristico tour;

    //CONSTRUCTOR CLASE
    public Reserva(String nombreCliente, int cantidadPersonas, ServicioTuristico tour) {
        this.nombreCliente = nombreCliente;
        this.tour = tour;
        this.cantidadPersonas = cantidadPersonas;
    }

    //GETTERS Y SETTERS
    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.isBlank()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío");
        }
        this.nombreCliente = nombreCliente.trim();
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        if (cantidadPersonas <= 0) {
            throw new IllegalArgumentException("La cantidad de personas debe ser mayor a 0");
        }
        if (cantidadPersonas > tour.getCupos()) {
            throw new IllegalArgumentException("No hay cupos suficientes en el tour " + tour.getNombre());
        }
        this.cantidadPersonas = cantidadPersonas;
    }

    public ServicioTuristico getTour() {
        return tour;
    }

    public void setTour(ServicioTuristico tour) {
        if (tour == null) {
            throw new IllegalArgumentException("La reserva debe tener un tour asociado");
        }
        this.tour = tour;
    }


    public int calcularTotal() {
        return tour.getPrecio() * cantidadPersonas;
    }



    //TO STRING

    //MOSTRAR RESUMEN (contrato de la interfaz Registrable)
    @Override
    public void mostrarResumen() {
        System.out.println("[Reserva] " + nombreCliente + " | " + cantidadPersonas + " personas | " + tour.getNombre() + " | total: $" + calcularTotal());
    }

    @Override
    public String toString() {
        return nombreCliente + " | " + cantidadPersonas + " personas | " + tour.getNombre() + " | Duracion: " + tour.getDuracionHoras() + " horas"
                + " | total: $" + calcularTotal();
    }
}
