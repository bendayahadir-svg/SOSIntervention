package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    // 1. el mafeti7 eli jeyin men MainActivity (lezem yabdew bel initiales HB_)
    private static final String KEY_NOM = "HB_EXPERT_NOM";
    private static final String KEY_SPECIALITE = "HB_EXPERT_SPECIALITE";
    private static final String KEY_TARIF = "HB_EXPERT_TARIF";
    private static final String KEY_TEL = "HB_EXPERT_TEL";
    private static final String KEY_EMAIL = "HB_EXPERT_EMAIL";
    private static final String KEY_LAT = "HB_EXPERT_LAT";
    private static final String KEY_LNG = "HB_EXPERT_LNG";
    private static final String KEY_DISPO = "HB_EXPERT_DISPO";
    private static final String KEY_ICONE = "HB_EXPERT_ICONE";
    private static final String KEY_POSITION = "HB_POSITION";
    private static final String KEY_TOTAL = "HB_TOTAL";

    // 2. les variables eli n5abbiw fihom ma3loumet  bech nesta3mlouhom fil 3 boutons
    private String nom;
    private String specialite;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 3. njibou les vues men layout activity_detail.xml
        ImageView imgIcone = findViewById(R.id.imgIcone);
        TextView tvNom = findViewById(R.id.tvNom);
        TextView tvSpecialite = findViewById(R.id.tvSpecialite);
        TextView tvRang = findViewById(R.id.tvRang);
        TextView tvTarif = findViewById(R.id.tvTarif);
        TextView tvTelephone = findViewById(R.id.tvTelephone);
        TextView tvEmail = findViewById(R.id.tvEmail);
        TextView tvPosition = findViewById(R.id.tvPosition);
        TextView tvDispo = findViewById(R.id.tvDispo);
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // 4. na9raw el ma3loumet eli ba3thethom MainActivity bel Intent
        Intent intent = getIntent();
        nom = intent.getStringExtra(KEY_NOM);
        specialite = intent.getStringExtra(KEY_SPECIALITE);
        telephone = intent.getStringExtra(KEY_TEL);
        email = intent.getStringExtra(KEY_EMAIL);
        double tarif = intent.getDoubleExtra(KEY_TARIF, 0);
        latitude = intent.getDoubleExtra(KEY_LAT, 0);
        longitude = intent.getDoubleExtra(KEY_LNG, 0);
        boolean disponible = intent.getBooleanExtra(KEY_DISPO, false);
        int icone = intent.getIntExtra(KEY_ICONE, 0);
        int position = intent.getIntExtra(KEY_POSITION, 1);
        int total = intent.getIntExtra(KEY_TOTAL, 0);

        // 5. n7ottou ma3loumet lkhabir fil ecran m3a tartibou fil lista
        if (icone != 0) {
            imgIcone.setImageResource(icone);
        }
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvRang.setText("Intervenant n°" + position + " sur " + total);
        tvTarif.setText("Tarif : " + String.format("%.0f", tarif) + " DT/h");
        tvTelephone.setText("Telephone : " + telephone);
        tvEmail.setText("Email : " + email);
        tvPosition.setText("Position : " + latitude + ", " + longitude);
        tvDispo.setText(disponible ? "Disponible" : "Indisponible");

        // 6. ki yenzlou 3al 3 boutons ncheddou kol action wa7adha
        btnAppeler.setOnClickListener(v -> appeler());
        btnLocaliser.setOnClickListener(v -> localiser());
        btnDevis.setOnClickListener(v -> demanderDevis());
    }

    // 7. n7ellou el telephone bel noumrou mte3ou
    private void appeler() {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
        lancer(intent, "Aucune application d'appel disponible pour composer ce numero");
    }

    // 8. n7ellou el map 3al position GPS mte3 el khabir
    private void localiser() {
        Uri uri = Uri.parse("geo:" + latitude + "," + longitude
                + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        lancer(intent, "Aucune application de cartes disponible pour afficher la position");
    }

    // 9. n7ellou el email b message 7adher w yekhles b esm w la9ab kamel
    private void demanderDevis() {
        String sujet = "Demande de devis - " + specialite;
        String corps = "Bonjour,\n\n"
                + "Je souhaite obtenir un devis pour une intervention de "
                + specialite + " avec " + nom + ".\n\n"
                + "Cordialement,\n"
                + "GHAZOUANI BALKIS";

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
        intent.putExtra(Intent.EXTRA_SUBJECT, sujet);
        intent.putExtra(Intent.EXTRA_TEXT, corps);
        lancer(intent, "Aucune application de messagerie disponible pour envoyer la demande");
    }

    // 10. nverifiw ken fama app mawjouda 9bal ma n7ellou el Intent, w ken ma famech nwarriw Toast
    private void lancer(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}