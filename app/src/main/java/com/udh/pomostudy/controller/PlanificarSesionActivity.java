package com.udh.pomostudy.controller;

import android.content.Intent;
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
import com.udh.pomostudy.model.DatosApp;
import com.udh.pomostudy.model.Objetivo;
import com.udh.pomostudy.model.SesionPomodoro;
import java.util.ArrayList;
import java.util.List;

public class PlanificarSesionActivity extends AppCompatActivity {
    Spinner spObjetivo;
    EditText etTema;
    RadioGroup rgModo;
    SeekBar sbPomodoros;
    TextView tvPomodoros;
    SwitchCompat swSonido;
    Button btnPlanificar;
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
        List<String> etiquetas = new ArrayList<>();
        for (Objetivo o : DatosApp.objetivos) {
            etiquetas.add(o.getEtiqueta());
        }
        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                etiquetas
        );
        adaptador.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spObjetivo.setAdapter(adaptador);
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
                if (DatosApp.objetivos.isEmpty()) {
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
                Objetivo objetivo = DatosApp.objetivos.get(
                        spObjetivo.getSelectedItemPosition()
                );
                SesionPomodoro sesion = new SesionPomodoro(
                        DatosApp.sesiones.size(),
                        objetivo,
                        tema,
                        pomodoros,
                        trabajoMin,
                        descansoMin,
                        sonido
                );
                DatosApp.sesiones.add(sesion);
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