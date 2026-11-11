package com.udh.pomostudy.controller;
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
import com.udh.pomostudy.model.Asignatura;
import com.udh.pomostudy.model.DatosApp;
import com.udh.pomostudy.model.Objetivo;
import java.util.ArrayList;
import java.util.List;

public class ObjetivoActivity extends AppCompatActivity {
    Spinner spAsignatura;
    EditText etDescripcion, etMeta;
    Button btnGuardar, btnCancelar;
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
        List<String> nombres = new ArrayList<>();
        for (Asignatura a : DatosApp.asignaturas) {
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

                if (DatosApp.asignaturas.isEmpty()) {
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
                Asignatura asignatura = DatosApp.asignaturas.get(
                        spAsignatura.getSelectedItemPosition()
                );
                Objetivo nuevo = new Objetivo(
                        DatosApp.objetivos.size(),
                        asignatura,
                        descripcion,
                        metaMinutos
                );
                DatosApp.objetivos.add(nuevo);
                Toast.makeText(
                        ObjetivoActivity.this,
                        R.string.msg_objetivo_guardado,
                        Toast.LENGTH_SHORT
                ).show();

                finish();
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