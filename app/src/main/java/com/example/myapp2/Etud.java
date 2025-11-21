package com.example.myapp2;


import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.DELETE;
import retrofit2.http.Path;
public interface Etud {
    String base_URL="http://10.0.2.2:8091/";

    @GET("etudiant/liste/")
    Call<List<Etudiant>> affichageListe();

    @POST("etudiant/liste/")
    Call<Etudiant> ajoutEtudiant(@Body Etudiant e1);


    @PUT("etudiant/liste/{id}")
    Call<Etudiant> modifier(@Body Etudiant etudiant , @Path("id")int id);

    @DELETE("etudiant/liste/{id}")
    Call<Etudiant> supprimer(@Path("id")int id);
}

