package com.udh.pomostudy.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "PomoStudy.db";
    private static final int DATABASE_VERSION = 4;
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE asignaturas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT NOT NULL, " +
                "tipo TEXT, " +
                "prioridad TEXT, " +
                "recordatorio INTEGER, " +
                "minutos_acumulados INTEGER DEFAULT 0)");
        db.execSQL("CREATE TABLE objetivos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_asignatura INTEGER NOT NULL, " +
                "descripcion TEXT NOT NULL, " +
                "meta_minutos INTEGER NOT NULL, " +
                "minutos_dedicados INTEGER DEFAULT 0, " +
                "FOREIGN KEY (id_asignatura) REFERENCES asignaturas(id))");
        crearTablaSesiones(db);
        crearIndices(db);
    }
    private void crearTablaSesiones(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE sesiones (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_objetivo INTEGER NOT NULL, " +
                "tema TEXT NOT NULL, " +
                "pomodoros INTEGER NOT NULL, " +
                "trabajo_min INTEGER NOT NULL, " +
                "descanso_min INTEGER NOT NULL, " +
                "sonido INTEGER, " +
                "finalizada INTEGER DEFAULT 0, " +
                "completa INTEGER DEFAULT 0, " +
                "minutos_reales INTEGER DEFAULT 0, " +
                "fecha TEXT DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (id_objetivo) REFERENCES objetivos(id))");
    }
    private void crearIndices(SQLiteDatabase db) {
        db.execSQL(
                "CREATE INDEX IF NOT EXISTS idx_objetivos_asignatura " +
                        "ON objetivos(id_asignatura)"
        );
        db.execSQL(
                "CREATE INDEX IF NOT EXISTS idx_sesiones_objetivo " +
                        "ON sesiones(id_objetivo)"
        );
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("CREATE TABLE objetivos (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "id_asignatura INTEGER NOT NULL, " +
                    "descripcion TEXT NOT NULL, " +
                    "meta_minutos INTEGER NOT NULL, " +
                    "minutos_dedicados INTEGER DEFAULT 0, " +
                    "FOREIGN KEY (id_asignatura) REFERENCES asignaturas(id))");
        }
        if (oldVersion < 3) {
            crearTablaSesiones(db);
        }
        if (oldVersion < 4) {
            crearIndices(db);
        }
    }
}
