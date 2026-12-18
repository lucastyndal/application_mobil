package com.example.papillon.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.papillon.R;
import com.example.papillon.model.Observation;
import com.example.papillon.util.Repo;

import java.util.ArrayList;
import java.util.List;

public class ObservationsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_observations);

        ListView lv = findViewById(R.id.lvObservations);
        List<String> lignes = new ArrayList<>();
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lignes);
        lv.setAdapter(adapter);

        Repo.toutes(liste -> {
            for (Observation o : liste) {
                lignes.add(o.getDate() + " - " + o.getVille()
                        + " (" + o.getPays() + ") - papillon " + o.getPapillonId());
            }
            adapter.notifyDataSetChanged();
        });
    }
}