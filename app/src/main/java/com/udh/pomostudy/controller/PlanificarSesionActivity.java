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
import com.udh.pomostudy.model.Asignatura;
import com.udh.pomostudy.model.DatosEjemplo;
import java.util.ArrayList;
import java.util.List;
public class PlanificarSesionActivity extends AppCompatActivity {
    Spinner spAsignatura;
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
        spAsignatura = findViewById(R.id.spAsignatura);
        etTema = findViewById(R.id.etTema);
        rgModo = findViewById(R.id.rgModo);
        sbPomodoros = findViewById(R.id.sbPomodoros);
        tvPomodoros = findViewById(R.id.tvPomodoros);
        swSonido = findViewById(R.id.swSonido);
        btnPlanificar = findViewById(R.id.btnPlanificar);
        List<String> nombres = new ArrayList<>();
        for (Asignatura a : DatosEjemplo.getAsignaturas()) {
            nombres.add(a.getNombre());
        }
        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, nombres);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spAsignatura.setAdapter(adaptador);
        tvPomodoros.setText(getString(R.string.fmt_pomodoros, sbPomodoros.getProgress() + 1));
        sbPomodoros.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvPomodoros.setText(getString(R.string.fmt_pomodoros, progress + 1));
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });
        btnPlanificar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String asignatura = spAsignatura.getSelectedItem().toString();
                String tema = etTema.getText().toString().trim();
                int pomodoros = sbPomodoros.getProgress() + 1;
                boolean sonido = swSonido.isChecked();
                if (tema.isEmpty()) {
                    Toast.makeText(PlanificarSesionActivity.this,
                            R.string.msg_complete_tema, Toast.LENGTH_SHORT).show();
                    return;
                }
                int trabajoMin;
                int descansoMin;
                if (rgModo.getCheckedRadioButtonId() == R.id.rbClasico) {
                    trabajoMin = 25;
                    descansoMin = 5;
                } else {
                    trabajoMin = 50;
                    descansoMin = 10;
                }
                Intent intent = new Intent(PlanificarSesionActivity.this,
                        ResumenSesionActivity.class);
                intent.putExtra("asignatura", asignatura);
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
