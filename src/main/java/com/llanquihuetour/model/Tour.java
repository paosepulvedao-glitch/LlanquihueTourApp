package com.llanquihuetour.model;

public class Tour {

    /**
     * Clase donde se almacenan los atributos de Tour y dentro de los setters y getters se realizan
     * excepciones para validar datos correctamente
     */

    //ATRIBUTOS CLASE
    private String nombre;
    private String tipo;
    private int precio;
    private int duracion;
    private int cupos;

    //CONSTRUCTOR CLASE
    public Tour(String nombre, String tipo, int precio, int duracion, int cupos){
        this.nombre = nombre;             //nombre completo de la actividad
        this.tipo = tipo;                 //puede ser senderismo, gastromico, acuatico, etc.
        this.precio = precio;             //precio en $ por persona
        this.duracion = duracion;         //duracion de la actividad en horas
        this.cupos = cupos;               //cupos por activdad
    }

    //GETTERS Y SETTERS
    public String getNombre () {
        return nombre;
    }

    public void setNombre (String nombre){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre del Tour no puede estar vacío");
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

    public int getDuracion () {
        return duracion;
    }

    public void setDuracion ( int duracion){
        if(duracion <= 0 ) {
            throw new IllegalArgumentException("La duración del tour no puede ser 0 o negativo");
        }
        this.duracion = duracion;
    }

    public int getCupos () {
        return cupos;
    }

    public void setCupos ( int cupos){
        this.cupos = cupos;
    }


    //TO STRING
    @Override
    public String toString () {
        return nombre + " | " + tipo + " | $" + precio + " por persona | " + duracion + " horas | cupos: " + cupos;
    }

}

