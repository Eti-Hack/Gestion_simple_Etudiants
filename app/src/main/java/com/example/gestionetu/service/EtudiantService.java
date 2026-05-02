package com.example.gestionetu.service;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.gestionetu.classes.Etudiant;
import com.example.gestionetu.util.MySQLiteHelper;

import java.util.ArrayList;
import java.util.List;

public class EtudiantService {

    private MySQLiteHelper helper;

    public EtudiantService(Context context) {
        helper = new MySQLiteHelper(context);
    }

    public void create(Etudiant e) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nom", e.getNom());
        values.put("prenom", e.getPrenom());
        db.insert("etudiant", null, values);
        db.close();
    }

    public List<Etudiant> findAll() {
        List<Etudiant> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM etudiant", null);

        if (c.moveToFirst()) {
            do {
                Etudiant e = new Etudiant();
                e.setId(c.getInt(0));
                e.setNom(c.getString(1));
                e.setPrenom(c.getString(2));
                list.add(e);
            } while (c.moveToNext());
        }

        c.close();
        db.close();
        return list;
    }

    public void delete(int id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.delete("etudiant", "id=?", new String[]{String.valueOf(id)});
        db.close();
    }
    public Etudiant findById(int id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM etudiant WHERE id=?", new String[]{String.valueOf(id)});

        if (c.moveToFirst()) {
            Etudiant e = new Etudiant();
            e.setId(c.getInt(0));
            e.setNom(c.getString(1));
            e.setPrenom(c.getString(2));
            c.close();
            db.close();
            return e;
        }

        c.close();
        db.close();
        return null;
    }

    public void delete(Etudiant e) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.delete("etudiant", "id=?", new String[]{String.valueOf(e.getId())});
        db.close();
    }
}