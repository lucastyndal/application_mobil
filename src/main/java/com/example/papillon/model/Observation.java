package com.example.papillon.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Observation implements Serializable {
    @SerializedName(value = "idData", alternate = {"Releve"})
    private String id;
    @SerializedName("idUser") private String idUser;
    @SerializedName(value = "TypePapillon", alternate = {"butterflyId"})
    private String papillonId;
    @SerializedName("Country")   private String pays;
    @SerializedName("City")      private String ville;
    @SerializedName("Timestamp") private String timestamp;   // secondes Unix
    @SerializedName("coordinates")    private String latlng;

    public String getId() { return id; }
    public String getIdUser() { return idUser; }
    public String getPapillonId() { return papillonId; }
    public String getPays() { return pays; }
    public String getVille() { return ville; }

    public String getDate() {
        try {
            return new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.FRANCE)
                    .format(new Date(Long.parseLong(timestamp) * 1000));
        } catch (Exception e) { return ""; }
    }

    /** @return {lat, lon} ou null si absent */
    public double[] getCoords() {
        if (latlng == null || !latlng.contains(",")) return null;
        try {
            String[] p = latlng.split(",");
            return new double[]{Double.parseDouble(p[0].trim()), Double.parseDouble(p[1].trim())};
        } catch (NumberFormatException e) { return null; }
    }
}
