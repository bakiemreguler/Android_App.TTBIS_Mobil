package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;

import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKoduKullaniciIliski;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ActivitySplash extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        Handler handler = new Handler();
        handler.postDelayed(new Runnable(){
            @Override
            public void run(){
                //GenerateDummySoruData();

                startActivity(new Intent(ActivitySplash.this, ActivityLogin.class)); // Diğer Activity Açılıyor.
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);

            }
        }, 2000); // 2 Saniye Delay
    }

    public boolean IzinKontroluYap(Context context, String... permissions) {

        if (context != null && permissions != null) {
            for (String permission : permissions) {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }

        return true;
    }

    public void GenerateDummySoruData(){

        /*KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());
        List<KodAlanlari> kategoriListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_SORU_KATEGORILERI);

        List<Soru> soruList = new ArrayList<>();

        for(int i=1; i<200; i++){

            Soru soru = new Soru();

            soru.setSoruId(i);

            Random rand1 = new Random();
            Random rand2 = new Random();
            Random rand3 = new Random();
            Random rand4 = new Random();
            int randomNum = rand1.nextInt((2 - 0) + 0) + 0;
            int randomNum1 = rand2.nextInt((20 - 10) + 1) + 10;
            int randomNum2 = rand3.nextInt((5 - 2) + 1) + 2;
            int randomNumKategori = rand4.nextInt(((10-1) - 0) + 1) + 0;

            soru.setArtisMiktari(randomNum2);
            soru.setMinDeger(randomNum);
            soru.setMaxDeger(randomNum1);

            if(i%5 == 0){
                soru.setSoruAdi(soru1);
            }
            else if(i%5 == 1){
                soru.setSoruAdi(soru2);
            }
            else if(i%5 == 2){
                soru.setSoruAdi(soru3);
            }
            else if(i%5 == 3){
                soru.setSoruAdi(soru4);
            }
            else if(i%5 == 4){
                soru.setSoruAdi(soru5);
            }

            soru.setSoruTipiId(1);

            if(i%2 == 0){
                soru.setAciklama("Örnek Açıklama " + String.valueOf(i));
            }

            soru.setTebligNo(String.valueOf(i));
            soru.setSira(i);
            soru.setFormKategoriId(kategoriListesi.get(randomNumKategori).getKodAlanlariId());

            soruList.add(soru);

        }

        SoruDatabase soruDatabase = new SoruDatabase(getApplicationContext());
        soruDatabase.SoruEkle(soruList);*/

        /*List<Soru> eklenenSorular = soruDatabase.SorulariGetir();

        List<Cevap> cevapList = new ArrayList<>();


        for (int i=0; i<eklenenSorular.size()/2; i++){
            Soru s = eklenenSorular.get(i);

            List<Integer> alinabilecekDegerler = new ArrayList<>();

            for(int j=s.getMinDeger(); j<=s.getMaxDeger(); j=j+s.getArtisMiktari()){
                alinabilecekDegerler.add(j);
            }

            Cevap cevap = new Cevap();
            cevap.setSoruId(s.getSoruId());
            cevap.setAciklama("");
            cevap.setCevapDegeri(alinabilecekDegerler.get(0));
            cevapList.add(cevap);
        }

        soruDatabase.CevapEkle(cevapList);*/

    }

    String soru1 = "<strong>Zemin Kaplaması</strong><br /><br />- Karo&nbsp; &nbsp;1&nbsp; &nbsp; &nbsp; &nbsp; - Mermer 5<br />- Kilim&nbsp; 2&nbsp; &nbsp; &nbsp; &nbsp;&nbsp;- Granit&nbsp; &nbsp; 6<br />- Halı&nbsp; &nbsp; 3&nbsp; &nbsp; &nbsp; &nbsp; - &Ccedil;im&nbsp; &nbsp; &nbsp; &nbsp;7";
    String soru2 = "<p>Koridorlarda oda numaralarının rahatça <b>okunabilmesini</b> sağlayan aydınlatma</p>";
    String soru3 = "Asansör veya merdiven boşluklarında, gerektiğinde müşterilerin oturarak beklemelerine imkan sağlayan oturma grubu";
    String soru4 = "Koridorlarda resepsiyonla irtibatlı telefon hizmeti";
    String soru5 = "Yatak başında oda aydınlatmasını kumanda eden anahtar sistemi";
}
