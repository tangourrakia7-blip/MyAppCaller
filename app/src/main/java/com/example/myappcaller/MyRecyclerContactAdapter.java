package com.example.myappcaller;

import android.Manifest;                          // AJOUT 1 : pour nommer la permission CALL_PHONE
import android.app.Activity;                      // AJOUT 1 : pour demander la permission depuis l'écran
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;         // AJOUT 1 : pour tester si la permission est accordée
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;                      // AJOUT 1 : pour afficher un message

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;          // AJOUT 1 : pour demander la permission
import androidx.core.content.ContextCompat;       // AJOUT 1 : pour vérifier la permission
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Locale;

public class MyRecyclerContactAdapter extends RecyclerView.Adapter<MyRecyclerContactAdapter.MyViewHolder>{
    Context con;
    ArrayList<Contact> data;
    private final ArrayList<Contact> allContacts;
    private String currentQuery = "";

    public MyRecyclerContactAdapter(Context con, ArrayList<Contact> data) {
        this.con = con;
        this.allContacts = data;
        this.data = new ArrayList<>(data);
    }

    public void filter(String query) {
        currentQuery = query.trim().toLowerCase(Locale.ROOT);
        data.clear();
        for (Contact contact : allContacts) {
            if (currentQuery.isEmpty() || matches(contact.nom) || matches(contact.pseudo)
                    || matches(contact.numero)) {
                data.add(contact);
            }
        }
        notifyDataSetChanged();
    }

    private boolean matches(String value) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(currentQuery);
    }

    @NonNull
    @Override
    public MyRecyclerContactAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Creation des views
        LayoutInflater inf = LayoutInflater.from(con);
        View v = inf.inflate(R.layout.view_contact,null);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyRecyclerContactAdapter.MyViewHolder holder, int position) {
        //Affectation des holders lors de defilement

        //affectation des holders
        Contact c = data.get(position);
        holder.tvnom.setText(c.nom);
        holder.tvpseudo.setText(c.pseudo);
        holder.tvnumero.setText(c.numero);
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        //represente les fichiers view_contact

        TextView tvnom , tvpseudo,tvnumero;
        ImageView imgEdit , imgDelete , imgCall;
        public MyViewHolder(@NonNull View v) {
            super(v);

            //recuperation des views/ holders
            tvnom = v.findViewById(R.id.tvnom_contact);
            tvpseudo = v.findViewById(R.id.tvpseudo_contact);
            tvnumero = v.findViewById(R.id.tvnumero_contact);
            imgCall = v.findViewById(R.id.imgview_call_contact);
            imgEdit = v.findViewById(R.id.imgview_edit_contact);
            imgDelete = v.findViewById(R.id.imgview_delete_contact);


            //Event
            imgCall.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    //indice de la position selectionnée
                    int indice=getAdapterPosition();
                    if (indice == RecyclerView.NO_POSITION) return;
                    Contact selectedContact=data.get(indice);

                    if (ContextCompat.checkSelfPermission(con, Manifest.permission.CALL_PHONE)
                            == PackageManager.PERMISSION_GRANTED) {

                        Intent i = new Intent();
                        i.setAction(Intent.ACTION_CALL);
                        i.setData(Uri.parse("tel:"+selectedContact.numero));
                        con.startActivity(i);

                    } else {
                        ActivityCompat.requestPermissions((Activity) con,
                                new String[]{Manifest.permission.CALL_PHONE}, 1);
                        Toast.makeText(con, "Autorisez l'appel, puis recliquez sur l'icône", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            imgDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    int indice=getAdapterPosition();
                    if (indice == RecyclerView.NO_POSITION) return;
                    Contact contactASupprimer = data.get(indice);

                    //pour la confirmatio  de suppression
                    AlertDialog.Builder alert=new AlertDialog.Builder(con);
                    alert.setTitle("suppression");
                    alert.setMessage("Confirmer la suppression?");
                    alert.setPositiveButton("Confirmer", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {


                            ContactManager manager = new ContactManager(con);
                            manager.ouvrir();
                            manager.supprimer(contactASupprimer.numero);

                            allContacts.remove(contactASupprimer);
                            filter(currentQuery);

                        }
                    });
                    alert.setNegativeButton("Annuler", null);
                    alert.setNeutralButton("Fermer", null);
                    alert.show();




                }
            });

            imgEdit.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    AlertDialog.Builder alert=new AlertDialog.Builder(con);
                    alert.setTitle("Edition");
                    alert.setMessage("Modifier les infos");

                    LayoutInflater inf=LayoutInflater.from(con);
                    View vd=inf.inflate(R.layout.view_dialog,null);
                    alert.setView(vd);

                    EditText edNom = vd.findViewById(R.id.ed_nom_dialog);
                    EditText edPseudo = vd.findViewById(R.id.ed_pseudo_dialog);
                    EditText edNumero = vd.findViewById(R.id.ed_numero_dialog);

                    int indice =getAdapterPosition();
                    if (indice == RecyclerView.NO_POSITION) return;
                    Contact selectedContact=data.get(indice);

                    edNom.setText(selectedContact.nom);
                    edPseudo.setText(selectedContact.pseudo);
                    edNumero.setText(selectedContact.numero);

                    alert.setPositiveButton("confirmer", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {

                            String ancienNumero = selectedContact.numero;

                            String nouveauNom = edNom.getText().toString();
                            String nouveauPseudo = edPseudo.getText().toString();
                            String nouveauNum = edNumero.getText().toString();

                            ContactManager manager = new ContactManager(con);
                            manager.ouvrir();

                            manager.modifier(ancienNumero,nouveauPseudo,nouveauNom,nouveauNum);

                            selectedContact.nom = nouveauNom;
                            selectedContact.pseudo = nouveauPseudo;
                            selectedContact.numero = nouveauNum;

                            filter(currentQuery);

                        }
                    });
                    alert.setNegativeButton("annuler",null);
                    alert.setNeutralButton("fermer",null);
                    alert.show();
                }
            });

        }
    }
}
