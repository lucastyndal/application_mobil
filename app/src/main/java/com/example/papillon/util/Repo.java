package com.example.papillon.util;

import com.example.papillon.api.RetrofitClient;
import com.example.papillon.model.ListeObservations;
import com.example.papillon.model.ListeVilles;
import com.example.papillon.model.Observation;
import com.example.papillon.model.Ville;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Repo {
    public interface Resultat { void ok(List<Observation> l); }

    public static void toutes(Resultat cb) {
        List<Observation> total = new ArrayList<>();

        RetrofitClient.get().villes().enqueue(new Callback<ListeVilles>() {
            @Override
            public void onResponse(Call<ListeVilles> c, Response<ListeVilles> r) {
                if (!r.isSuccessful() || r.body() == null || r.body().liste == null) {
                    cb.ok(total); return;
                }
                Set<String> pays = new HashSet<>();
                for (Ville v : r.body().liste) pays.add(v.pays);

                AtomicInteger restant = new AtomicInteger(pays.size());
                if (pays.isEmpty()) { cb.ok(total); return; }

                for (String p : pays) {
                    RetrofitClient.get().parPays(p).enqueue(new Callback<ListeObservations>() {
                        @Override
                        public void onResponse(Call<ListeObservations> c2, Response<ListeObservations> r2) {
                            if (r2.isSuccessful() && r2.body() != null && r2.body().liste != null)
                                total.addAll(r2.body().liste);
                            if (restant.decrementAndGet() == 0) cb.ok(total);
                        }
                        @Override
                        public void onFailure(Call<ListeObservations> c2, Throwable t) {
                            if (restant.decrementAndGet() == 0) cb.ok(total);
                        }
                    });
                }
            }
            @Override
            public void onFailure(Call<ListeVilles> c, Throwable t) { cb.ok(total); }
        });
    }
}
