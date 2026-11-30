package com.example.colabturismo.model;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {LugarTuristico.class, Resena.class}, version = 4, exportSchema = false)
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
    private static final Migration MIGRATION_2_3 =
            new Migration(2, 3) {

                @Override
                public void migrate(
                        @NonNull SupportSQLiteDatabase db
                ) {
                    db.execSQL(
                            "ALTER TABLE lugares_turisticos " +
                                    "ADD COLUMN calificacion INTEGER NOT NULL DEFAULT 0"
                    );
                }
            };

    private static final Migration MIGRATION_3_4 =
            new Migration(3, 4) {
                @Override
                public void migrate(
                        @NonNull SupportSQLiteDatabase db
                ) {
                    db.execSQL(
                            "ALTER TABLE lugares_turisticos " +
                                    "ADD COLUMN rutaFoto TEXT"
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
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3,  MIGRATION_3_4)
                    .build();
        }
        return instancia;
    }
}