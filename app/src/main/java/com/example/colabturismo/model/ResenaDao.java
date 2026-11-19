package com.example.colabturismo.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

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
}
