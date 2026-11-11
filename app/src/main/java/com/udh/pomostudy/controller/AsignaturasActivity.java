package com.udh.pomostudy.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.pomostudy.R;
import com.udh.pomostudy.model.DatosApp;
import com.udh.pomostudy.view.AsignaturaAdapter;

public class AsignaturasActivity extends AppCompatActivity {
    AsignaturaAdapter adaptador;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_asignaturas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        adaptador = new AsignaturaAdapter(DatosApp.asignaturas, asignatura -> {
            Intent intent = new Intent(AsignaturasActivity.this, DetalleAsignaturaActivity.class);
            intent.putExtra("idAsignatura", asignatura.getId());
            startActivity(intent);
        });
        RecyclerView rvAsignaturas = findViewById(R.id.rvAsignaturas);
        rvAsignaturas.setLayoutManager(new LinearLayoutManager(this));
        rvAsignaturas.setAdapter(adaptador);

        Button btnNuevaAsignatura = findViewById(R.id.btnNuevaAsignatura);
        btnNuevaAsignatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AsignaturasActivity.this,
                        RegistroAsignaturaActivity.class));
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
