package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// Ecran lowel mta3 el annuaire elli yaffichi el liste wel filtre
public class MainActivity extends AppCompatActivity {

    private ArrayList<Expert> tousLesExperts = new ArrayList<>();  // Liste kemla fiha 12 experts
    private ArrayList<Expert> listeAffichee = new ArrayList<>();   // Liste elli tet3aredh ba3d el filtre
    private ExpertAdapter adapter;                                 // Adaptateur we7ed barka (man3awdouch nasn3ouh)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Nchargiw 12 experts fel memoire w n7otouhom fel liste elli tet3aredh
        chargerExperts();
        listeAffichee.addAll(tousLesExperts);

        ListView lv = findViewById(R.id.listExperts);
        CheckBox cb = findViewById(R.id.cbDisponibles);

        // Nasn3ou el adaptateur marra wa7da barka fel onCreate
        adapter = new ExpertAdapter(this, listeAffichee);
        lv.setAdapter(adapter);

        // Filtre: ki tenzel 3al CheckBox nbaddlou listeAffichee w n9oulou lel adaptateur yrefreshi
        cb.setOnCheckedChangeListener((btn, coche) -> {
            listeAffichee.clear();
            for (Expert e : tousLesExperts) {
                if (!coche || e.isEstDisponible()) listeAffichee.add(e);
            }
            adapter.notifyDataSetChanged();
        });

        // Ki tenzel 3la expert: nemchiw lel DetailActivity w nab3thou m3ana el ma3loumet lkol b prefixe HB_
        lv.setOnItemClickListener((parent, view, position, id) -> {
            Expert e = listeAffichee.get(position);
            Intent i = new Intent(MainActivity.this, DetailActivity.class);
            i.putExtra("HB_EXPERT_NOM", e.getNom());
            i.putExtra("HB_EXPERT_SPECIALITE", e.getSpecialite());
            i.putExtra("HB_EXPERT_TARIF", e.getTarifHoraire());
            i.putExtra("HB_EXPERT_TEL", e.getTelephone());
            i.putExtra("HB_EXPERT_EMAIL", e.getEmail());
            i.putExtra("HB_EXPERT_LAT", e.getLatitude());
            i.putExtra("HB_EXPERT_LNG", e.getLongitude());
            i.putExtra("HB_EXPERT_DISPO", e.isEstDisponible());
            i.putExtra("HB_EXPERT_ICONE", e.getIconeResId());
            i.putExtra("HB_POSITION", position + 1);        // Tartib el expert fel liste elli tet3aredh
            i.putExtra("HB_TOTAL", listeAffichee.size());   // 3dad el experts el ma3roudhin
            startActivity(i);
        });
    }

    // Fonction t3abbi 12 experts mnaww3in (dispo w moch dispo)
    private void chargerExperts() {
        tousLesExperts.add(new Expert("Ali Ben Salah", "Plombier", 40, "+21620000001",
                "ali.plomb@mail.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Sami Trabelsi", "Serrurier", 65, "+21620000002",
                "sami.serr@mail.tn", 36.8665, 10.1647, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Mehdi Jlassi", "Électricien", 80, "+21620000003",
                "mehdi.elec@mail.tn", 36.8782, 10.3247, false, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Nour Gharbi", "Réparateur Telecom", 45, "+21620000004",
                "nour.tel@mail.tn", 35.8256, 10.6084, true, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Karim Bouazizi", "Réparateur de machine à café", 35, "+21620000005",
                "karim.cafe@mail.tn", 34.7406, 10.7603, true, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Rania Mejri", "Plombier", 55, "+21620000006",
                "rania.plomb@mail.tn", 37.2744, 9.8739, false, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Youssef Hamdi", "Serrurier", 50, "+21620000007",
                "youssef.serr@mail.tn", 36.4561, 10.7376, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Amel Chebbi", "Électricien", 60, "+21620000008",
                "amel.elec@mail.tn", 35.7643, 10.8113, true, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Walid Sassi", "Réparateur Telecom", 70, "+21620000009",
                "walid.tel@mail.tn", 33.8815, 10.0982, false, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Ines Khelifi", "Réparateur de machine à café", 48, "+21620000010",
                "ines.cafe@mail.tn", 35.6781, 10.0963, true, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Hatem Belhaj", "Plombier", 30, "+21620000011",
                "hatem.plomb@mail.tn", 36.7531, 10.2189, false, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Salma Dridi", "Serrurier", 58, "+21620000012",
                "salma.serr@mail.tn", 36.8101, 10.0863, true, R.drawable.ic_serrurier));
    }
}