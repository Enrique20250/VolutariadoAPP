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
import com.udh.pomostudy.R;
import com.udh.pomostudy.model.Asignatura;
public class RegistroAsignaturaActivity extends AppCompatActivity {
    EditText etNombre, etObjetivo, etMeta;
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
        etObjetivo = findViewById(R.id.etObjetivo);
        etMeta = findViewById(R.id.etMeta);
        spTipo = findViewById(R.id.spTipo);
        rgPrioridad = findViewById(R.id.rgPrioridad);
        cbRecordatorio = findViewById(R.id.cbRecordatorio);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnCancelar = findViewById(R.id.btnCancelar);
        ArrayAdapter<CharSequence> adaptador = ArrayAdapter.createFromResource(
                this, R.array.tipos_asignatura, android.R.layout.simple_spinner_item);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTipo.setAdapter(adaptador);
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre = etNombre.getText().toString().trim();
                String objetivo = etObjetivo.getText().toString().trim();
                String meta = etMeta.getText().toString().trim();
                String tipo = spTipo.getSelectedItem().toString();
                if (nombre.isEmpty()) {
                    Toast.makeText(RegistroAsignaturaActivity.this,
                            R.string.msg_complete_nombre, Toast.LENGTH_SHORT).show();
                    return;
                }
                if (objetivo.isEmpty()) {
                    Toast.makeText(RegistroAsignaturaActivity.this,
                            R.string.msg_complete_objetivo, Toast.LENGTH_SHORT).show();
                    return;
                }
                if (meta.isEmpty()) {
                    Toast.makeText(RegistroAsignaturaActivity.this,
                            R.string.msg_complete_meta, Toast.LENGTH_SHORT).show();
                    return;
                }
                int metaMinutos = Integer.parseInt(meta);
                if (metaMinutos == 0) {
                    Toast.makeText(RegistroAsignaturaActivity.this,
                            R.string.msg_meta_cero, Toast.LENGTH_SHORT).show();
                    return;
                }
                RadioButton rbElegido = findViewById(rgPrioridad.getCheckedRadioButtonId());
                String prioridad = rbElegido.getText().toString();

                Asignatura nueva = new Asignatura(0, nombre, tipo, prioridad,
                        objetivo, metaMinutos, 0);

                Toast.makeText(RegistroAsignaturaActivity.this,
                        getString(R.string.msg_asignatura_guardada,
                                nueva.getNombre(), nueva.getTipo(), nueva.getPrioridad()),
                        Toast.LENGTH_LONG).show();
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
