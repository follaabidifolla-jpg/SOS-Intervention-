package com.example.sosintervention;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class DetailActivity extends Activity {

    private String nom;
    private String specialite;
    private String telephone;
    private String email;

    private double tarif;
    private double latitude;
    private double longitude;

    private boolean disponible;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_detail);

        // 1) Nakhthou les donnees jeyin mel MainActivity
        Intent source = getIntent();

        nom = source.getStringExtra(MainActivity.EXTRA_NOM);

        specialite = source.getStringExtra(
                MainActivity.EXTRA_SPECIALITE
        );

        tarif = source.getDoubleExtra(
                MainActivity.EXTRA_TARIF, 0
        );

        telephone = source.getStringExtra(
                MainActivity.EXTRA_TELEPHONE
        );

        email = source.getStringExtra(
                MainActivity.EXTRA_EMAIL
        );

        latitude = source.getDoubleExtra(
                MainActivity.EXTRA_LATITUDE, 0
        );

        longitude = source.getDoubleExtra(
                MainActivity.EXTRA_LONGITUDE, 0
        );

        disponible = source.getBooleanExtra(
                MainActivity.EXTRA_DISPONIBLE, false
        );

        int icone = source.getIntExtra(
                MainActivity.EXTRA_ICONE,
                R.drawable.ic_tools
        );

        int position = source.getIntExtra(
                MainActivity.EXTRA_POSITION, 1
        );

        int total = source.getIntExtra(
                MainActivity.EXTRA_TOTAL, 1
        );

        // 2) Nربطou les elements mta3 l'interface
        ImageView img = findViewById(R.id.detailIcon);

        TextView txtNom = findViewById(R.id.detailNom);

        TextView txtSpecialite =
                findViewById(R.id.detailSpecialite);

        TextView txtTarif = findViewById(R.id.detailTarif);

        TextView txtTelephone =
                findViewById(R.id.detailTelephone);

        TextView txtEmail = findViewById(R.id.detailEmail);

        TextView txtGps = findViewById(R.id.detailGps);

        TextView txtDisponibilite =
                findViewById(R.id.detailDisponibilite);

        TextView txtRang = findViewById(R.id.detailRang);

        // 3) Naffichiw les informations mta3 l'expert
        img.setImageResource(icone);

        txtNom.setText(nom);

        txtSpecialite.setText(specialite);

        txtTarif.setText(
                String.format(
                        java.util.Locale.FRANCE,
                        "%.0f DT / heure",
                        tarif
                )
        );

        txtTelephone.setText(telephone);

        txtEmail.setText(email);

        txtGps.setText(latitude + ", " + longitude);

        // Naffichiw tartib l'expert fel liste
        txtRang.setText(
                "Intervenant n°" + position + " sur " + total
        );

        // Naffichiw ken l'expert disponible wala le
        if (disponible) {

            txtDisponibilite.setText("● Disponible");

            txtDisponibilite.setTextColor(
                    getColor(R.color.green)
            );

        } else {

            txtDisponibilite.setText("● Indisponible");

            txtDisponibilite.setTextColor(
                    getColor(R.color.red)
            );
        }

        // 4) Nربطou les boutons bel fonctions mte3hom
        Button btnAppeler = findViewById(R.id.btnAppeler);

        Button btnLocaliser = findViewById(R.id.btnLocaliser);

        Button btnDevis = findViewById(R.id.btnDevis);

        btnAppeler.setOnClickListener(v -> appeler());

        btnLocaliser.setOnClickListener(v -> localiser());

        btnDevis.setOnClickListener(v -> demanderDevis());
    }

    // 5) N7ellou application telephone w n7ottou fiha numero
    private void appeler() {

        Intent intent = new Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:" + telephone)
        );

        executerIntent(
                intent,
                "Aucune application téléphonique disponible."
        );
    }

    // 6) N7ellou application cartes bech nwarriw blaset l'expert
    private void localiser() {

        Uri geoUri = Uri.parse(
                "geo:" + latitude + "," + longitude
                        + "?q=" + latitude + "," + longitude
                        + "(" + Uri.encode(nom) + ")"
        );

        Intent intent = new Intent(
                Intent.ACTION_VIEW,
                geoUri
        );

        executerIntent(
                intent,
                "Aucune application de cartographie disponible."
        );
    }

    // 7) Nab3thou demande de devis bel email
    private void demanderDevis() {

        String sujet = "Demande de devis - SOS Intervention";

        String corps =
                "Bonjour " + nom + ",\n\n"
                        + "Je souhaite demander un devis pour votre service : "
                        + specialite + ".\n"
                        + "Merci de me communiquer vos disponibilités "
                        + "et le coût de l'intervention.\n\n"
                        + "Cordialement,\n"
                        + "Yasmine Ben Ayed";

        Uri destinataire = Uri.parse("mailto:" + email);

        Intent intent = new Intent(
                Intent.ACTION_SENDTO,
                destinataire
        );

        intent.putExtra(Intent.EXTRA_SUBJECT, sujet);

        intent.putExtra(Intent.EXTRA_TEXT, corps);

        executerIntent(
                intent,
                "Aucune application de messagerie disponible."
        );
    }

    // 8) Nethabtou ken fama application tnajem ta3mel l'action 9bal ma n7ellouha
    private void executerIntent(
            Intent intent,
            String messageErreur
    ) {

        if (intent.resolveActivity(getPackageManager()) != null) {

            startActivity(intent);

        } else {

            Toast.makeText(
                    this,
                    messageErreur,
                    Toast.LENGTH_LONG
            ).show();
        }
    }
}