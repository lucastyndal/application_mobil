package com.example.papillon.ui;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.papillon.R;
import com.example.papillon.api.RetrofitClient;
import com.example.papillon.model.MessageResponse;
import com.example.papillon.model.NouvelleObservation;
import com.example.papillon.util.LocationHelper;
import com.example.papillon.util.Prefs;

import retrofit2.Call;
import retrofit2.Response;

public class NouvelleObservationActivity extends AppCompatActivity {

    private double lat, lon;
    private boolean positionOk = false;
    private TextView tvPosition;


    private final ActivityResultLauncher<String> permission =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), ok -> {
                if (ok) recupererPosition();
                else Toast.makeText(this, "Permission GPS refusée", Toast.LENGTH_SHORT).show();
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nouvelle_observation);

        int idPapillon = getIntent().getIntExtra("papillonId", -1);
        String nom = getIntent().getStringExtra("papillonNom");
        ((TextView) findViewById(R.id.tvEspece)).setText(nom != null ? nom : "Espèce " + idPapillon);
        tvPosition = findViewById(R.id.tvPosition);
        tvPosition.setText("Recherche de la position, patiente quelques secondes...");

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) recupererPosition();
        else permission.launch(Manifest.permission.ACCESS_FINE_LOCATION);

        findViewById(R.id.btnEnvoyer).setOnClickListener(v -> envoyer(idPapillon));
    }

    private void recupererPosition() {
        LocationHelper.position(this, new LocationHelper.Callback() {
            @Override public void onPosition(double la, double lo) {
                findViewById(R.id.btnEnvoyer).setEnabled(true);
                lat = la; lon = lo; positionOk = true;
                tvPosition.setText("Position : " + la + ", " + lo);
            }
            @Override public void onErreur() {
                tvPosition.setText("Position indisponible");
            }
        });
    }

    private void envoyer(int idPapillon) {
        if (!positionOk) {
            Toast.makeText(this, "Position non disponible", Toast.LENGTH_SHORT).show();
            return;
        }
        String txt = ((EditText) findViewById(R.id.etNombre)).getText().toString().trim();
        int nombre = txt.isEmpty() ? 1 : Integer.parseInt(txt);

        NouvelleObservation o = new NouvelleObservation(idPapillon, nombre, lat, lon);
        RetrofitClient.get().creer(new Prefs(this).getAuth(), o)
                .enqueue(new retrofit2.Callback<MessageResponse>() {
                    @Override
                    public void onResponse(Call<MessageResponse> c, Response<MessageResponse> r) {
                        Toast.makeText(NouvelleObservationActivity.this,
                                r.isSuccessful() ? "Observation enregistrée" : "Échec (" + r.code() + ")",
                                Toast.LENGTH_SHORT).show();
                        if (r.isSuccessful()) finish();
                    }
                    @Override
                    public void onFailure(Call<MessageResponse> c, Throwable t) {
                        Toast.makeText(NouvelleObservationActivity.this, "Erreur réseau",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}