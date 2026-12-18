package com.example.papillon.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.papillon.R;
import com.example.papillon.model.Papillon;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Papillon p = (Papillon) getIntent().getSerializableExtra("papillon");
        if (p == null) {
            finish();
            return;
        }

        ((TextView) findViewById(R.id.tvNom)).setText(p.getNom());
        ((TextView) findViewById(R.id.tvTexte)).setText(p.getTexte());
        Glide.with(this).load(p.getImageUrl())
                .into((ImageView) findViewById(R.id.ivPapillon));

        findViewById(R.id.btnObserver).setOnClickListener(v -> {
            Intent i = new Intent(DetailActivity.this, NouvelleObservationActivity.class);
            i.putExtra("papillonId", p.getId());
            i.putExtra("papillonNom", p.getNom());
            startActivity(i);
        });
    }
}