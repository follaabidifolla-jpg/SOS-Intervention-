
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

    // Clés d’envoi des informations masbou9a par des lettres YBA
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

        // tahmil jami3 al khobara
        tousLesExperts = ExpertData.getExperts();

        expertsFiltres = new ArrayList<>(tousLesExperts);

        // ٢) إنشاء Adapter مرة واحدة فقط
        adapter = new ExpertAdapter(this, expertsFiltres);

        listView.setAdapter(adapter);

        mettreAJourCompteur();

        //  Activation du filtre dynamique`
        checkDisponibles.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    expertsFiltres.clear();

                    for (Expert expert : tousLesExperts) {

                        // إظهار جميع الخبراء أو المتوفرين فقط
                        if (!isChecked || expert.isEstDisponible()) {

                            expertsFiltres.add(expert);
                        }
                    }

                    // tahdith nafss adapter mn ghir m na3mlou adapter jdid
                    adapter.updateData(expertsFiltres);

                    mettreAJourCompteur();
                }
        );

        // ٤) عند الضغط على خبير نفتح صفحة التفاصيل
        listView.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Expert expert = expertsFiltres.get(position);

                    Intent intent = new Intent(
                            MainActivity.this,
                            DetailActivity.class
                    );

                    // إرسال معلومات الخبير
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

                    // ٥) إرسال ترتيب الخبير والقائمة المعروضة
                    intent.putExtra(EXTRA_POSITION, position + 1);

                    intent.putExtra(
                            EXTRA_TOTAL,
                            expertsFiltres.size()
                    );

                    startActivity(intent);
                }
        );
    }

    // تحديث عدد الخبراء الظاهرين
    private void mettreAJourCompteur() {

        txtCompteur.setText(
                expertsFiltres.size() + " intervenant(s) affiché(s)"
        );
    }
}
