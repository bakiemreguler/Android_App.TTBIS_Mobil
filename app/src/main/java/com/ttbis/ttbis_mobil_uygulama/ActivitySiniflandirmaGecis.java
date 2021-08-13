package com.ttbis.ttbis_mobil_uygulama;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;

public class ActivitySiniflandirmaGecis extends Activity {

    TextView txtBaslikOnemli;
    TextView txtBaslikAciklama;
    TextView txtBaslikFormNumarasi;
    TextView txtFormNumarasi;
    TextView txtFormAdi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_siniflandirma_gecis);

        txtBaslikOnemli = findViewById(R.id.txtBaslikOnemli);
        txtBaslikAciklama = findViewById(R.id.txtBaslikAciklama);
        txtBaslikFormNumarasi = findViewById(R.id.txtBaslikFormNumarasi);
        txtFormNumarasi = findViewById(R.id.txtFormNumarasi);
        txtFormAdi = findViewById(R.id.txtFormAdi);

        FormDatabase formDatabase = new FormDatabase(getApplicationContext());
        FormBilgileri formBilgileri = formDatabase.SelectFormBilgileri(getIntent().getIntExtra("formBilgileriId", 0));

        txtBaslikOnemli.setText(Html.fromHtml("<u><b>ÖNEMLİ UYARI</b></u>"));
        txtBaslikAciklama.setText(Html.fromHtml("Görevdeki Diğer Kullanıcıların Form Numaraları İle Kendi Form Numaranızın <b>Aynı Olduğundan</b> Emin Olunuz!"));
        txtBaslikFormNumarasi.setText(Html.fromHtml("<u><b>Sınıflandırma Yapacağınız Form Numarası</b></u>"));
        txtFormNumarasi.setText(String.valueOf(getIntent().getIntExtra("formBilgileriId", 0)));
        txtFormAdi.setText("(" + formBilgileri.getFormAdi() + ")");
    }

    public void SiniflandirmayaDevamEt(View v){
        Intent intent = new Intent(ActivitySiniflandirmaGecis.this, ActivitySiniflandirma.class);
        intent.putExtra("tesisId", getIntent().getIntExtra("tesisId", 0));
        intent.putExtra("tesisKoduId", getIntent().getIntExtra("tesisKoduId", 0));
        intent.putExtra("ozellikId", getIntent().getIntExtra("ozellikId", 0));
        intent.putExtra("formBilgileriId", getIntent().getIntExtra("formBilgileriId", 0));
        startActivity(intent);
    }
}
