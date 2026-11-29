package com.example.colabturismo.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface LugarDao {

    @Insert
    long insertar(LugarTuristico lugar);

    @Query("SELECT * FROM lugares_turisticos ORDER BY nombre ASC")
    List<LugarTuristico> listar();

    @Query("SELECT * FROM lugares_turisticos " +
            "WHERE categoria = :categoria ORDER BY nombre ASC")
    List<LugarTuristico> filtrarPorCategoria(String categoria);

    @Query("UPDATE lugares_turisticos SET calificacion = :puntuacion " +
            "WHERE id = :idLugar")
    void calificar(int idLugar, int puntuacion);

    @Query("UPDATE lugares_turisticos SET nombre = :nombre " +
            "WHERE id = :idLugar")
    int actualizarNombre(int idLugar, String nombre);
    @Update
    int actualizar(LugarTuristico lugar);

    @Delete
    int eliminar(LugarTuristico lugar);
}