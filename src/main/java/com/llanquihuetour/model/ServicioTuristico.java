package com.llanquihuetour.model;

public class ServicioTuristico implements Registrable {

    /**
     * Clase donde se almacenan los atributos de ServicioTuristico y dentro de los setters y getters se realizan
     * excepciones para validar datos correctamente
     */

    //ATRIBUTOS CLASE
    private String nombre;
    private String tipo;
    private int precio;
    private int duracionHoras;
    private int cupos;

    //CONSTRUCTOR CLASE
    public ServicioTuristico(String nombre, String tipo, int precio, int duracion, int cupos){
        setNombre(nombre);            //nombre completo de la actividad
        setTipo(tipo);                 //puede ser senderismo, gastromico, acuatico, etc.
        setPrecio(precio);      //precio en $ por persona
        setDuracionHoras(duracion);         //duracion de la actividad en horas
        setCupos(cupos);               //cupos por activdad
    }

    //GETTERS Y SETTERS
    public String getNombre () {
        return nombre;
    }

    public void setNombre (String nombre){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre del ServicioTuristico no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }

    public String getTipo () {
        return tipo;
    }

    public void setTipo (String tipo){
        this.tipo = tipo;
    }

    public int getPrecio () {
        return precio;
    }

    public void setPrecio ( int precio){
        if(precio <= 0 ){
            throw  new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        this.precio = precio;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras){
        if(duracionHoras <= 0 ) {
            throw new IllegalArgumentException("La duración del tour no puede ser 0 o negativo");
        }
        this.duracionHoras = duracionHoras;
    }

    public int getCupos () {
        return cupos;
    }

    public void setCupos ( int cupos){
        this.cupos = cupos;
    }


    //MOSTRAR INFORMACION
    /**
     * Muestra por consola los datos comunes a todos los servicios turísticos.
     * Las subclases lo sobrescriben con @Override y llaman a super.mostrarInformacion()
     * para agregar sus datos específicos.
     */
    public void mostrarInformacion() {
        System.out.println("Servicio: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Precio: $" + precio + " por persona");
        System.out.println("Duración: " + duracionHoras + " horas");
        System.out.println("Cupos: " + cupos);
    }

    //TO STRING

    //MOSTRAR RESUMEN (contrato de la interfaz Registrable)
    @Override
    public void mostrarResumen() {
        System.out.println("[Servicio Turístico] " + nombre + " | " + tipo + " | $" + precio + " por persona");
    }

    @Override
    public String toString () {
        return nombre + " | " + tipo + " | $" + precio + " por persona | " + duracionHoras + " horas | cupos: " + cupos;
    }

}


