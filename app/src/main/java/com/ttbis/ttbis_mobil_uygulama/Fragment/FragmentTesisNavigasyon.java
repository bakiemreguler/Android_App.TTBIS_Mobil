package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.transition.Slide;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.ttbis.ttbis_mobil_uygulama.AsyncMethods.GorevBilgileriSenkronizasyonu;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FragmentTesisNavigasyon extends FragmentBase {

    View view;
    RelativeLayout mainLayoutButtons;
    LinearLayout LinkLayoutSiniflandirmaAsamasindaListe;
    LinearLayout LinkLayoutCevaplarGonderildi;
    LinearLayout LinkLayoutRaporYazildi;
    LinearLayout LinkLayoutSiniflandirmayaBaslanmamisListe;

    TextView txtSiniflandirmayaBaslanmamisTesisSayisi;
    TextView txtSiniflandirmaAsamasindaTesisSayisi;
    TextView txtCevaplariGonderilenTesisSayisi;
    TextView txtRaporYazilanTesisSayisi;

    TesisDatabase tesisDatabase;
    GorevBilgileriSenkronizasyonu gorevBilgileriSenkronizasyonu;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.layout_fragment_tesis_navigasyon, container, false);
        InitializeComponents();
        InitializeNavButtons();
        InitializeGorevBilgileriSenkronizasyonuTask();

        if(ValidationHelper.IsInternetConnectionExist(getContext()))
            gorevBilgileriSenkronizasyonu.execute();
        else
            IslemiTamamla();

        return view;
    }

    private void IslemiTamamla() {
        SayilariAta();
        KontrolSession();
    }

    private void InitializeComponents(){
        mainLayoutButtons = view.findViewById(R.id.mainLayoutButtons);
        LinkLayoutSiniflandirmaAsamasindaListe = view.findViewById(R.id.LinkLayoutSiniflandirmaAsamasindaListe);
        LinkLayoutCevaplarGonderildi = view.findViewById(R.id.LinkLayoutCevaplarGonderildi);
        LinkLayoutRaporYazildi = view.findViewById(R.id.LinkLayoutRaporYazildi);
        LinkLayoutSiniflandirmayaBaslanmamisListe = view.findViewById(R.id.LinkLayoutSiniflandirmayaBaslanmamisListe);
        txtSiniflandirmayaBaslanmamisTesisSayisi = view.findViewById(R.id.txtSiniflandirmayaBaslanmamisTesisSayisi);
        txtSiniflandirmaAsamasindaTesisSayisi = view.findViewById(R.id.txtSiniflandirmaAsamasindaTesisSayisi);
        txtCevaplariGonderilenTesisSayisi = view.findViewById(R.id.txtCevaplariGonderilenTesisSayisi);
        txtRaporYazilanTesisSayisi = view.findViewById(R.id.txtRaporYazilanTesisSayisi);

        tesisDatabase = new TesisDatabase(getContext());
    }

    private void InitializeNavButtons() {

        LinkLayoutSiniflandirmaAsamasindaListe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SessionUser.token = "";
                TesisListesiFragmentAc(Enums.durum_siniflandirma_asamasinda);
            }
        });

        LinkLayoutCevaplarGonderildi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                TesisListesiFragmentAc(Enums.durum_veriler_gonderildi);
            }
        });

        LinkLayoutRaporYazildi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                TesisListesiFragmentAc(Enums.durum_gecmis_gorev);
            }
        });

        LinkLayoutSiniflandirmayaBaslanmamisListe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                TesisListesiFragmentAc(Enums.durum_siniflandirma_baslamadi);
            }
        });

    }

    private void TesisListesiFragmentAc(int durum){
        Fragment fragmentToOpen = new FragmentTesisListesi();
        FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
        fragmentToOpen.setEnterTransition(new Slide(Gravity.RIGHT));
        fragmentToOpen.setExitTransition(new Slide(Gravity.LEFT));

        Bundle bundle=new Bundle();
        bundle.putInt("durum", durum);

        fragmentToOpen.setArguments(bundle);

        fragmentManager.beginTransaction().replace(R.id.content_frame, fragmentToOpen, "").commit();
    }

    private void SayilariAta(){
        List<GorevDTO> gorevDTOList = new ArrayList<>();

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
            gorevDTOList = tesisDatabase.SelectGorevDTOListesi();
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            gorevDTOList = tesisDatabase.SelectGorevDTOListesi_SektorTemsilcisi();
        }

        List<GorevDTO> gorevDTO_siniflandirmayaBaslanmadi = gorevDTOList.stream().filter(a->a.GorevDurumu == Enums.durum_siniflandirma_baslamadi).collect(Collectors.toList());
        List<GorevDTO> gorevDTO_siniflandirmaAsamasinda = gorevDTOList.stream().filter(a->a.GorevDurumu == Enums.durum_siniflandirma_asamasinda).collect(Collectors.toList());
        List<GorevDTO> gorevDTO_gecmisGorev = gorevDTOList.stream().filter(a->a.GorevDurumu == Enums.durum_gecmis_gorev).collect(Collectors.toList());
        List<GorevDTO> gorevDTO_verilerGonderildi = gorevDTOList.stream().filter(a->a.GorevDurumu == Enums.durum_veriler_gonderildi).collect(Collectors.toList());

        txtSiniflandirmayaBaslanmamisTesisSayisi.setText(String.valueOf(gorevDTO_siniflandirmayaBaslanmadi.size()));
        txtSiniflandirmaAsamasindaTesisSayisi.setText(String.valueOf(gorevDTO_siniflandirmaAsamasinda.size()));
        txtRaporYazilanTesisSayisi.setText(String.valueOf(gorevDTO_gecmisGorev.size()));
        txtCevaplariGonderilenTesisSayisi.setText(String.valueOf(gorevDTO_verilerGonderildi.size()));

        //region 0 dan büyük olan sayıları vurgula

        txtSiniflandirmayaBaslanmamisTesisSayisi.setTextColor(Color.parseColor("#1A000000"));
        txtSiniflandirmaAsamasindaTesisSayisi.setTextColor(Color.parseColor("#1A000000"));
        txtRaporYazilanTesisSayisi.setTextColor(Color.parseColor("#1A000000"));
        txtCevaplariGonderilenTesisSayisi.setTextColor(Color.parseColor("#1A000000"));

        if(!(gorevDTO_siniflandirmayaBaslanmadi.size() > 0)){
            txtSiniflandirmayaBaslanmamisTesisSayisi.setTextColor(Color.parseColor("#59000000"));
        }
        if(!(gorevDTO_siniflandirmaAsamasinda.size() > 0)){
            txtSiniflandirmaAsamasindaTesisSayisi.setTextColor(Color.parseColor("#59000000"));
        }
        if(!(gorevDTO_gecmisGorev.size() > 0)){
            txtRaporYazilanTesisSayisi.setTextColor(Color.parseColor("#59000000"));
        }
        if(!(gorevDTO_verilerGonderildi.size() > 0)){
            txtCevaplariGonderilenTesisSayisi.setTextColor(Color.parseColor("#59000000"));
        }

        //endregion

    }

    private void InitializeGorevBilgileriSenkronizasyonuTask() {

        gorevBilgileriSenkronizasyonu = new GorevBilgileriSenkronizasyonu(getContext()){

            @Override
            protected void onPreExecute() {
                LoadingStart("Yükleniyor..");
                super.onPreExecute();
            }

            @Override
            protected void onPostExecute(Void aVoid) {

                IslemiTamamla();

                Handler handler = new Handler();
                handler.postDelayed(new Runnable(){
                    @Override
                    public void run(){
                        LoadingEnd();
                    }
                }, 1000);

                super.onPostExecute(aVoid);
            }

        };

    }

}
