package com.udh.pomostudy.controller;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.udh.pomostudy.R;
import com.udh.pomostudy.database.DatabaseHelper;
import com.udh.pomostudy.model.Asignatura;
import com.udh.pomostudy.model.DatosApp;

public class DetalleAsignaturaActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_asignatura);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        TextView tvDetNombre = findViewById(R.id.tvDetNombre);
        TextView tvDetTipo = findViewById(R.id.tvDetTipo);
        TextView tvDetPrioridad = findViewById(R.id.tvDetPrioridad);
        TextView tvDetRecordatorio = findViewById(R.id.tvDetRecordatorio);
        TextView tvDetObjetivos = findViewById(R.id.tvDetObjetivos);
        TextView tvDetAcumulado = findViewById(R.id.tvDetAcumulado);
        Button btnVolver = findViewById(R.id.btnVolver);
        int id = getIntent().getIntExtra("idAsignatura", -1);
        DatabaseHelper helper = new DatabaseHelper(this);
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM asignaturas WHERE id = ?",
                new String[]{String.valueOf(id)}
        );
        Asignatura a = null;
        if (cursor.moveToFirst()) {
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
            a = new Asignatura(
                    id,
                    nombre,
                    tipo,
                    prioridad,
                    recordatorio
            );

            a.sumarMinutos(minutos);
        }
        cursor.close();
        db.close();
        if (a == null) {
            Toast.makeText(
                    this,
                    R.string.msg_no_encontrada,
                    Toast.LENGTH_SHORT
            ).show();

            finish();
            return;
        }
        tvDetNombre.setText(a.getNombre());
        tvDetTipo.setText(a.getTipo());
        tvDetPrioridad.setText(a.getPrioridad());
        if (a.isRecordatorio()) {
            tvDetRecordatorio.setText(R.string.si);
        } else {
            tvDetRecordatorio.setText(R.string.no);
        }
        tvDetObjetivos.setText(
                String.valueOf(DatosApp.contarObjetivos(a))
        );
        tvDetAcumulado.setText(getString(
                R.string.fmt_minutos,
                a.getMinutosAcumulados()
        ));
        btnVolver.setOnClickListener(new View.OnClickListener() {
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