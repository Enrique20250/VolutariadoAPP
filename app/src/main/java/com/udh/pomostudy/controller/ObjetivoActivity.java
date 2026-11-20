package com.udh.pomostudy.controller;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.udh.pomostudy.R;
import com.udh.pomostudy.database.DatabaseHelper;
import com.udh.pomostudy.model.Asignatura;
import java.util.ArrayList;
import java.util.List;

public class ObjetivoActivity extends AppCompatActivity {
    Spinner spAsignatura;
    EditText etDescripcion, etMeta;
    Button btnGuardar, btnCancelar;
    ArrayList<Asignatura> listaAsignaturas;
    private int idObjetivo = -1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_objetivo);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        spAsignatura = findViewById(R.id.spAsignatura);
        etDescripcion = findViewById(R.id.etDescripcion);
        etMeta = findViewById(R.id.etMeta);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnCancelar = findViewById(R.id.btnCancelar);
        listaAsignaturas = new ArrayList<>();
        idObjetivo = getIntent().getIntExtra("idObjetivo", -1);
        cargarAsignaturas();
        List<String> nombres = new ArrayList<>();
        for (Asignatura a : listaAsignaturas) {
            nombres.add(a.getNombre());
        }
        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                nombres
        );
        adaptador.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spAsignatura.setAdapter(adaptador);
        if (idObjetivo != -1) {
            cargarDatosObjetivo();
            btnGuardar.setText("Actualizar objetivo");
        }
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                guardarObjetivo();
            }
        });
        btnCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
    private void guardarObjetivo() {
        if (listaAsignaturas.isEmpty()) {
            Toast.makeText(
                    this,
                    R.string.msg_sin_asignaturas,
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }
        String descripcion = etDescripcion.getText().toString().trim();
        String meta = etMeta.getText().toString().trim();
        if (descripcion.isEmpty()) {
            Toast.makeText(
                    this,
                    R.string.msg_complete_descripcion,
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }
        if (meta.isEmpty()) {
            Toast.makeText(
                    this,
                    R.string.msg_complete_meta,
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }
        int metaMinutos;
        try {
            metaMinutos = Integer.parseInt(meta);
        } catch (NumberFormatException e) {
            Toast.makeText(
                    this,
                    R.string.msg_meta_invalida,
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }
        if (metaMinutos <= 0) {
            Toast.makeText(
                    this,
                    R.string.msg_meta_cero,
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }
        Asignatura asignatura = listaAsignaturas.get(
                spAsignatura.getSelectedItemPosition()
        );
        DatabaseHelper helper = new DatabaseHelper(this);
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("id_asignatura", asignatura.getId());
        valores.put("descripcion", descripcion);
        valores.put("meta_minutos", metaMinutos);
        long resultado;
        if (idObjetivo == -1) {
            valores.put("minutos_dedicados", 0);
            resultado = db.insert(
                    "objetivos",
                    null,
                    valores
            );
        } else {
            resultado = db.update(
                    "objetivos",
                    valores,
                    "id = ?",
                    new String[]{String.valueOf(idObjetivo)}
            );
        }
        db.close();
        if (resultado != -1 && (idObjetivo == -1 || resultado > 0)) {
            if (idObjetivo == -1) {
                Toast.makeText(
                        this,
                        R.string.msg_objetivo_guardado,
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                Toast.makeText(
                        this,
                        "Objetivo actualizado correctamente",
                        Toast.LENGTH_SHORT
                ).show();
            }
            finish();
        } else {
            Toast.makeText(
                    this,
                    "No se pudo guardar el objetivo",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
    private void cargarDatosObjetivo() {
        DatabaseHelper helper = new DatabaseHelper(this);
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT id_asignatura, descripcion, meta_minutos " +
                        "FROM objetivos WHERE id = ?",
                new String[]{String.valueOf(idObjetivo)}
        );
        if (cursor.moveToFirst()) {
            int idAsignatura = cursor.getInt(
                    cursor.getColumnIndexOrThrow("id_asignatura")
            );
            String descripcion = cursor.getString(
                    cursor.getColumnIndexOrThrow("descripcion")
            );
            int metaMinutos = cursor.getInt(
                    cursor.getColumnIndexOrThrow("meta_minutos")
            );
            etDescripcion.setText(descripcion);
            etMeta.setText(String.valueOf(metaMinutos));
            for (int i = 0; i < listaAsignaturas.size(); i++) {

                if (listaAsignaturas.get(i).getId() == idAsignatura) {
                    spAsignatura.setSelection(i);
                    break;
                }
            }
        }
        cursor.close();
        db.close();
    }
    private void cargarAsignaturas() {
        DatabaseHelper helper = new DatabaseHelper(this);
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM asignaturas",
                null
        );
        while (cursor.moveToNext()) {
            int id = cursor.getInt(
                    cursor.getColumnIndexOrThrow("id")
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
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}