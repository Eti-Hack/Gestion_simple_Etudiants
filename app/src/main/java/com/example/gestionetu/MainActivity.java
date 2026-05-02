package com.example.gestionetu;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gestionetu.classes.Etudiant;
import com.example.gestionetu.service.EtudiantService;

public class MainActivity extends AppCompatActivity {

    EditText nom, prenom, id;
    Button add, rechercher, supprimer;
    TextView res;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation
        nom = findViewById(R.id.nom);
        prenom = findViewById(R.id.prenom);
        id = findViewById(R.id.id);

        add = findViewById(R.id.bn);
        rechercher = findViewById(R.id.load);
        supprimer = findViewById(R.id.delete);

        res = findViewById(R.id.res);

        EtudiantService es = new EtudiantService(this);

        // 🔹 Ajouter
        add.setOnClickListener(v -> {
            String n = nom.getText().toString().trim();
            String p = prenom.getText().toString().trim();

            if (n.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            es.create(new Etudiant(n, p));

            nom.setText("");
            prenom.setText("");

            Toast.makeText(this, "Étudiant ajouté ✅", Toast.LENGTH_SHORT).show();
        });

        // 🔹 Chercher
        rechercher.setOnClickListener(v -> {
            String txt = id.getText().toString().trim();

            if (txt.isEmpty()) {
                Toast.makeText(this, "Entrer ID", Toast.LENGTH_SHORT).show();
                return;
            }

            Etudiant e = es.findById(Integer.parseInt(txt));

            if (e == null) {
                res.setText("");
                Toast.makeText(this, "Étudiant introuvable ❌", Toast.LENGTH_SHORT).show();
            } else {
                res.setText(e.getNom() + " " + e.getPrenom());
            }
        });

        // 🔹 Supprimer
        supprimer.setOnClickListener(v -> {
            String txt = id.getText().toString().trim();

            if (txt.isEmpty()) {
                Toast.makeText(this, "Entrer ID", Toast.LENGTH_SHORT).show();
                return;
            }

            Etudiant e = es.findById(Integer.parseInt(txt));

            if (e == null) {
                Toast.makeText(this, "Aucun étudiant trouvé ❌", Toast.LENGTH_SHORT).show();
            } else {
                es.delete(e);
                res.setText("");
                Toast.makeText(this, "Étudiant supprimé 🗑️", Toast.LENGTH_SHORT).show();
            }
        });
    }
}