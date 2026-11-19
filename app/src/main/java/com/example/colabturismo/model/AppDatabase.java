package com.example.colabturismo.model;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {LugarTuristico.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instancia;
    public abstract LugarDao lugarDao();
    public static synchronized AppDatabase getInstance(
            Context context
    ) {
        if (instancia == null) {
            instancia = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "colabturismo.db"
            ).build();
        }
        return instancia;
    }
}