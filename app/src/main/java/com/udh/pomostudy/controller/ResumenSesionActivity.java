package com.udh.pomostudy.controller;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.udh.pomostudy.R;
import java.util.Locale;

public class ResumenSesionActivity extends AppCompatActivity {
    TextView tvResAsignatura;
    TextView tvResObjetivo;
    TextView tvResTema;
    TextView tvResPomodoros;
    TextView tvResCiclo;
    TextView tvResTotal;
    TextView tvResAlarma;
    TextView tvEstadoTemporizador;
    TextView tvTiempoRestante;
    TextView tvProgresoPomodoros;
    Button btnIniciar;
    Button btnPausar;
    Button btnFinalizar;
    Button btnVolverResumen;
    Button btnIrInicio;
    int pomodoros;
    int trabajoMin;
    int descansoMin;
    int pomodoroActual = 1;
    int idSesion;
    boolean sonido;
    boolean esTrabajo = true;
    boolean temporizadorIniciado = false;
    boolean temporizadorPausado = false;
    long tiempoRestante;
    CountDownTimer temporizador;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumen_sesion);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        tvResAsignatura = findViewById(R.id.tvResAsignatura);
        tvResObjetivo = findViewById(R.id.tvResObjetivo);
        tvResTema = findViewById(R.id.tvResTema);
        tvResPomodoros = findViewById(R.id.tvResPomodoros);
        tvResCiclo = findViewById(R.id.tvResCiclo);
        tvResTotal = findViewById(R.id.tvResTotal);
        tvResAlarma = findViewById(R.id.tvResAlarma);
        tvEstadoTemporizador = findViewById(R.id.tvEstadoTemporizador);
        tvTiempoRestante = findViewById(R.id.tvTiempoRestante);
        tvProgresoPomodoros = findViewById(R.id.tvProgresoPomodoros);
        btnIniciar = findViewById(R.id.btnIniciar);
        btnPausar = findViewById(R.id.btnPausar);
        btnFinalizar = findViewById(R.id.btnFinalizar);
        btnVolverResumen = findViewById(R.id.btnVolverResumen);
        btnIrInicio = findViewById(R.id.btnIrInicio);
        String asignatura = getIntent().getStringExtra("asignatura");
        String objetivo = getIntent().getStringExtra("objetivo");
        String tema = getIntent().getStringExtra("tema");
        pomodoros = getIntent().getIntExtra("pomodoros", 1);
        trabajoMin = getIntent().getIntExtra("trabajoMin", 25);
        descansoMin = getIntent().getIntExtra("descansoMin", 5);
        sonido = getIntent().getBooleanExtra("sonido", false);
        idSesion = getIntent().getIntExtra("idSesion", -1);
        if (idSesion == -1) {
            Toast.makeText(
                    this,
                    "No se encontró la sesión planificada",
                    Toast.LENGTH_SHORT
            ).show();
            finish();
            return;
        }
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
        tiempoRestante = trabajoMin * 60L * 1000L;
        actualizarTemporizador();
        actualizarProgreso();
        btnIniciar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iniciarTemporizador();
            }
        });
        btnPausar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pausarTemporizador();
            }
        });
        btnFinalizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                registrarSesion();
            }
        });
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
    private void iniciarTemporizador() {
        if (temporizadorIniciado && !temporizadorPausado) {
            return;
        }
        temporizadorIniciado = true;
        temporizadorPausado = false;
        btnIniciar.setEnabled(false);
        btnPausar.setEnabled(true);
        btnPausar.setText("Pausar");
        iniciarCuentaRegresiva();
    }
    private void iniciarCuentaRegresiva() {
        if (temporizador != null) {
            temporizador.cancel();
        }
        temporizador = new CountDownTimer(tiempoRestante, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {

                tiempoRestante = millisUntilFinished;
                actualizarTemporizador();
            }
            @Override
            public void onFinish() {
                tiempoRestante = 0;
                actualizarTemporizador();
                if (esTrabajo) {
                    terminarTrabajo();
                } else {
                    terminarDescanso();
                }
            }
        }.start();
    }
    private void pausarTemporizador() {
        if (temporizador == null || temporizadorPausado) {
            return;
        }
        temporizador.cancel();
        temporizadorPausado = true;
        btnIniciar.setEnabled(true);
        btnIniciar.setText("Reanudar");
        btnPausar.setEnabled(false);
        tvEstadoTemporizador.setText("Temporizador pausado");
    }
    private void terminarTrabajo() {
        if (pomodoroActual >= pomodoros) {
            temporizadorIniciado = false;
            tvEstadoTemporizador.setText("¡Sesión completada!");
            tvTiempoRestante.setText("00:00");
            btnIniciar.setEnabled(false);
            btnPausar.setEnabled(false);
            btnFinalizar.setEnabled(true);
            Toast.makeText(
                    this,
                    "¡Completaste todos los Pomodoros!",
                    Toast.LENGTH_LONG
            ).show();
        } else {
            esTrabajo = false;
            tiempoRestante = descansoMin * 60L * 1000L;

            tvEstadoTemporizador.setText("Tiempo de descanso");

            actualizarTemporizador();
            iniciarCuentaRegresiva();
        }
    }
    private void terminarDescanso() {
        pomodoroActual++;
        esTrabajo = true;
        tiempoRestante = trabajoMin * 60L * 1000L;
        actualizarProgreso();
        actualizarTemporizador();
        tvEstadoTemporizador.setText("Nuevo Pomodoro");
        iniciarCuentaRegresiva();
    }
    private void actualizarTemporizador() {
        long segundos = tiempoRestante / 1000;
        long minutos = segundos / 60;
        long segundosRestantes = segundos % 60;
        tvTiempoRestante.setText(
                String.format(
                        Locale.getDefault(),
                        "%02d:%02d",
                        minutos,
                        segundosRestantes
                )
        );
    }
    private void actualizarProgreso() {

        tvProgresoPomodoros.setText(
                "Pomodoro " + pomodoroActual + " de " + pomodoros
        );
    }
    private void registrarSesion() {
        if (temporizador != null) {
            temporizador.cancel();
        }
        Intent intent = new Intent(
                ResumenSesionActivity.this,
                RegistrarTiempoActivity.class
        );
        intent.putExtra("idSesion", idSesion);
        intent.putExtra(
                "minutosTemporizador",
                pomodoros * trabajoMin
        );
        startActivity(intent);
        finish();
    }
    @Override
    protected void onDestroy() {

        if (temporizador != null) {
            temporizador.cancel();
        }
        super.onDestroy();
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}