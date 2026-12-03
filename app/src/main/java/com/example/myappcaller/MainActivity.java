package com.example.myappcaller;

import android.content.Intent;
import android.content.SharedPreferences;   // AJOUT 1 : classe qui sauvegarde des données
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity  {

    TextView txtbienvenue , txtnom, txtpwd ;
    EditText ednom , edpwd ;

    Button btnvalider , btnquitter ;
    Button btnconnecter;   // AJOUT 2 : variable du bouton "Rester connecté"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        //mettre un fichier xml  sur lecran
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //recuperations des composants

        txtbienvenue = findViewById(R.id.txtBienv_auth);
        //txtnom = findViewById(R.id.txtnom_auth);
        //txtpwd = findViewById(R.id.txtpwd_auth);
        ednom = findViewById(R.id.ednom_auth);
        edpwd = findViewById(R.id.edpwd_auth);
        btnvalider = findViewById(R.id.btnvalider_auth);
        btnquitter = findViewById(R.id.btnquitter_auth);

        // AJOUT 3 : on relie la variable au bouton du XML grâce à son id
        btnconnecter = findViewById(R.id.btnCnx_auth);

        // listenners
        btnquitter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MainActivity.this.finish();
            }
        });

        btnvalider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nom = ednom.getText().toString();
                String pwd = edpwd.getText().toString();
                if (nom.equalsIgnoreCase("rakia") && pwd.equals("123")){
                    Intent i = new Intent(MainActivity.this, Accueil.class);
                    i.putExtra("User", nom);
                    startActivity(i);
                }else {
                    Toast.makeText(MainActivity.this, "Valeur non valide", Toast.LENGTH_SHORT).show();
                }

            }
        });

        btnconnecter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nom = ednom.getText().toString();
                String pwd = edpwd.getText().toString();

                if (nom.equalsIgnoreCase("rakia") && pwd.equals("123")){

                    SharedPreferences sp = getSharedPreferences("mypref", MODE_PRIVATE);

                    sp.edit().putBoolean("connected", true).putString("User", nom).apply();

                    Intent i = new Intent(MainActivity.this, Accueil.class);
                    i.putExtra("User", nom);
                    startActivity(i);
                    finish();   // ferme login
                }else {
                    Toast.makeText(MainActivity.this, "Valeur non valide", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

}