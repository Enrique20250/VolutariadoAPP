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
import com.udh.pomostudy.view.AsignaturaAdapter;
import java.util.ArrayList;

public class AsignaturasActivity extends AppCompatActivity {
    AsignaturaAdapter adaptador;
    ArrayList<Asignatura> listaAsignaturas;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asignaturas);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        listaAsignaturas = new ArrayList<>();
        adaptador = new AsignaturaAdapter(listaAsignaturas, asignatura -> {
            Intent intent = new Intent(
                    AsignaturasActivity.this,
                    DetalleAsignaturaActivity.class
            );
            intent.putExtra("idAsignatura", asignatura.getId());
            startActivity(intent);
        });
        RecyclerView rvAsignaturas = findViewById(R.id.rvAsignaturas);
        rvAsignaturas.setLayoutManager(new LinearLayoutManager(this));
        rvAsignaturas.setAdapter(adaptador);
        Button btnNuevaAsignatura = findViewById(R.id.btnNuevaAsignatura);
        btnNuevaAsignatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(
                        AsignaturasActivity.this,
                        RegistroAsignaturaActivity.class
                ));
            }
        });
    }
    private void cargarAsignaturas() {
        listaAsignaturas.clear();
        DatabaseHelper helper = new DatabaseHelper(this);
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM asignaturas",
                null
        );
        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
            String tipo = cursor.getString(cursor.getColumnIndexOrThrow("tipo"));
            String prioridad = cursor.getString(cursor.getColumnIndexOrThrow("prioridad"));
            boolean recordatorio = cursor.getInt(
                    cursor.getColumnIndexOrThrow("recordatorio")
            ) == 1;
            int minutos = cursor.getInt(
                    cursor.getColumnIndexOrThrow("minutos_acumulados")
            );
            Asignatura asignatura = new Asignatura(
                    id,
                    nombre,
                    tipo,
                    prioridad,
                    recordatorio
            );
            asignatura.sumarMinutos(minutos);
            listaAsignaturas.add(asignatura);
        }
        cursor.close();
        db.close();
        adaptador.notifyDataSetChanged();
    }
    @Override
    protected void onResume() {
        super.onResume();
        cargarAsignaturas();
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}