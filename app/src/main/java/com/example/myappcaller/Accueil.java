package com.example.myappcaller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import android.content.SharedPreferences;
public class Accueil extends AppCompatActivity {

    TextView txtacceuil ;
    Button btnajouter , btnafficher , btndeconnexion; ;
    Button btnfermer;

    //lien entre la base de données et l’écran
    public static ArrayList<Contact> data = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_accueil);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtacceuil = findViewById(R.id.txtaccueil_acc);


        //btnajouter = findViewById(R.id.btnajouter_acc);

        btnafficher = findViewById(R.id.btnafficher_acc);

        btndeconnexion = findViewById(R.id.btndeconnexion_acc);
        btnfermer = findViewById(R.id.btnFermer_acc);

        ContactManager manager = new ContactManager(Accueil.this);
        manager.ouvrir();
        data = manager.getAllContact();

        Intent x = this.getIntent();
        Bundle b = x.getExtras();
        String u = b.getString("User");

        txtacceuil.setText("Accueil de Mme " + u  );

        /*
        btnajouter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(Accueil.this, Ajouter.class);
                startActivity(i);
            }
        });
        */

        btnafficher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(Accueil.this, Afficher.class);
                startActivity(i);
            }
        });

        btndeconnexion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // on remet "connected" à false dans le fichier de sauvegarde
                SharedPreferences sp = getSharedPreferences("mypref", MODE_PRIVATE);
                sp.edit().putBoolean("connected", false).apply();

                // retour à l'écran de login
                startActivity(new Intent(Accueil.this, MainActivity.class));
                finish();
            }
        });

        btnfermer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // ferme toute l'application (toutes les activités ouvertes)
                finishAffinity();
            }
        });
    }
}
