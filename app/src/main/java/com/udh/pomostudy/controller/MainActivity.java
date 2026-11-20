package com.udh.pomostudy.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.udh.pomostudy.R;

public class MainActivity extends AppCompatActivity {
    Button btnIrAsignaturas, btnIrObjetivos, btnIrPlanificar,
            btnIrSesiones, btnIrReportes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        btnIrAsignaturas = findViewById(R.id.btnIrAsignaturas);
        btnIrObjetivos = findViewById(R.id.btnIrObjetivos);
        btnIrPlanificar = findViewById(R.id.btnIrPlanificar);
        btnIrSesiones = findViewById(R.id.btnIrSesiones);
        btnIrReportes = findViewById(R.id.btnIrReportes);
        btnIrAsignaturas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, AsignaturasActivity.class));
            }
        });
        btnIrObjetivos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, ObjetivosActivity.class));
            }
        });
        btnIrPlanificar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, PlanificarSesionActivity.class));
            }
        });
        btnIrSesiones.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, SesionesActivity.class));
            }
        });
        btnIrReportes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, ReportesActivity.class));
            }
        });
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_asignaturas) {
            startActivity(new Intent(MainActivity.this, AsignaturasActivity.class));
            return true;

        } else if (id == R.id.action_objetivos) {
            startActivity(new Intent(MainActivity.this, ObjetivosActivity.class));
            return true;

        } else if (id == R.id.action_planificar) {
            startActivity(new Intent(MainActivity.this, PlanificarSesionActivity.class));
            return true;

        } else if (id == R.id.action_sesiones) {
            startActivity(new Intent(MainActivity.this, SesionesActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}