package com.udh.pomostudy.database;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "PomoStudy.db";
    private static final int DATABASE_VERSION = 2;
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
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
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS objetivos");
        db.execSQL("DROP TABLE IF EXISTS asignaturas");
        onCreate(db);
    }
}