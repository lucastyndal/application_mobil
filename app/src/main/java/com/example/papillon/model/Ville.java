package com.example.papillon.model;

import com.google.gson.annotations.SerializedName;

public class Ville {
    @SerializedName("Country") public String pays;
    @SerializedName("City")    public String ville;
}
