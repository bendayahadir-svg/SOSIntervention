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

public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // Réutilise la vue recyclée si elle existe, sinon on la crée
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }
        Expert e = getItem(position);

        ImageView img = convertView.findViewById(R.id.imgIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpec = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View pastille = convertView.findViewById(R.id.viewPastille);

        img.setImageResource(e.getIconeResId());
        tvNom.setText(e.getNom());
        tvSpec.setText(e.getSpecialite());
        tvTarif.setText(e.getTarifHoraire() + " DT/h");
        pastille.setBackgroundResource(e.isEstDisponible()
                ? R.drawable.pastille_verte : R.drawable.pastille_rouge);

        // Réinitialise le style par défaut (les vues sont recyclées)
        convertView.setBackgroundColor(Color.TRANSPARENT);
        tvTarif.setTextColor(Color.BLACK);
        tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);

        // Règle : indisponible ET tarif > 50 => fond gris clair + tarif rouge barré
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
            tvTarif.setTextColor(Color.RED);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        return convertView;
    }
}