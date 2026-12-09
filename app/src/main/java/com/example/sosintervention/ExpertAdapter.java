
package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    private Context context;

    // liste wahda yhtfdh biha adapter
    private ArrayList<Expert> expertsAffiches;

    public ExpertAdapter(Context context, ArrayList<Expert> experts) {

        super(context, 0, new ArrayList<>(experts));

        this.context = context;

        this.expertsAffiches = new ArrayList<>(experts);
    }

    // mise a jour des information
    public void updateData(ArrayList<Expert> nouvelleListe) {

        expertsAffiches.clear();

        expertsAffiches.addAll(nouvelleListe);

        clear();

        addAll(expertsAffiches);

        notifyDataSetChanged();
    }

    @Override
    public View getView(
            int position,
            View convertView,
            ViewGroup parent
    ) {

        View row = convertView;


        if (row == null) {

            row = LayoutInflater.from(context).inflate(
                    R.layout.item_expert,
                    parent,
                    false
            );
        }

        Expert expert = getItem(position);

        if (expert == null) {
            return row;
        }

        // rabtt 3anaser xml
        ImageView imgIcon =
                row.findViewById(R.id.imgSpecialite);

        TextView txtNom =
                row.findViewById(R.id.txtNom);

        TextView txtSpecialite =
                row.findViewById(R.id.txtSpecialite);

        TextView txtTarif =
                row.findViewById(R.id.txtTarif);

        TextView txtDisponibilite =
                row.findViewById(R.id.txtDisponibilite);

        View dot =
                row.findViewById(R.id.viewDot);

        // 3ardh ma3loumet lkhabir
        imgIcon.setImageResource(expert.getIconeResId());

        txtNom.setText(expert.getNom());

        txtNom.setTypeface(null, Typeface.BOLD);

        txtSpecialite.setText(expert.getSpecialite());

        txtTarif.setText(
                String.format(
                        java.util.Locale.FRANCE,
                        "%.0f DT/h",
                        expert.getTarifHoraire()
                )
        );

        // ١en cas de disponibilté
        if (expert.isEstDisponible()) {

            txtDisponibilite.setText("Disponible");

            txtDisponibilite.setTextColor(
                    Color.rgb(22, 163, 74)
            );

            dot.setBackgroundResource(R.drawable.dot_green);

        } else {

            txtDisponibilite.setText("Indisponible");

            txtDisponibilite.setTextColor(
                    Color.rgb(220, 38, 38)
            );

            dot.setBackgroundResource(R.drawable.dot_red);
        }


        if (!expert.isEstDisponible()
                && expert.getTarifHoraire() > 50) {

            // arriere plan gris
            row.setBackgroundResource(
                    R.drawable.bg_expert_warning
            );

            // prix en couleur rouge
            txtTarif.setTextColor(Color.RED);

            txtTarif.setPaintFlags(
                    txtTarif.getPaintFlags()
                            | Paint.STRIKE_THRU_TEXT_FLAG
            );

        } else {

            // tansi9 3adii
            row.setBackgroundResource(
                    R.drawable.bg_expert_item
            );

            txtTarif.setTextColor(
                    Color.rgb(37, 99, 235)
            );

            // nfaskhou tachtib k nstamlou saff
            txtTarif.setPaintFlags(
                    txtTarif.getPaintFlags()
                            & (~Paint.STRIKE_THRU_TEXT_FLAG)
            );
        }

        return row;
    }
}
