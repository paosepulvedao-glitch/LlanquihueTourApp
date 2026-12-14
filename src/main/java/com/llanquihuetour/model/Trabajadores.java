package com.llanquihuetour.model;

public class Trabajadores implements Registrable {

    private String nombre;
    private String idioma;
    private String cargo;
    private int edad;
    private int sueldo;

    public Trabajadores (String nombre, String idioma, String cargo, int edad, int sueldo) {
        setNombre(nombre);
        setIdioma(idioma);
        setCargo(cargo);
        setEdad(edad);
        setSueldo(sueldo);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del trabajador no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        if (idioma == null || idioma.isBlank()) {
            throw new IllegalArgumentException("El idioma no puede estar vacío");
        }
        this.idioma = idioma.trim();
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        if (cargo == null || cargo.isBlank()) {
            throw new IllegalArgumentException("El cargo no puede estar vacío");
        }
        this.cargo = cargo.trim();
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 18) {
            throw new IllegalArgumentException("La edad debe ser mayor o igual a 18");
        }
        this.edad = edad;
    }

    public int getSueldo() {
        return sueldo;
    }

    public void setSueldo(int sueldo) {
        if (sueldo <= 0) {
            throw new IllegalArgumentException("El sueldo debe ser mayor a 0");
        }
        this.sueldo = sueldo;
    }

    //TO STRING

    //MOSTRAR RESUMEN (contrato de la interfaz Registrable)
    @Override
    public void mostrarResumen() {
        System.out.println("[Trabajador] " + nombre + " | " + cargo + " | idiomas: " + idioma);
    }

    @Override
    public String toString() {
        return nombre + " | " + cargo + " | idiomas: " + idioma + " | " + edad + " años | sueldo: $" + sueldo;
    }
}

