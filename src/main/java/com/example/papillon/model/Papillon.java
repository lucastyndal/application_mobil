package com.example.papillon.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Papillon implements Serializable{
    @SerializedName("id")    private int id;
    @SerializedName("nom")   private String nom;
    @SerializedName("image") private String image;
    @SerializedName("texte") private String texte;

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getImage() { return image; }
    public String getTexte() { return texte; }

    public String getImageUrl() {
        return "https://daviddurand.info/D228/butterfly/" + image;
    }
}
