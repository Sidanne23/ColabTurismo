package com.example.colabturismo.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "lugares_turisticos")
public class LugarTuristico {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nombre;
    private String descripcion;
    private String direccion;
    private String categoria;
    private String horario;
    private int imagen;
    private String rutaFoto;

    @ColumnInfo(defaultValue = "0")
    private int calificacion;

    public LugarTuristico(String nombre, String descripcion, String direccion, String categoria, String horario, int imagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.categoria = categoria;
        this.horario = horario;
        this.imagen = imagen;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
    public int getImagen() {
        return imagen;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public String toString() {return nombre;}

    public String getRutaFoto() {
        return rutaFoto;
    }

    public void setRutaFoto(String rutaFoto) {
        this.rutaFoto = rutaFoto;
    }
}

