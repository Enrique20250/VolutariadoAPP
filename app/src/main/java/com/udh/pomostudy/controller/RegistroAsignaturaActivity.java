package com.udh.pomostudy.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.udh.pomostudy.R;
import com.udh.pomostudy.database.DatabaseHelper;

public class RegistroAsignaturaActivity extends AppCompatActivity {
    EditText etNombre;
    Spinner spTipo;
    RadioGroup rgPrioridad;
    CheckBox cbRecordatorio;
    Button btnGuardar, btnCancelar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_asignatura);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        etNombre = findViewById(R.id.etNombre);
        spTipo = findViewById(R.id.spTipo);
        rgPrioridad = findViewById(R.id.rgPrioridad);
        cbRecordatorio = findViewById(R.id.cbRecordatorio);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnCancelar = findViewById(R.id.btnCancelar);
        ArrayAdapter<CharSequence> adaptador = ArrayAdapter.createFromResource(
                this,
                R.array.tipos_asignatura,
                android.R.layout.simple_spinner_item
        );
        adaptador.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spTipo.setAdapter(adaptador);
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre = etNombre.getText().toString();
                String tipo = spTipo.getSelectedItem().toString();
                boolean recordatorio = cbRecordatorio.isChecked();
                if (nombre.isEmpty()) {
                    Toast.makeText(
                            RegistroAsignaturaActivity.this,
                            R.string.msg_complete_nombre,
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                if (rgPrioridad.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(
                            RegistroAsignaturaActivity.this,
                            "Seleccione una prioridad",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                RadioButton rbElegido =
                        findViewById(rgPrioridad.getCheckedRadioButtonId());
                String prioridad = rbElegido.getText().toString();
                DatabaseHelper helper = new DatabaseHelper(
                        RegistroAsignaturaActivity.this
                );
                SQLiteDatabase db = helper.getWritableDatabase();

                ContentValues valores = new ContentValues();
                valores.put("nombre", nombre);
                valores.put("tipo", tipo);
                valores.put("prioridad", prioridad);
                valores.put("recordatorio", recordatorio ? 1 : 0);
                valores.put("minutos_acumulados", 0);

                long resultado = db.insert(
                        "asignaturas",
                        null,
                        valores
                );
                db.close();
                if (resultado != -1) {
                    Toast.makeText(
                            RegistroAsignaturaActivity.this,
                            getString(R.string.msg_asignatura_guardada, nombre),
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();
                } else {
                    Toast.makeText(
                            RegistroAsignaturaActivity.this,
                            "No se pudo guardar la asignatura",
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
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}