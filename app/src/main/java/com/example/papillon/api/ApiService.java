package com.example.papillon.api;



import com.example.papillon.model.Identifiants;
import com.example.papillon.model.Inscription;
import com.example.papillon.model.ListeObservations;
import com.example.papillon.model.ListeVilles;
import com.example.papillon.model.LoginResponse;
import com.example.papillon.model.MessageResponse;
import com.example.papillon.model.NouvelleObservation;
import com.example.papillon.model.Papillon;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {
    @GET("./")
    Call<List<Papillon>> getPapillons();

    @POST("auth/register")
    Call<MessageResponse> register(@Body Inscription i);

    @POST("auth/login")
    Call<LoginResponse> login(@Body Identifiants i);

    @POST("observation")
    Call<MessageResponse> creer(@Header("Authorization") String token,
                                @Body NouvelleObservation o);

    @GET("mes-observations")
    Call<ListeObservations> mesObservations(@Header("Authorization") String token);

    @GET("liste-villes")
    Call<ListeVilles> villes();

    @GET("liste-par-ville/{ville}")
    Call<ListeObservations> parVille(@Path("ville") String ville);

    @GET("liste-par-pays/{pays}")
    Call<ListeObservations> parPays(@Path("pays") String pays);
}
