package com.example.colabturismo.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ResenaDao {

    @Insert
    long insertar(Resena resena);

    @Query("SELECT * FROM resenas ORDER BY fecha DESC, id DESC")
    List<Resena> listar();

    @Query("SELECT * FROM resenas WHERE idLugar = :idLugar " +
            "ORDER BY fecha DESC, id DESC")
    List<Resena> listarPorLugar(int idLugar);

    @Update
    int actualizar(Resena resena);

    @Delete
    int eliminar(Resena resena);
}
