package com.example.papillon.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    private static ApiService service;

    public static ApiService get() {
        if (service == null) {
            service = new Retrofit.Builder()
                    .baseUrl("https://daviddurand.info/D228/butterfly/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                    .create(ApiService.class);
        }
        return service;
    }

}
