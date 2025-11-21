package com.example.myapp2;


import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Effacer extends AppCompatActivity {
    EditText Del;
    Button DelButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_effacer);


        Del = findViewById(R.id.Del);
        DelButton = findViewById(R.id.DelButton);
        Retrofit retrofit = new Retrofit.Builder()

                .baseUrl(Etud.base_URL)

                .addConverterFactory(GsonConverterFactory.create())

                .build();
        Etud myApi = retrofit.create(Etud.class);

        DelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Call<Etudiant> call=myApi.supprimer(Integer.parseInt(Del.getText().toString()));
                call.enqueue(new Callback<Etudiant>() {
                    @Override
                    public void onResponse(Call<Etudiant> call, Response<Etudiant> response) {
                        if(response.isSuccessful()){
                            Toast.makeText(getApplicationContext(), "OK", Toast.LENGTH_LONG).show();
                        }



                    }

                    @Override
                    public void onFailure(Call<Etudiant> call, Throwable t) {
                        Toast.makeText(getApplicationContext(), "An error has occured", Toast.LENGTH_LONG).show();
                        Log.w("tanena", "onFailure: "+t.getMessage() );

                    }
                });
            }
        });



    }
}