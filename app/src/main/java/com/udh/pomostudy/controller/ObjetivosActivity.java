package com.udh.pomostudy.controller;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.pomostudy.R;
import com.udh.pomostudy.database.DatabaseHelper;
import com.udh.pomostudy.model.Asignatura;
import com.udh.pomostudy.model.Objetivo;
import com.udh.pomostudy.view.ObjetivoAdapter;
import java.util.ArrayList;

public class ObjetivosActivity extends AppCompatActivity {
    ObjetivoAdapter adaptador;
    ArrayList<Objetivo> listaObjetivos;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_objetivos);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        listaObjetivos = new ArrayList<>();
        adaptador = new ObjetivoAdapter(listaObjetivos);
        RecyclerView rvObjetivos = findViewById(R.id.rvObjetivos);
        rvObjetivos.setLayoutManager(new LinearLayoutManager(this));
        rvObjetivos.setAdapter(adaptador);
        Button btnNuevoObjetivo = findViewById(R.id.btnNuevoObjetivo);
        btnNuevoObjetivo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(
                        ObjetivosActivity.this,
                        ObjetivoActivity.class
                ));
            }
        });
    }
    private void cargarObjetivos() {
        listaObjetivos.clear();
        DatabaseHelper helper = new DatabaseHelper(this);
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT objetivos.id, " +
                        "objetivos.descripcion, " +
                        "objetivos.meta_minutos, " +
                        "objetivos.minutos_dedicados, " +
                        "asignaturas.id AS id_asignatura, " +
                        "asignaturas.nombre, " +
                        "asignaturas.tipo, " +
                        "asignaturas.prioridad, " +
                        "asignaturas.recordatorio, " +
                        "asignaturas.minutos_acumulados " +
                        "FROM objetivos " +
                        "INNER JOIN asignaturas " +
                        "ON objetivos.id_asignatura = asignaturas.id",
                null
        );
        while (cursor.moveToNext()) {
            int idObjetivo = cursor.getInt(
                    cursor.getColumnIndexOrThrow("id")
            );
            String descripcion = cursor.getString(
                    cursor.getColumnIndexOrThrow("descripcion")
            );
            int metaMinutos = cursor.getInt(
                    cursor.getColumnIndexOrThrow("meta_minutos")
            );
            int minutosDedicados = cursor.getInt(
                    cursor.getColumnIndexOrThrow("minutos_dedicados")
            );
            int idAsignatura = cursor.getInt(
                    cursor.getColumnIndexOrThrow("id_asignatura")
            );
            String nombre = cursor.getString(
                    cursor.getColumnIndexOrThrow("nombre")
            );
            String tipo = cursor.getString(
                    cursor.getColumnIndexOrThrow("tipo")
            );
            String prioridad = cursor.getString(
                    cursor.getColumnIndexOrThrow("prioridad")
            );
            boolean recordatorio = cursor.getInt(
                    cursor.getColumnIndexOrThrow("recordatorio")
            ) == 1;
            int minutosAcumulados = cursor.getInt(
                    cursor.getColumnIndexOrThrow("minutos_acumulados")
            );
            Asignatura asignatura = new Asignatura(
                    idAsignatura,
                    nombre,
                    tipo,
                    prioridad,
                    recordatorio
            );
            asignatura.sumarMinutos(minutosAcumulados);

            Objetivo objetivo = new Objetivo(
                    idObjetivo,
                    asignatura,
                    descripcion,
                    metaMinutos,
                    minutosDedicados
            );
            listaObjetivos.add(objetivo);
        }
        cursor.close();
        db.close();
        adaptador.notifyDataSetChanged();
    }
    @Override
    protected void onResume() {
        super.onResume();
        cargarObjetivos();
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}