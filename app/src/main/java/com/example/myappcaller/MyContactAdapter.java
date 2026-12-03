package com.example.myappcaller;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class MyContactAdapter extends BaseAdapter {

    Context con;
    ArrayList<Contact> data;
    MyContactAdapter(Context con , ArrayList<Contact> data ){
        this.con = con ;
        this .data= data ;
    }

    @Override
    public int getCount() {
        //retourne le nombre de view a creer
        return data.size();
    }

    @Override
    public Object getItem(int i) {
        return null;
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public View getView(int position, View view, ViewGroup viewGroup) {
        //comment convertir un code xml en code java

        //cretaion d'un view : holder
        LayoutInflater inf = LayoutInflater.from(con);
        View v = inf.inflate(R.layout.view_contact,null);//convertir xml to java : parsing xml

        //recuperation des views/ holders
        TextView tvnom = v.findViewById(R.id.tvnom_contact);
        TextView tvpseudo = v.findViewById(R.id.tvpseudo_contact);
        TextView tvnumero = v.findViewById(R.id.tvnumero_contact);
        ImageView imgCall = v.findViewById(R.id.imgview_call_contact);
        ImageView imgEdit = v.findViewById(R.id.imgview_edit_contact);
        ImageView imgDelete = v.findViewById(R.id.imgview_delete_contact);

        //affectation des holders
        Contact c = data.get(position);
        tvnom.setText(c.nom);
        tvpseudo.setText(c.pseudo);
        tvnumero.setText(c.numero);

        //Event
        imgCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent i = new Intent();
                i.setAction(Intent.ACTION_DIAL);//numerotation : appel direct ==> permission
                i.setData(Uri.parse("tel:"+c.numero));
                con.startActivity(i);
            }
        });

        imgDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //pour la confirmatio  de suppression
                AlertDialog.Builder alert=new AlertDialog.Builder(con);
                alert.setTitle("suppression");
                alert.setMessage("Confirmer la suppression?");
                alert.setPositiveButton("Confirmer", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        //supprimer de la base de donnee , si c bn alors : =>
                        data.remove(position);
                        notifyDataSetChanged();// maj : refresh
                    }
                });
                alert.setNegativeButton("Annuler", null);
                alert.setNeutralButton("Fermer", null);
                alert.show();




            }
        });


        return v;
    }
}