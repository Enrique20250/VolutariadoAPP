package com.udh.pomostudy.controller;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView
import com.udh.pomostudy.R;
import com.udh.pomostudy.model.DatosEjemplo;
import com.udh.pomostudy.view.AsignaturaAdapter;
public class AsignaturasActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asignaturas);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        RecyclerView rvAsignaturas = findViewById(R.id.rvAsignaturas);
        rvAsignaturas.setLayoutManager(new LinearLayoutManager(this));
        rvAsignaturas.setAdapter(new AsignaturaAdapter(DatosEjemplo.getAsignaturas(),
                asignatura -> {
                    Intent intent = new Intent(AsignaturasActivity.this,
                            DetalleAsignaturaActivity.class);
                    intent.putExtra("idAsignatura", asignatura.getId());   // se envía el id
                    startActivity(intent);
                }));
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
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
