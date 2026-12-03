package com.example.myappcaller;

import android.content.Intent;          // AJOUT 1 : pour ouvrir la page Ajouter
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;               // AJOUT 1 : pour écouter le clic sur le bouton +
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class Afficher extends AppCompatActivity {

    TextView txtaff;
    EditText edrech ;
    RecyclerView rvnom_aff;
    MyRecyclerContactAdapter adapter;
    View btnajout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afficher);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtaff = findViewById(R.id.txtaff_aff);
        edrech = findViewById(R.id.edrech_aff);
        rvnom_aff = findViewById(R.id.rvnom_aff);

        btnajout = findViewById(R.id.btnajout_aff);

        //affichage des donnees

        //ArrayAdapter ad = new ArrayAdapter(Afficher.this, android.R.layout.simple_list_item_1,Accueil.data);

        //MyContactAdapter ad = new MyContactAdapter(Afficher.this,Accueil.data);


        adapter=new MyRecyclerContactAdapter(Afficher.this,
                Accueil.data);
        rvnom_aff.setAdapter(adapter);
        edrech.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        //layoutLManager
        /*LinearLayoutManager manager=new LinearLayoutManager((Afficher.this,
                LinearLayoutManager.VERTICAL,false);*/


        GridLayoutManager manager =new GridLayoutManager(
                Afficher.this,1,
                GridLayoutManager.VERTICAL,
                false);


        rvnom_aff.setLayoutManager(manager);

        btnajout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(Afficher.this, Ajouter.class);
                startActivity(i);
            }
        });

    }


    @Override
    protected void onResume() {
        super.onResume();
        adapter = new MyRecyclerContactAdapter(Afficher.this, Accueil.data);
        rvnom_aff.setAdapter(adapter);
        adapter.filter(edrech.getText().toString());
    }
}
