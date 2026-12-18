package com.example.papillon.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.papillon.R;
import com.example.papillon.model.Papillon;
import com.example.papillon.api.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rv = findViewById(R.id.rvPapillons);
        rv.setLayoutManager(new LinearLayoutManager(this));
        PapillonAdapter adapter = new PapillonAdapter(p ->{
            Intent i = new Intent(MainActivity.this, DetailActivity.class);
            i.putExtra("papillon", p);   // Papillon est Serializable
            startActivity(i);
        });
        rv.setAdapter(adapter);
        findViewById(R.id.btnObserver).setOnClickListener(v -> {
                    Intent i = new Intent(MainActivity.this, ObservationsActivity.class);
                    startActivity(i);
                });

        RetrofitClient.get().getPapillons().enqueue(new Callback<List<Papillon>>() {
            @Override
            public void onResponse(Call<List<Papillon>> call, Response<List<Papillon>> r) {
                if (r.isSuccessful() && r.body() != null) adapter.setData(r.body());
                else Toast.makeText(MainActivity.this, "Erreur " + r.code(), Toast.LENGTH_SHORT).show();
            }
            @Override
            public void onFailure(Call<List<Papillon>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Erreur réseau", Toast.LENGTH_SHORT).show();
            }
        });
    }
}