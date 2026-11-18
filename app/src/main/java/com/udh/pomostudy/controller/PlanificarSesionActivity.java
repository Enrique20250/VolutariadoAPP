package com.udh.pomostudy.controller;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import com.udh.pomostudy.R;
import com.udh.pomostudy.database.DatabaseHelper;
import com.udh.pomostudy.model.Asignatura;
import com.udh.pomostudy.model.Objetivo;
import java.util.ArrayList;

public class PlanificarSesionActivity extends AppCompatActivity {
    Spinner spObjetivo;
    EditText etTema;
    RadioGroup rgModo;
    SeekBar sbPomodoros;
    TextView tvPomodoros;
    SwitchCompat swSonido;
    Button btnPlanificar;
    ArrayList<Objetivo> listaObjetivos = new ArrayList<>();
    DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planificar_sesion);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        spObjetivo = findViewById(R.id.spObjetivo);
        etTema = findViewById(R.id.etTema);
        rgModo = findViewById(R.id.rgModo);
        sbPomodoros = findViewById(R.id.sbPomodoros);
        tvPomodoros = findViewById(R.id.tvPomodoros);
        swSonido = findViewById(R.id.swSonido);
        btnPlanificar = findViewById(R.id.btnPlanificar);
        databaseHelper = new DatabaseHelper(this);
        cargarObjetivos();
        tvPomodoros.setText(
                getString(
                        R.string.fmt_pomodoros,
                        sbPomodoros.getProgress() + 1
                )
        );
        sbPomodoros.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {
                        tvPomodoros.setText(
                                getString(
                                        R.string.fmt_pomodoros,
                                        progress + 1
                                )
                        );
                    }
                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }
                }
        );
        btnPlanificar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (listaObjetivos.isEmpty()) {
                    Toast.makeText(
                            PlanificarSesionActivity.this,
                            R.string.msg_sin_objetivos,
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                String tema = etTema.getText().toString().trim();
                if (tema.isEmpty()) {
                    Toast.makeText(
                            PlanificarSesionActivity.this,
                            R.string.msg_complete_tema,
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                if (rgModo.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(
                            PlanificarSesionActivity.this,
                            "Seleccione un ciclo Pomodoro",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                int pomodoros = sbPomodoros.getProgress() + 1;
                boolean sonido = swSonido.isChecked();
                int trabajoMin;
                int descansoMin;
                if (rgModo.getCheckedRadioButtonId() == R.id.rbClasico) {
                    trabajoMin = 25;
                    descansoMin = 5;
                } else {
                    trabajoMin = 50;
                    descansoMin = 10;
                }
                Objetivo objetivo = listaObjetivos.get(
                        spObjetivo.getSelectedItemPosition()
                );
                ContentValues valores = new ContentValues();
                valores.put("id_objetivo", objetivo.getId());
                valores.put("tema", tema);
                valores.put("pomodoros", pomodoros);
                valores.put("trabajo_min", trabajoMin);
                valores.put("descanso_min", descansoMin);
                valores.put("sonido", sonido ? 1 : 0);
                valores.put("finalizada", 0);
                valores.put("completa", 0);
                valores.put("minutos_reales", 0);
                SQLiteDatabase db = databaseHelper.getWritableDatabase();
                long idSesion = db.insert(
                        "sesiones",
                        null,
                        valores
                );
                db.close();
                if (idSesion == -1) {
                    Toast.makeText(
                            PlanificarSesionActivity.this,
                            "No se pudo guardar la sesión",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                Intent intent = new Intent(
                        PlanificarSesionActivity.this,
                        ResumenSesionActivity.class
                );
                intent.putExtra(
                        "asignatura",
                        objetivo.getAsignatura().getNombre()
                );
                intent.putExtra(
                        "objetivo",
                        objetivo.getDescripcion()
                );
                intent.putExtra("tema", tema);
                intent.putExtra("pomodoros", pomodoros);
                intent.putExtra("trabajoMin", trabajoMin);
                intent.putExtra("descansoMin", descansoMin);
                intent.putExtra("sonido", sonido);
                intent.putExtra("idSesion", (int) idSesion);

                startActivity(intent);
            }
        });
    }
    private void cargarObjetivos() {
        listaObjetivos.clear();
        ArrayList<String> etiquetas = new ArrayList<>();
        SQLiteDatabase db = databaseHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT objetivos.id, objetivos.id_asignatura, " +
                        "objetivos.descripcion, objetivos.meta_minutos, " +
                        "asignaturas.nombre, asignaturas.tipo, " +
                        "asignaturas.prioridad, asignaturas.recordatorio " +
                        "FROM objetivos " +
                        "INNER JOIN asignaturas " +
                        "ON objetivos.id_asignatura = asignaturas.id",
                null
        );
        if (cursor.moveToFirst()) {
            do {
                int idObjetivo = cursor.getInt(0);
                int idAsignatura = cursor.getInt(1);
                String descripcion = cursor.getString(2);
                int metaMinutos = cursor.getInt(3);
                String nombre = cursor.getString(4);
                String tipo = cursor.getString(5);
                String prioridad = cursor.getString(6);
                boolean recordatorio = cursor.getInt(7) == 1;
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
                listaObjetivos.add(objetivo);
                etiquetas.add(objetivo.getEtiqueta());
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                etiquetas
        );
        adaptador.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spObjetivo.setAdapter(adaptador);
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}