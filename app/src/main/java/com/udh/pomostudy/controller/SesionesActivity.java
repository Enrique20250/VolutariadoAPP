package com.udh.pomostudy.controller;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.pomostudy.R;
import com.udh.pomostudy.database.DatabaseHelper;
import com.udh.pomostudy.model.Asignatura;
import com.udh.pomostudy.model.Objetivo;
import com.udh.pomostudy.model.SesionPomodoro;
import com.udh.pomostudy.view.SesionAdapter;
import java.util.ArrayList;

public class SesionesActivity extends AppCompatActivity {
    SesionAdapter adaptador;
    ArrayList<SesionPomodoro> listaSesiones = new ArrayList<>();
    DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sesiones);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        databaseHelper = new DatabaseHelper(this);
        adaptador = new SesionAdapter(listaSesiones, sesion -> {
            if (sesion.isFinalizada()) {
                Toast.makeText(
                        SesionesActivity.this,
                        R.string.msg_sesion_ya_finalizada,
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
            Intent intent = new Intent(
                    SesionesActivity.this,
                    RegistrarTiempoActivity.class
            );
            intent.putExtra("idSesion", sesion.getId());
            startActivity(intent);
        });
        RecyclerView rvSesiones = findViewById(R.id.rvSesiones);
        rvSesiones.setLayoutManager(new LinearLayoutManager(this));
        rvSesiones.setAdapter(adaptador);
        Button btnNuevaSesion = findViewById(R.id.btnNuevaSesion);
        btnNuevaSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(
                        SesionesActivity.this,
                        PlanificarSesionActivity.class
                ));
            }
        });
    }
    private void cargarSesiones() {
        listaSesiones.clear();
        SQLiteDatabase db = databaseHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT sesiones.id, sesiones.tema, " +
                        "sesiones.pomodoros, sesiones.trabajo_min, " +
                        "sesiones.descanso_min, sesiones.sonido, " +
                        "sesiones.finalizada, sesiones.completa, " +
                        "sesiones.minutos_reales, " +
                        "objetivos.id, objetivos.descripcion, " +
                        "objetivos.meta_minutos, " +
                        "asignaturas.id, asignaturas.nombre, " +
                        "asignaturas.tipo, asignaturas.prioridad, " +
                        "asignaturas.recordatorio " +
                        "FROM sesiones " +
                        "INNER JOIN objetivos " +
                        "ON sesiones.id_objetivo = objetivos.id " +
                        "INNER JOIN asignaturas " +
                        "ON objetivos.id_asignatura = asignaturas.id " +
                        "ORDER BY sesiones.id DESC",
                null
        );
        if (cursor.moveToFirst()) {
            do {
                int idSesion = cursor.getInt(0);
                String tema = cursor.getString(1);
                int pomodoros = cursor.getInt(2);
                int trabajoMin = cursor.getInt(3);
                int descansoMin = cursor.getInt(4);
                boolean sonido = cursor.getInt(5) == 1;
                boolean finalizada = cursor.getInt(6) == 1;
                boolean completa = cursor.getInt(7) == 1;
                int minutosReales = cursor.getInt(8);
                int idObjetivo = cursor.getInt(9);
                String descripcion = cursor.getString(10);
                int metaMinutos = cursor.getInt(11);
                int idAsignatura = cursor.getInt(12);
                String nombre = cursor.getString(13);
                String tipo = cursor.getString(14);
                String prioridad = cursor.getString(15);
                boolean recordatorio = cursor.getInt(16) == 1;
                Asignatura asignatura = new Asignatura(
                        idAsignatura,
                        nombre,
                        tipo,
                        prioridad,
                        recordatorio
                );
                Objetivo objetivo = new Objetivo(
                        idObjetivo,
                        asignatura,
                        descripcion,
                        metaMinutos
                );
                SesionPomodoro sesion = new SesionPomodoro(
                        idSesion,
                        objetivo,
                        tema,
                        pomodoros,
                        trabajoMin,
                        descansoMin,
                        sonido,
                        finalizada,
                        completa,
                        minutosReales
                );
                listaSesiones.add(sesion);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        adaptador.notifyDataSetChanged();
    }
    @Override
    protected void onResume() {
        super.onResume();

        if (databaseHelper != null && adaptador != null) {
            cargarSesiones();
        }
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}