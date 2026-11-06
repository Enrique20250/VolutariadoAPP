package com.udh.pomostudy.controller;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.udh.pomostudy.R;
import com.udh.pomostudy.model.Asignatura;
import com.udh.pomostudy.model.DatosEjemplo;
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
        TextView tvDetObjetivo = findViewById(R.id.tvDetObjetivo);
        TextView tvDetMeta = findViewById(R.id.tvDetMeta);
        TextView tvDetDedicado = findViewById(R.id.tvDetDedicado);
        TextView tvDetProgreso = findViewById(R.id.tvDetProgreso);
        ProgressBar pbProgreso = findViewById(R.id.pbProgreso);
        Button btnVolver = findViewById(R.id.btnVolver);
        int id = getIntent().getIntExtra("idAsignatura", -1);
        Asignatura a = DatosEjemplo.getPorId(id);
        if (a == null) {
            Toast.makeText(this, R.string.msg_no_encontrada, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        tvDetNombre.setText(a.getNombre());
        tvDetTipo.setText(a.getTipo());
        tvDetPrioridad.setText(a.getPrioridad());
        tvDetObjetivo.setText(a.getObjetivo());
        tvDetMeta.setText(getString(R.string.fmt_minutos, a.getMetaMinutos()));
        tvDetDedicado.setText(getString(R.string.fmt_minutos, a.getMinutosDedicados()));
        tvDetProgreso.setText(getString(R.string.fmt_progreso, a.getProgreso()));
        pbProgreso.setProgress(a.getProgreso());
        if (a.getProgreso() < 50) {
            tvDetProgreso.setTextColor(Color.RED);
        } else {
            tvDetProgreso.setTextColor(getColor(R.color.verde_ok));
        }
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
