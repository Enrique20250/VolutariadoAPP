package com.udh.pomostudy.controller;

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
import com.udh.pomostudy.model.DatosApp;
import com.udh.pomostudy.model.SesionPomodoro;

public class RegistrarTiempoActivity extends AppCompatActivity {
    TextView tvInfoSesion;
    EditText etMinutos;
    CheckBox cbCompleto;
    Button btnRegistrar, btnCancelar;
    SesionPomodoro sesion;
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
        int id = getIntent().getIntExtra("idSesion", -1);
        sesion = DatosApp.getSesionPorId(id);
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
        etMinutos.setText(
                String.valueOf(sesion.getMinutosPlanificados())
        );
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
                sesion.finalizar(
                        minutosReales,
                        cbCompleto.isChecked()
                );
                Toast.makeText(
                        RegistrarTiempoActivity.this,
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
        });
        btnCancelar.setOnClickListener(new View.OnClickListener() {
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