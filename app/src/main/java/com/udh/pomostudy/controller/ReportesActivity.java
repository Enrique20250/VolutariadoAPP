package com.udh.pomostudy.controller;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.udh.pomostudy.R;
import com.udh.pomostudy.database.DatabaseHelper;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class ReportesActivity extends AppCompatActivity {

    private TextView tvSemana;
    private TextView tvTiempoTotal;
    private TextView tvSesionesFinalizadas;
    private LinearLayout contenedorAsignaturas;

    private DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reportes);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(
                    getString(R.string.toolbar_reportes)
            );
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        tvSemana = findViewById(R.id.tvSemana);
        tvTiempoTotal = findViewById(R.id.tvTiempoTotal);
        tvSesionesFinalizadas = findViewById(R.id.tvSesionesFinalizadas);
        contenedorAsignaturas = findViewById(R.id.contenedorAsignaturas);
        databaseHelper = new DatabaseHelper(this);
        mostrarSemanaActual();
        cargarReporte();
    }
    private void mostrarSemanaActual() {
        Calendar lunes = Calendar.getInstance();
        int diaSemana = lunes.get(Calendar.DAY_OF_WEEK);
        int diferencia = (diaSemana == Calendar.SUNDAY)
                ? -6
                : Calendar.MONDAY - diaSemana;
        lunes.add(Calendar.DAY_OF_MONTH, diferencia);
        Calendar domingo = (Calendar) lunes.clone();
        domingo.add(Calendar.DAY_OF_MONTH, 6);
        SimpleDateFormat formato = new SimpleDateFormat(
                "dd/MM/yyyy",
                new Locale("es", "PE")
        );
        tvSemana.setText(
                getString(
                        R.string.fmt_semana,
                        formato.format(lunes.getTime()),
                        formato.format(domingo.getTime())
                )
        );
    }
    private void cargarReporte() {
        SQLiteDatabase db = databaseHelper.getReadableDatabase();
        String condicionSemana =
                "finalizada = 1 AND " +
                        "date(fecha, 'localtime') BETWEEN " +
                        "date('now', 'localtime', 'weekday 0', '-6 days') " +
                        "AND date('now', 'localtime')";
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*), " +
                        "COALESCE(SUM(minutos_reales), 0) " +
                        "FROM sesiones WHERE " + condicionSemana,
                null
        );
        if (cursor.moveToFirst()) {

            int cantidadSesiones = cursor.getInt(0);
            int minutosTotales = cursor.getInt(1);
            tvSesionesFinalizadas.setText(
                    String.valueOf(cantidadSesiones)
            );
            tvTiempoTotal.setText(
                    formatearMinutos(minutosTotales)
            );
        }
        cursor.close();
        cargarTiempoPorAsignatura(db, condicionSemana);
        db.close();
    }
    private void cargarTiempoPorAsignatura(
            SQLiteDatabase db,
            String condicionSemana
    ) {
        contenedorAsignaturas.removeAllViews();
        Cursor cursor = db.rawQuery(
                "SELECT asignaturas.nombre, " +
                        "SUM(sesiones.minutos_reales) " +
                        "FROM sesiones " +
                        "INNER JOIN objetivos " +
                        "ON sesiones.id_objetivo = objetivos.id " +
                        "INNER JOIN asignaturas " +
                        "ON objetivos.id_asignatura = asignaturas.id " +
                        "WHERE sesiones." +
                        condicionSemana +
                        " GROUP BY asignaturas.id, asignaturas.nombre " +
                        "ORDER BY SUM(sesiones.minutos_reales) DESC",
                null
        );
        if (cursor.moveToFirst()) {
            do {
                String nombre = cursor.getString(0);
                int minutos = cursor.getInt(1);
                TextView tvAsignatura = new TextView(this);
                tvAsignatura.setText(
                        getString(
                                R.string.fmt_tiempo_asignatura,
                                nombre,
                                formatearMinutos(minutos)
                        )
                );
                tvAsignatura.setTextSize(16);
                tvAsignatura.setTextColor(Color.DKGRAY);
                tvAsignatura.setPadding(0, 12, 0, 12);
                contenedorAsignaturas.addView(tvAsignatura);
            } while (cursor.moveToNext());
        } else {
            TextView tvVacio = new TextView(this);
            tvVacio.setText(
                    getString(R.string.msg_sin_tiempo_semanal)
            );
            tvVacio.setTextSize(14);
            tvVacio.setTextColor(Color.GRAY);
            contenedorAsignaturas.addView(tvVacio);
        }
        cursor.close();
    }
    private String formatearMinutos(int minutos) {
        int horas = minutos / 60;
        int minutosRestantes = minutos % 60;
        if (horas == 0) {
            return getString(
                    R.string.fmt_minutos_solo,
                    minutosRestantes
            );
        }
        if (minutosRestantes == 0) {
            return getString(
                    R.string.fmt_horas_solo,
                    horas
            );
        }
        return getString(
                R.string.fmt_horas_minutos,
                horas,
                minutosRestantes
        );
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}