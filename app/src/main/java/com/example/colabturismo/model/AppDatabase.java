package com.example.colabturismo.model;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {LugarTuristico.class, Resena.class}, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instancia;
    public abstract LugarDao lugarDao();
    public abstract ResenaDao resenaDao();

    private static final Migration MIGRATION_1_2 =
            new Migration(1, 2) {

                @Override
                public void migrate(
                        @NonNull SupportSQLiteDatabase db
                ) {
                    db.execSQL(
                            "CREATE TABLE IF NOT EXISTS resenas (" +
                                    "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                                    "idLugar INTEGER NOT NULL, " +
                                    "comentario TEXT, " +
                                    "recomendacion TEXT, " +
                                    "fecha INTEGER NOT NULL, " +
                                    "FOREIGN KEY(idLugar) " +
                                    "REFERENCES lugares_turisticos(id) " +
                                    "ON UPDATE NO ACTION ON DELETE CASCADE)"
                    );
                    db.execSQL(
                            "CREATE INDEX IF NOT EXISTS " +
                                    "index_resenas_idLugar ON resenas(idLugar)"
                    );
                }
            };
    public static synchronized AppDatabase getInstance(
            Context context
    ) {
        if (instancia == null) {
            instancia = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "colabturismo.db"
            )
                    .addMigrations(MIGRATION_1_2)
                    .build();
        }
        return instancia;
    }
}