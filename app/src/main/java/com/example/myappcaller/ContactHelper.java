package com.example.myappcaller;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class ContactHelper extends SQLiteOpenHelper {

    public static  final String table_contact="Contact";
    public static final String col_nom="Nom";
    public static final String col_pseudo="Pseudo";
    public static final String col_numero="Numero";

    String requete="create table "+table_contact+" ("+col_nom+" String not null,"+col_pseudo+"" +
            " Text not null, "+col_numero+" Text Primary key not null )";
    public ContactHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {

        //lors de l'ouverture de la base pour la premiere fois
        sqLiteDatabase.execSQL(requete);

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        // modification de la version
        sqLiteDatabase.execSQL("drop table "+table_contact) ;
        onCreate(sqLiteDatabase);
    }
}