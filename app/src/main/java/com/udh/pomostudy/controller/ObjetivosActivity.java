package com.udh.pomostudy.controller;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.pomostudy.R;
import com.udh.pomostudy.model.DatosApp;
import com.udh.pomostudy.view.ObjetivoAdapter;

public class ObjetivosActivity extends AppCompatActivity {
    ObjetivoAdapter adaptador;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_objetivos);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        adaptador = new ObjetivoAdapter(DatosApp.objetivos);
        RecyclerView rvObjetivos = findViewById(R.id.rvObjetivos);
        rvObjetivos.setLayoutManager(new LinearLayoutManager(this));
        rvObjetivos.setAdapter(adaptador);
        Button btnNuevoObjetivo = findViewById(R.id.btnNuevoObjetivo);
        btnNuevoObjetivo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(
                        ObjetivosActivity.this,
                        ObjetivoActivity.class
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