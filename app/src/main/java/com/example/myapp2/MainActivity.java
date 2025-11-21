package com.example.myapp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button B1;
    Button B2;
    Button B3;
    Button B4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
          B1=findViewById(R.id.AJOUTER);
          B2=findViewById(R.id.MODIFIER);
          B3=findViewById(R.id.SUPPRIMER);
          B4=findViewById(R.id.AFFICHER);

          B1.setOnClickListener(new View.OnClickListener() {
              @Override
              public void onClick(View v) {
                  Intent i1=new Intent(MainActivity.this, Ajoute_Etudiant.class);
                  startActivity(i1);

              }
          });

        B2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i2=new Intent(MainActivity.this,Modifier_Etudiant.class);
                startActivity(i2);


            }
        });

        B3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i3 =new Intent(MainActivity.this,Effacer.class);
                startActivity(i3);
            }
        });

        B4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i4=new Intent(MainActivity.this, affiche_listeetudiant.class);
                startActivity(i4);

            }
        });

    }
}