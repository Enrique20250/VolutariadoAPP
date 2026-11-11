package com.udh.pomostudy.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.pomostudy.R;
import com.udh.pomostudy.model.DatosApp;
import com.udh.pomostudy.view.SesionAdapter;

public class SesionesActivity extends AppCompatActivity {
    SesionAdapter adaptador;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sesiones);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        adaptador = new SesionAdapter(DatosApp.sesiones, sesion -> {
            if (sesion.isFinalizada()) {
                Toast.makeText(
                        SesionesActivity.this,
                        R.string.msg_sesion_ya_finalizada,
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
            Intent intent = new Intent(
                    SesionesActivity.this,
                    RegistrarTiempoActivity.class
            );
            intent.putExtra("idSesion", sesion.getId());
            startActivity(intent);
        });
        RecyclerView rvSesiones = findViewById(R.id.rvSesiones);
        rvSesiones.setLayoutManager(new LinearLayoutManager(this));
        rvSesiones.setAdapter(adaptador);
        Button btnNuevaSesion = findViewById(R.id.btnNuevaSesion);
        btnNuevaSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(
                        SesionesActivity.this,
                        PlanificarSesionActivity.class
                ));
            }
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        adaptador.notifyDataSetChanged();
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}