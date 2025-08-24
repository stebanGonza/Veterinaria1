package org.uniquindio.edu.co.poo.model;

public class Mascota {
    private String nombre;
    private String especie;
    private String raza;
    private String id;
    private String nombrePropietario;
    private String numeroPropietario;


    public Mascota(String nombre, String especie, String raza, String id, String nombrePropietario, String numeroPropietario) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.id = id;
        this.nombrePropietario = nombrePropietario;
        this.numeroPropietario = numeroPropietario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombrePropietario() {
        return nombrePropietario;
    }

    public void setNombrePropietario(String nombrePropietario) {
        this.nombrePropietario = nombrePropietario;
    }

    public String getNumeroPropietario() {
        return numeroPropietario;
    }

    public void setNumeroPropietario(String numeroPropietario) {
        this.numeroPropietario = numeroPropietario;
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", raza='" + raza + '\'' +
                ", id='" + id + '\'' +
                ", nombrePropietario='" + nombrePropietario + '\'' +
                ", numeroPropietario='" + numeroPropietario + '\'' +
                '}';
    }
}



