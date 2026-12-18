package com.example.papillon.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ListeObservations {
    @SerializedName("liste") public List<Observation> liste;
}
