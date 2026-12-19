package com.example.papillon.util;

import android.annotation.SuppressLint;
import android.content.Context;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;

public class LocationHelper {
    public interface Callback { void onPosition(double lat, double lon); void onErreur(); }

    @SuppressLint("MissingPermission")  // la permission est demandée avant l'appel
    public static void position(Context ctx, Callback cb) {
        FusedLocationProviderClient client =
                LocationServices.getFusedLocationProviderClient(ctx);
        client.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
                .addOnSuccessListener(loc -> {
                    if (loc != null) cb.onPosition(loc.getLatitude(), loc.getLongitude());
                    else cb.onErreur();
                })
                .addOnFailureListener(e -> cb.onErreur());
    }
}
