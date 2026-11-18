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
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (listaAsignaturas.isEmpty()) {
                    Toast.makeText(
                            ObjetivoActivity.this,
                            R.string.msg_sin_asignaturas,
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                String descripcion = etDescripcion.getText().toString().trim();
                String meta = etMeta.getText().toString().trim();
                if (descripcion.isEmpty()) {
                    Toast.makeText(
                            ObjetivoActivity.this,
                            R.string.msg_complete_descripcion,
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                if (meta.isEmpty()) {
                    Toast.makeText(
                            ObjetivoActivity.this,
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
                            ObjetivoActivity.this,
                            R.string.msg_meta_invalida,
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                if (metaMinutos <= 0) {
                    Toast.makeText(
                            ObjetivoActivity.this,
                            R.string.msg_meta_cero,
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                Asignatura asignatura = listaAsignaturas.get(
                        spAsignatura.getSelectedItemPosition()
                );
                DatabaseHelper helper = new DatabaseHelper(ObjetivoActivity.this);
                SQLiteDatabase db = helper.getWritableDatabase();
                ContentValues valores = new ContentValues();
                valores.put("id_asignatura", asignatura.getId());
                valores.put("descripcion", descripcion);
                valores.put("meta_minutos", metaMinutos);
                valores.put("minutos_dedicados", 0);
                long resultado = db.insert("objetivos", null, valores);
                db.close();
                if (resultado != -1) {
                    Toast.makeText(
                            ObjetivoActivity.this,
                            R.string.msg_objetivo_guardado,
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();
                } else {
                    Toast.makeText(
                            ObjetivoActivity.this,
                            "No se pudo guardar el objetivo",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
        btnCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
    private void cargarAsignaturas() {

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
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}