package com.example.papillon.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.papillon.model.LoginResponse;
import com.example.papillon.model.MessageResponse;

import com.example.papillon.R;
import com.example.papillon.api.RetrofitClient;
import com.example.papillon.model.Identifiants;
import com.example.papillon.model.Inscription;
import com.example.papillon.util.Prefs;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {
    private EditText etNom, etEmail, etMdp;
    private Prefs prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        prefs = new Prefs(this);
        etNom = findViewById(R.id.etNom);
        etEmail = findViewById(R.id.etEmail);
        etMdp = findViewById(R.id.etMdp);
        ((TextView) findViewById(R.id.tvDerniere))
                .setText("Dernière connexion : " + prefs.getDerniereConnexion());

        findViewById(R.id.btnConnexion).setOnClickListener(v ->
                connexion(etEmail.getText().toString().trim(), etMdp.getText().toString()));
        findViewById(R.id.btnInscription).setOnClickListener(v -> inscription());

        if (prefs.aDesIdentifiants()) {            // reconnexion automatique
            etEmail.setText(prefs.getEmail());
            etMdp.setText(prefs.getPassword());
        }
    }

    private void inscription() {
        String nom = etNom.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String mdp = etMdp.getText().toString();
        RetrofitClient.get().register(new Inscription(nom, email, mdp))
                .enqueue(new Callback<MessageResponse>() {
                    @Override public void onResponse(Call<MessageResponse> c, Response<MessageResponse> r) {
                        if (r.isSuccessful()) connexion(email, mdp);
                        else toast("Inscription refusée (" + r.code() + ")");
                    }
                    @Override public void onFailure(Call<MessageResponse> c, Throwable t) {
                        toast("Erreur réseau");
                    }
                });
    }

    private void connexion(String email, String mdp) {
        RetrofitClient.get().login(new Identifiants(email, mdp))
                .enqueue(new Callback<LoginResponse>() {
                    @Override public void onResponse(Call<LoginResponse> c, Response<LoginResponse> r) {
                        if (r.isSuccessful() && r.body() != null) {
                            prefs.sauver(email, mdp, r.body().getToken(), r.body().getExpiresAt());
                            startActivity(new Intent(LoginActivity.this, MainActivity.class));
                            finish();
                        } else toast("Connexion refusée (" + r.code() + ")");
                    }
                    @Override public void onFailure(Call<LoginResponse> c, Throwable t) {
                        toast("Erreur réseau");
                    }
                });
    }

    private void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_SHORT).show(); }

}