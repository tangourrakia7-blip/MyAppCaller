package com.example.myappcaller;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

public class ContactManager {
    SQLiteDatabase db=null;
    Context con;
    ContactManager(Context con ){
        this.con = con;
    }
    public void ouvrir(){
        ContactHelper helper =new ContactHelper(con,"mabase.db",null,2);
        db=helper.getWritableDatabase();
    }

    public long ajout(String nom , String pseudo , String numero){
        long a=0;
        ContentValues values = new ContentValues();
        values.put(ContactHelper.col_nom,nom);
        values.put(ContactHelper.col_pseudo,pseudo);
        values.put(ContactHelper.col_numero,numero);
        a=db.insert(ContactHelper.table_contact,null,values);
        return a;
    }
    public ArrayList<Contact> getAllContact(){
        ArrayList<Contact> l = new ArrayList<Contact>();
        Cursor cr = db.query(ContactHelper.table_contact,
                new String []{ContactHelper.col_nom,
                        ContactHelper.col_pseudo,
                        ContactHelper.col_numero},null,null ,
                null,null,null);
        cr.moveToFirst();
        while (!cr.isAfterLast()){
            String i1 = cr.getString(0);
            String i2 = cr.getString(1);
            String i3 = cr.getString(2);
            l.add(new Contact(i1, i2, i3));
            cr.moveToNext();
        }
        return l;
    }

    public void supprimer(String numero){
        db.delete(
                ContactHelper.table_contact,
                ContactHelper.col_numero + "=?",
                new String[]{numero}
        );

    }

    public void fermer(){

    }
    public void modifier(String ancienNum, String pseudo, String nom, String nouveauNum){
        ContentValues values = new ContentValues();

        values.put(ContactHelper.col_pseudo, pseudo);
        values.put(ContactHelper.col_nom, nom);
        values.put(ContactHelper.col_numero, nouveauNum);
        db.update(ContactHelper.table_contact,values, ContactHelper.col_numero + "=?", new String[]{ancienNum});

    }

}