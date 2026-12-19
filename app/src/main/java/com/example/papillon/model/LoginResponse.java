package com.example.papillon.model;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {
    @SerializedName("token")      private String token;
    @SerializedName("expires_at") private long expiresAt;
    public String getToken() { return token; }
    public long getExpiresAt() { return expiresAt; }
}
