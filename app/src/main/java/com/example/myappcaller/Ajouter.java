package com.example.myappcaller;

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

public class Ajouter extends AppCompatActivity {

    TextView txtajout;
    EditText ednom , edpseudo , edpwd;
    Button btnvalider , btnannuler ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ajouter);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtajout = findViewById(R.id.txtajout_ajout);
        ednom = findViewById(R.id.ednom_ajout);
        edpseudo = findViewById(R.id.edpseudo_ajout);
        edpwd = findViewById(R.id.edpwd_ajout);
        btnvalider = findViewById(R.id.btnvalider_ajout);
        btnannuler = findViewById(R.id.btnannuler_ajout);

        btnannuler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Ajouter.this.finish();
            }
        });

        btnvalider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nom = ednom.getText().toString();
                String pseudo = edpseudo.getText().toString();
                String numero = edpwd.getText().toString();

                // le nom doit être alphabétique
                if (!nom.matches("[a-zA-ZÀ-ÿ ]+")) {
                    ednom.setError("Le nom doit contenir uniquement des lettres");
                    return; // on s'arrête ici : rien n'est enregistré
                }

                //  le pseudo doit être alphanumérique
                if (!pseudo.matches("[a-zA-Z0-9]+")) {
                    edpseudo.setError("Le pseudo doit contenir uniquement des lettres et des chiffres");
                    return;
                }

                // le numéro (clé primaire) ne doit pas être vide
                if (numero.trim().isEmpty()) {
                    edpwd.setError("Le numéro est obligatoire");
                    return;
                }

                //sauvegarde dans la bdd SQlite

                ContactManager manager = new ContactManager(Ajouter.this);
                manager.ouvrir();

                long resultat = manager.ajout(nom , pseudo , numero);

                if (resultat == -1) {
                    edpwd.setError("Ce numéro existe déjà");
                    Toast.makeText(Ajouter.this, "Numéro déjà utilisé", Toast.LENGTH_SHORT).show();
                    return;
                }

                Accueil.data=manager.getAllContact();

                /*Contact c = new Contact(nom,pseudo,numero);
                Accueil.data.add(c);*/
                Toast.makeText(Ajouter.this,"done",Toast.LENGTH_SHORT).show();
            }
        });




    }
}