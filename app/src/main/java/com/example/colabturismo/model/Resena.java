package com.example.colabturismo.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "resenas",
        foreignKeys = @ForeignKey(
                entity = LugarTuristico.class,
                parentColumns = "id",
                childColumns = "idLugar",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {@Index("idLugar")}
)
public class Resena {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int idLugar;
    private String comentario;
    private String recomendacion;
    private long fecha;

    public Resena(
            int idLugar,
            String comentario,
            String recomendacion,
            long fecha
    ) {
        this.idLugar = idLugar;
        this.comentario = comentario;
        this.recomendacion = recomendacion;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdLugar() {
        return idLugar;
    }

    public String getComentario() {
        return comentario;
    }

    public String getRecomendacion() {
        return recomendacion;
    }

    public long getFecha() {
        return fecha;
    }
}