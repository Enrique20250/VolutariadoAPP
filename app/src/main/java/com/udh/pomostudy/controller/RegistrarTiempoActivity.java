package com.udh.pomostudy.controller;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.udh.pomostudy.R;
import com.udh.pomostudy.database.DatabaseHelper;
import com.udh.pomostudy.model.Asignatura;
import com.udh.pomostudy.model.Objetivo;
import com.udh.pomostudy.model.SesionPomodoro;

public class RegistrarTiempoActivity extends AppCompatActivity {
    TextView tvInfoSesion;
    EditText etMinutos;
    CheckBox cbCompleto;
    Button btnRegistrar, btnCancelar;
    SesionPomodoro sesion;
    DatabaseHelper databaseHelper;
    int idObjetivo;
    int idAsignatura;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar_tiempo);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        tvInfoSesion = findViewById(R.id.tvInfoSesion);
        etMinutos = findViewById(R.id.etMinutos);
        cbCompleto = findViewById(R.id.cbCompleto);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnCancelar = findViewById(R.id.btnCancelar);
        databaseHelper = new DatabaseHelper(this);
        int id = getIntent().getIntExtra("idSesion", -1);
        int minutosTemporizador = getIntent().getIntExtra(
                "minutosTemporizador",
                -1
        );
        cargarSesion(id);
        if (sesion == null) {
            Toast.makeText(
                    this,
                    R.string.msg_no_encontrada,
                    Toast.LENGTH_SHORT
            ).show();

            finish();
            return;
        }
        tvInfoSesion.setText(
                getString(
                        R.string.fmt_sesion_titulo,
                        sesion.getObjetivo().getEtiqueta(),
                        sesion.getTema()
                )
        );
        if (minutosTemporizador > 0) {
            etMinutos.setText(String.valueOf(minutosTemporizador));
            cbCompleto.setChecked(true);
        } else {
            etMinutos.setText(
                    String.valueOf(sesion.getMinutosPlanificados())
            );
        }
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String minutos = etMinutos.getText().toString().trim();
                if (minutos.isEmpty()) {
                    Toast.makeText(
                            RegistrarTiempoActivity.this,
                            R.string.msg_complete_minutos,
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                int minutosReales;
                try {
                    minutosReales = Integer.parseInt(minutos);
                } catch (NumberFormatException e) {
                    Toast.makeText(
                            RegistrarTiempoActivity.this,
                            R.string.msg_meta_invalida,
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                if (minutosReales <= 0) {
                    Toast.makeText(
                            RegistrarTiempoActivity.this,
                            R.string.msg_minutos_cero,
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                registrarTiempo(
                        minutosReales,
                        cbCompleto.isChecked()
                );
            }
        });
        btnCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
    private void cargarSesion(int idSesion) {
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
                        "WHERE sesiones.id = ?",
                new String[]{String.valueOf(idSesion)}
        );
        if (cursor.moveToFirst()) {
            int id = cursor.getInt(0);
            String tema = cursor.getString(1);
            int pomodoros = cursor.getInt(2);
            int trabajoMin = cursor.getInt(3);
            int descansoMin = cursor.getInt(4);
            boolean sonido = cursor.getInt(5) == 1;
            boolean finalizada = cursor.getInt(6) == 1;
            boolean completa = cursor.getInt(7) == 1;
            int minutosReales = cursor.getInt(8);
            idObjetivo = cursor.getInt(9);
            String descripcion = cursor.getString(10);
            int metaMinutos = cursor.getInt(11);
            idAsignatura = cursor.getInt(12);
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
            sesion = new SesionPomodoro(
                    id,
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
        }
        cursor.close();
        db.close();
    }
    private void registrarTiempo(
            int minutosReales,
            boolean completa
    ) {
        SQLiteDatabase db = databaseHelper.getWritableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT finalizada FROM sesiones WHERE id = ?",
                new String[]{String.valueOf(sesion.getId())}
        );
        boolean yaFinalizada = false;
        if (cursor.moveToFirst()) {
            yaFinalizada = cursor.getInt(0) == 1;
        }
        cursor.close();
        if (yaFinalizada) {
            db.close();
            Toast.makeText(
                    this,
                    R.string.msg_sesion_ya_finalizada,
                    Toast.LENGTH_SHORT
            ).show();
            finish();
            return;
        }
        db.beginTransaction();
        try {
            ContentValues valoresSesion = new ContentValues();
            valoresSesion.put("finalizada", 1);
            valoresSesion.put("completa", completa ? 1 : 0);
            valoresSesion.put("minutos_reales", minutosReales);
            db.update(
                    "sesiones",
                    valoresSesion,
                    "id = ?",
                    new String[]{String.valueOf(sesion.getId())}
            );
            db.execSQL(
                    "UPDATE sesiones SET fecha = CURRENT_TIMESTAMP WHERE id = ?",
                    new Object[]{sesion.getId()}
            );
            db.execSQL(
                    "UPDATE objetivos " +
                            "SET minutos_dedicados = minutos_dedicados + ? " +
                            "WHERE id = ?",
                    new Object[]{
                            minutosReales,
                            idObjetivo
                    }
            );
            db.execSQL(
                    "UPDATE asignaturas " +
                            "SET minutos_acumulados = minutos_acumulados + ? " +
                            "WHERE id = ?",
                    new Object[]{
                            minutosReales,
                            idAsignatura
                    }
            );
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
            db.close();
        }
        sesion.finalizar(minutosReales, completa);
        Toast.makeText(
                this,
                getString(
                        R.string.msg_tiempo_registrado,
                        minutosReales,
                        sesion.getObjetivo()
                                .getAsignatura()
                                .getNombre()
                ),
                Toast.LENGTH_SHORT
        ).show();
        finish();
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}