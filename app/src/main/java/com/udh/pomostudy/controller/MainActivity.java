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
    Button btnIrRegistro, btnIrAsignaturas, btnIrPlanificar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        btnIrRegistro = findViewById(R.id.btnIrRegistro);
        btnIrAsignaturas = findViewById(R.id.btnIrAsignaturas);
        btnIrPlanificar = findViewById(R.id.btnIrPlanificar);
        btnIrRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, RegistroAsignaturaActivity.class));
            }
        });
        btnIrAsignaturas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, AsignaturasActivity.class));
            }
        });
        btnIrPlanificar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, PlanificarSesionActivity.class));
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

        if (id == R.id.action_registrar) {
            startActivity(new Intent(MainActivity.this, RegistroAsignaturaActivity.class));
            return true;
        } else if (id == R.id.action_asignaturas) {
            startActivity(new Intent(MainActivity.this, AsignaturasActivity.class));
            return true;
        } else if (id == R.id.action_planificar) {
            startActivity(new Intent(MainActivity.this, PlanificarSesionActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
