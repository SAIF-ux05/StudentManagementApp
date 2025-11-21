package com.example.myapp2;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Ajoute_Etudiant extends AppCompatActivity {
    EditText prenom;
    EditText nom;
    EditText ID;
    Button B2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ajoute_etudiant);


        B2=findViewById(R.id.button);
        prenom=findViewById(R.id.editTextprenom);
        nom=findViewById(R.id.editTextnom);
        ID=findViewById(R.id.editTextid);
        Retrofit retrofit = new Retrofit.Builder()

                .baseUrl(Etud.base_URL)

                .addConverterFactory(GsonConverterFactory.create())

                .build();

        Etud myApi = retrofit.create(Etud.class);
        B2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Etudiant e=new Etudiant();
                Integer i2=Integer.parseInt(ID.getText().toString());
                String tp=prenom.getText().toString();
                String tn=nom.getText().toString();
                e.setIdEtudiant(i2);
                e.setPrenomEtudiant(tp);
                e.setNomEtudiant(tn);
                Call<Etudiant> call= myApi.ajoutEtudiant(e);
                call.enqueue(new Callback<Etudiant>() {
                    @Override
                    public void onResponse(Call<Etudiant> call, Response<Etudiant> response) {
                        Toast.makeText(getApplicationContext(), "OK", Toast.LENGTH_LONG).show();
                        Etudiant res=response.body();

                    }

                    @Override
                    public void onFailure(Call<Etudiant> call, Throwable t) {
                        Toast.makeText(getApplicationContext(), "An error has occured", Toast.LENGTH_LONG).show();

                    }
                });
            }
        });


    }}



