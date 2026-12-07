package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

// Adaptateur bech naffichiw liste mta3 el experts fel ListView
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // Constructeur mta3 el adaptateur
    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // Ken el vue mawjouda n3awdou nesta3mlouha, sinon nasn3ou wa7da jdida mel item_expert
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // Njibou el expert elli fel position hedhi
        Expert e = getItem(position);

        // Norbtou les vues mta3 el XML bel code Java
        ImageView img = convertView.findViewById(R.id.imgIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpec = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View pastille = convertView.findViewById(R.id.viewPastille);

        // N3abbiw el icone, el esm, el specialite, el tarif wel pastille (khadra wala 7amra)
        img.setImageResource(e.getIconeResId());
        tvNom.setText(e.getNom());
        tvSpec.setText(e.getSpecialite());
        tvTarif.setText(e.getTarifHoraire() + " DT/h");
        pastille.setBackgroundResource(e.isEstDisponible()
                ? R.drawable.pastille_verte : R.drawable.pastille_rouge);

        // Nraj3ou el style normal fel louwel 5ater ListView t3awed testa3mel les vues ki tscrolli
        convertView.setBackgroundColor(Color.TRANSPARENT);
        tvTarif.setTextColor(Color.BLACK);
        tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);

        // Ken el expert moch disponible W el tarif akther men 50 DT: el fond ywalli gris wel tarif a7mar mechdoub
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
            tvTarif.setTextColor(Color.RED);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}