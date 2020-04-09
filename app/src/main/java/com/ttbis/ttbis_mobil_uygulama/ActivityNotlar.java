package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterNotlarListesi;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.NotDTO;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;


public class ActivityNotlar extends AppCompatActivity {
    RecyclerView rvNotlar;
    RecyclerView.LayoutManager layoutManager;
    SoruDatabase soruDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notlar);
        rvNotlar = findViewById(R.id.rvNotlar);
        ActionBarBasligiAyarla();

        NotlariListele();

    }
    private void NotlariListele(){
        rvNotlar.setHasFixedSize(true);

        // use a linear layout manager
        layoutManager = new LinearLayoutManager(this);
        rvNotlar.setLayoutManager(layoutManager);
        SoruDatabase soruDatabase = new SoruDatabase(getApplicationContext());
        List<NotDTO> notlar = soruDatabase.GetNotlarByOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        //notlar.add(2,new NotDTO(4,"Integer finibus congue erat, vel sagittis sapien ullamcorper posuere. Cras lobortis quis turpis a convallis. Mauris consequat sodales sem a porttitor. Donec aliquet finibus nunc vitae porta. Phasellus lobortis quam lobortis eros ultricies, a scelerisque odio faucibus. Morbi sagittis at arcu vel scelerisque. Aenean enim eros, cursus nec dolor vulputate, aliquam finibus lectus. Proin ullamcorper accumsan nisl ac ornare. Phasellus at lorem et turpis dignissim congue quis non quam. Duis vestibulum tortor nec nibh scelerisque ultrices. Orci varius natoque penatibus et magnis dis parturient montes, nascetur ridiculus mus. Donec dui ligula, consectetur in molestie ut, lobortis quis risus. Nam sodales lectus in magna laoreet, vel pellentesque metus sodales.","420"));
        //notlar.add(2,new NotDTO(4,"Integer finibus congue erat, vel sagittis sapien ullamcorper posuere. Cras lobortis quis turpis a convallis. Mauris consequat sodales sem a porttitor. Donec aliquet finibus nunc vitae porta. Phasellus lobortis quam lobortis eros ultricies, a scelerisque odio faucibus. Morbi sagittis at arcu vel scelerisque. Aenean enim eros, cursus nec dolor vulputate, aliquam finibus lectus. Proin ullamcorper accumsan nisl ac ornare. Phasellus at lorem et turpis dignissim congue quis non quam. Duis vestibulum tortor nec nibh scelerisque ultrices. Orci varius natoque penatibus et magnis dis parturient montes, nascetur ridiculus mus. Donec dui ligula, consectetur in molestie ut, lobortis quis risus. Nam sodales lectus in magna laoreet, vel pellentesque metus sodales.","420"));
        //notlar.add(2,new NotDTO(4,"Integer finibus congue erat, vel sagittis sapien ullamcorper posuere. Cras lobortis quis turpis a convallis. Mauris consequat sodales sem a porttitor. Donec aliquet finibus nunc vitae porta. Phasellus lobortis quam lobortis eros ultricies, a scelerisque odio faucibus. Morbi sagittis at arcu vel scelerisque. Aenean enim eros, cursus nec dolor vulputate, aliquam finibus lectus. Proin ullamcorper accumsan nisl ac ornare. Phasellus at lorem et turpis dignissim congue quis non quam. Duis vestibulum tortor nec nibh scelerisque ultrices. Orci varius natoque penatibus et magnis dis parturient montes, nascetur ridiculus mus. Donec dui ligula, consectetur in molestie ut, lobortis quis risus. Nam sodales lectus in magna laoreet, vel pellentesque metus sodales.","420"));

        AdapterNotlarListesi adapterNotlarListesi = new AdapterNotlarListesi(notlar,getApplicationContext());
        rvNotlar.setAdapter(adapterNotlarListesi);

    }
    private void ActionBarBasligiAyarla(){

        ActionBar actionBar = getSupportActionBar();
        actionBar.setTitle("Notlar");
    }

}
