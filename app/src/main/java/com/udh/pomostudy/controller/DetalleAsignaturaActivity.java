package com.udh.pomostudy.controller;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.udh.pomostudy.R;
import com.udh.pomostudy.database.DatabaseHelper;

public class DetalleAsignaturaActivity extends AppCompatActivity {
    private int idAsignatura;
    private TextView tvDetNombre;
    private TextView tvDetTipo;
    private TextView tvDetPrioridad;
    private TextView tvDetRecordatorio;
    private TextView tvDetObjetivos;
    private TextView tvDetAcumulado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_asignatura);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        tvDetNombre = findViewById(R.id.tvDetNombre);
        tvDetTipo = findViewById(R.id.tvDetTipo);
        tvDetPrioridad = findViewById(R.id.tvDetPrioridad);
        tvDetRecordatorio = findViewById(R.id.tvDetRecordatorio);
        tvDetObjetivos = findViewById(R.id.tvDetObjetivos);
        tvDetAcumulado = findViewById(R.id.tvDetAcumulado);
        Button btnVolver = findViewById(R.id.btnVolver);
        Button btnEditar = findViewById(R.id.btnEditar);
        Button btnEliminar = findViewById(R.id.btnEliminar);
        idAsignatura = getIntent().getIntExtra("idAsignatura", -1);
        cargarDetalle();
        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(
                        DetalleAsignaturaActivity.this,
                        RegistroAsignaturaActivity.class
                );
                intent.putExtra("idAsignatura", idAsignatura);
                startActivity(intent);
            }
        });
        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                verificarEliminacion();
            }
        });
        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
    private void cargarDetalle() {
        DatabaseHelper helper = new DatabaseHelper(this);
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM asignaturas WHERE id = ?",
                new String[]{String.valueOf(idAsignatura)}
        );
        if (cursor.moveToFirst()) {
            tvDetNombre.setText(cursor.getString(
                    cursor.getColumnIndexOrThrow("nombre")
            ));
            tvDetTipo.setText(cursor.getString(
                    cursor.getColumnIndexOrThrow("tipo")
            ));
            tvDetPrioridad.setText(cursor.getString(
                    cursor.getColumnIndexOrThrow("prioridad")
            ));
            boolean recordatorio = cursor.getInt(
                    cursor.getColumnIndexOrThrow("recordatorio")
            ) == 1;
            tvDetRecordatorio.setText(
                    recordatorio ? R.string.si : R.string.no
            );
            int minutos = cursor.getInt(
                    cursor.getColumnIndexOrThrow("minutos_acumulados")
            );
            tvDetAcumulado.setText(getString(
                    R.string.fmt_minutos,
                    minutos
            ));
        } else {
            cursor.close();
            db.close();
            Toast.makeText(
                    this,
                    R.string.msg_no_encontrada,
                    Toast.LENGTH_SHORT
            ).show();
            finish();
            return;
        }
        cursor.close();
        Cursor cursorObjetivos = db.rawQuery(
                "SELECT COUNT(*) FROM objetivos WHERE id_asignatura = ?",
                new String[]{String.valueOf(idAsignatura)}
        );
        int cantidadObjetivos = 0;
        if (cursorObjetivos.moveToFirst()) {
            cantidadObjetivos = cursorObjetivos.getInt(0);
        }
        cursorObjetivos.close();
        db.close();
        tvDetObjetivos.setText(String.valueOf(cantidadObjetivos));
    }
    private void verificarEliminacion() {
        DatabaseHelper helper = new DatabaseHelper(this);
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM objetivos WHERE id_asignatura = ?",
                new String[]{String.valueOf(idAsignatura)}
        );
        int cantidadObjetivos = 0;
        if (cursor.moveToFirst()) {
            cantidadObjetivos = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        if (cantidadObjetivos > 0) {
            Toast.makeText(
                    this,
                    "No se puede eliminar: la asignatura tiene objetivos asociados",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }
        new AlertDialog.Builder(this)
                .setTitle("Eliminar asignatura")
                .setMessage("¿Está seguro de que desea eliminar esta asignatura?")
                .setPositiveButton("Eliminar", (dialog, which) -> eliminarAsignatura())
                .setNegativeButton("Cancelar", null)
                .show();
    }
    private void eliminarAsignatura() {
        DatabaseHelper helper = new DatabaseHelper(this);
        SQLiteDatabase db = helper.getWritableDatabase();
        boolean tieneObjetivos = false;
        int resultado = 0;
        db.beginTransaction();
        try {
            Cursor cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM objetivos WHERE id_asignatura = ?",
                    new String[]{String.valueOf(idAsignatura)}
            );
            if (cursor.moveToFirst()) {
                tieneObjetivos = cursor.getInt(0) > 0;
            }
            cursor.close();
            if (!tieneObjetivos) {
                resultado = db.delete(
                        "asignaturas",
                        "id = ?",
                        new String[]{String.valueOf(idAsignatura)}
                );

                if (resultado > 0) {
                    db.setTransactionSuccessful();
                }
            }
        } finally {
            db.endTransaction();
            db.close();
        }
        if (tieneObjetivos) {
            Toast.makeText(
                    this,
                    "No se puede eliminar: la asignatura tiene objetivos asociados",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }
        if (resultado > 0) {
            Toast.makeText(
                    this,
                    "Asignatura eliminada correctamente",
                    Toast.LENGTH_SHORT
            ).show();
            finish();
        } else {
            Toast.makeText(
                    this,
                    "No se pudo eliminar la asignatura",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        if (tvDetNombre != null) {
            cargarDetalle();
        }
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}