package com.udh.pomostudy.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.udh.pomostudy.R;

public class ResumenSesionActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumen_sesion);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        TextView tvResAsignatura = findViewById(R.id.tvResAsignatura);
        TextView tvResObjetivo = findViewById(R.id.tvResObjetivo);
        TextView tvResTema = findViewById(R.id.tvResTema);
        TextView tvResPomodoros = findViewById(R.id.tvResPomodoros);
        TextView tvResCiclo = findViewById(R.id.tvResCiclo);
        TextView tvResTotal = findViewById(R.id.tvResTotal);
        TextView tvResAlarma = findViewById(R.id.tvResAlarma);
        Button btnVolverResumen = findViewById(R.id.btnVolverResumen);
        Button btnIrInicio = findViewById(R.id.btnIrInicio);
        String asignatura = getIntent().getStringExtra("asignatura");
        String objetivo = getIntent().getStringExtra("objetivo");
        String tema = getIntent().getStringExtra("tema");
        int pomodoros = getIntent().getIntExtra("pomodoros", 1);
        int trabajoMin = getIntent().getIntExtra("trabajoMin", 25);
        int descansoMin = getIntent().getIntExtra("descansoMin", 5);
        boolean sonido = getIntent().getBooleanExtra("sonido", false);
        tvResAsignatura.setText(asignatura);
        tvResObjetivo.setText(objetivo);
        tvResTema.setText(tema);
        tvResPomodoros.setText(String.valueOf(pomodoros));
        tvResCiclo.setText(
                getString(R.string.fmt_ciclo, trabajoMin, descansoMin)
        );
        tvResTotal.setText(
                getString(R.string.fmt_minutos, pomodoros * trabajoMin)
        );
        if (sonido) {
            tvResAlarma.setText(R.string.si);
        } else {
            tvResAlarma.setText(R.string.no);
        }
        btnVolverResumen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        btnIrInicio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(
                        ResumenSesionActivity.this,
                        MainActivity.class
                );
                intent.addFlags(
                        Intent.FLAG_ACTIVITY_CLEAR_TOP |
                                Intent.FLAG_ACTIVITY_NEW_TASK
                );
                startActivity(intent);
            }
        });
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}