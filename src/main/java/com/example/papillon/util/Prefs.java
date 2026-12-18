package com.example.papillon.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Prefs {
    private final SharedPreferences sp;
    public Prefs(Context c) { sp = c.getSharedPreferences("auth", Context.MODE_PRIVATE); }

    public void sauver(String email, String mdp, String token, long expiresAt) {
        sp.edit().putString("email", email).putString("password", mdp)
                .putString("token", token).putLong("expires_at", expiresAt)
                .putLong("derniere_connexion", System.currentTimeMillis()).apply();
    }
    public String getEmail()    { return sp.getString("email", null); }
    public String getPassword() { return sp.getString("password", null); }
    public boolean aDesIdentifiants() { return getEmail() != null && getPassword() != null; }

    public String getAuth() { return "Bearer " + sp.getString("token", ""); }

    public String getDerniereConnexion() {
        long t = sp.getLong("derniere_connexion", 0);
        return t == 0 ? "jamais"
                : new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.FRANCE).format(new Date(t));
    }
}
