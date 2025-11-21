package com.example.myapp2;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class affiche_listeetudiant extends AppCompatActivity {

    RecyclerView rv;
    GgAdapter adapter;
    List<Etudiant> lst;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_affiche_listeetudiant);

        rv = findViewById(R.id.rv1);
        rv.setLayoutManager(new LinearLayoutManager(this));

        rv.setAdapter(adapter);
        Retrofit retrofit = new Retrofit.Builder()

                .baseUrl(Etud.base_URL)

                .addConverterFactory(GsonConverterFactory.create())

                .build();

        Etud myApi = retrofit.create(Etud.class);
        Call<List<Etudiant>> call=myApi.affichageListe();
        call.enqueue(new Callback<List<Etudiant>>() {
            @Override
            public void onResponse(Call<List<Etudiant>> call, Response<List<Etudiant>> response) {
                lst=response.body();
                adapter=new GgAdapter(affiche_listeetudiant.this,lst);
                rv.setAdapter(adapter);
            }

            @Override
            public void onFailure(Call<List<Etudiant>> call, Throwable t) {

            }
        });

    }
}