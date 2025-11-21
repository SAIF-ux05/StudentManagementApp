package com.example.myapp2;

import android.content.Intent;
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

public class Modifier_Etudiant extends AppCompatActivity {
    EditText Name1;
    EditText Name2;
    EditText Name3;
    EditText Name4;
    Button button10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_modifier_etudiant);


        button10 = findViewById(R.id.button10);
        Name1 = findViewById(R.id.Name1);
        Name2 = findViewById(R.id.Name2);
        Name3 = findViewById(R.id.Name3);
        Name4 = findViewById(R.id.Name4);
        Retrofit retrofit = new Retrofit.Builder()

                .baseUrl(Etud.base_URL)

                .addConverterFactory(GsonConverterFactory.create())

                .build();

        Etud myApi = retrofit.create(Etud.class);
        button10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Etudiant e = new Etudiant();
                Integer i3 = Integer.parseInt(Name3.getText().toString());
                String tp = Name2.getText().toString();
                String tn = Name1.getText().toString();
                e.setIdEtudiant(i3);
                e.setPrenomEtudiant(tp);
                e.setNomEtudiant(tn);
                Call<Etudiant> call = myApi.modifier(e,i3);
                call.enqueue(new Callback<Etudiant>() {
                    @Override
                    public void onResponse(Call<Etudiant> call, Response<Etudiant> response) {
                        Toast.makeText(getApplicationContext(), "OK", Toast.LENGTH_LONG).show();
                        Etudiant res = response.body();

                    }

                    @Override
                    public void onFailure(Call<Etudiant> call, Throwable t) {
                        Toast.makeText(getApplicationContext(), "An error has occured", Toast.LENGTH_LONG).show();

                    }
                });
            }
        });
    }
}