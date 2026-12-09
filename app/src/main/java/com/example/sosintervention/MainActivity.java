
package com.example.sosintervention;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private ArrayList<Expert> tousLesExperts;
    private ArrayList<Expert> expertsFiltres;

    private ExpertAdapter adapter;

    private TextView txtCompteur;

    // clé d'envoyé les informations bdett b YBA
    public static final String EXTRA_NOM = "YBA_EXPERT_NOM";
    public static final String EXTRA_SPECIALITE = "YBA_EXPERT_SPECIALITE";
    public static final String EXTRA_TARIF = "YBA_EXPERT_TARIF";
    public static final String EXTRA_TELEPHONE = "YBA_EXPERT_TELEPHONE";
    public static final String EXTRA_EMAIL = "YBA_EXPERT_EMAIL";
    public static final String EXTRA_LATITUDE = "YBA_EXPERT_LATITUDE";
    public static final String EXTRA_LONGITUDE = "YBA_EXPERT_LONGITUDE";
    public static final String EXTRA_DISPONIBLE = "YBA_EXPERT_DISPONIBLE";
    public static final String EXTRA_ICONE = "YBA_EXPERT_ICONE";
    public static final String EXTRA_POSITION = "YBA_EXPERT_POSITION";
    public static final String EXTRA_TOTAL = "YBA_EXPERT_TOTAL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listExperts);

        CheckBox checkDisponibles =
                findViewById(R.id.checkDisponibles);

        txtCompteur = findViewById(R.id.txtCompteur);

        // Charger tous les experts
        tousLesExperts = ExpertData.getExperts();

        expertsFiltres = new ArrayList<>(tousLesExperts);

        // nasn3ou new adapter mra wahda
        adapter = new ExpertAdapter(this, expertsFiltres);

        listView.setAdapter(adapter);

        mettreAJourCompteur();

        //activation filtre dynamique
        checkDisponibles.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    expertsFiltres.clear();

                    for (Expert expert : tousLesExperts) {

                        // affiche toutes les expert ou les disponibles
                        if (!isChecked || expert.isEstDisponible()) {

                            expertsFiltres.add(expert);
                        }
                    }

                    // mise a jour adapter
                    adapter.updateData(expertsFiltres);

                    mettreAJourCompteur();
                }
        );

        // k nnzlou ala l'expert ndkhlou l page dtaille
        listView.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Expert expert = expertsFiltres.get(position);

                    Intent intent = new Intent(
                            MainActivity.this,
                            DetailActivity.class
                    );

                    // nba3thou ma3loumet l'expert
                    intent.putExtra(EXTRA_NOM, expert.getNom());

                    intent.putExtra(
                            EXTRA_SPECIALITE,
                            expert.getSpecialite()
                    );

                    intent.putExtra(
                            EXTRA_TARIF,
                            expert.getTarifHoraire()
                    );

                    intent.putExtra(
                            EXTRA_TELEPHONE,
                            expert.getTelephone()
                    );

                    intent.putExtra(EXTRA_EMAIL, expert.getEmail());

                    intent.putExtra(
                            EXTRA_LATITUDE,
                            expert.getLatitude()
                    );

                    intent.putExtra(
                            EXTRA_LONGITUDE,
                            expert.getLongitude()
                    );

                    intent.putExtra(
                            EXTRA_DISPONIBLE,
                            expert.isEstDisponible()
                    );

                    intent.putExtra(
                            EXTRA_ICONE,
                            expert.getIconeResId()
                    );

                    // nbba3thou tartib l"expert wl 9ayma lma3roudha
                    intent.putExtra(EXTRA_POSITION, position + 1);

                    intent.putExtra(
                            EXTRA_TOTAL,
                            expertsFiltres.size()
                    );

                    startActivity(intent);
                }
        );
    }

    // mise a jour 3dad les experts
    private void mettreAJourCompteur() {

        txtCompteur.setText(
                expertsFiltres.size() + " intervenant(s) affiché(s)"
        );
    }
}
