package com.example.colabturismo.model;

public class LugarTuristico {
    private String nombre;
    private String descripcion;
    private String direccion;
    private String categoria;
    private String horario;

    public LugarTuristico(String nombre, String descripcion, String direccion, String categoria, String horario) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.categoria = categoria;
        this.horario = horario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getHorario() {
        return horario;
    }
}
