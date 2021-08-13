package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentTesisListesi;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

public class AdapterTesisListesi extends RecyclerView.Adapter<AdapterTesisListesi.MyViewHolder> {

    Activity context;
    List<GorevDTO> gorevDTOList;
    FragmentTesisListesi fragmentTesisListesi;
    View rowView;
    LayoutInflater inflater;

    public AdapterTesisListesi(Activity context, List<GorevDTO> gorevDTOList, FragmentTesisListesi fragmentTesisListesi) {

        inflater = LayoutInflater.from(context);
        this.context = context;
        this.gorevDTOList = gorevDTOList;
        this.fragmentTesisListesi = fragmentTesisListesi;
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        GorevDTO gorevDTO = gorevDTOList.get(position);
        holder.setData(gorevDTO, position, holder);
        holder.setIsRecyclable(false);
    }

    @Override
    public int getItemCount() {
        return gorevDTOList.size();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_layout_tesis_recycler, parent, false);
        MyViewHolder holder = new MyViewHolder(view);
        return holder;

    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        View rowView;
        FrameLayout cardLeftBorder;
        TextView txtBelgeNoVeTesisAdi;
        TextView txtBelgeTuru;
        TextView txtTurSinif;
        TextView txtIlIlce;
        ImageView imgDurum;
        TextView txtDurum;
        TextView txtTesisKodu;
        CardView cardViewTesis;

        public MyViewHolder(View itemView) {

            super(itemView);

            rowView = itemView;
            cardLeftBorder = rowView.findViewById(R.id.cardLeftBorder);
            txtBelgeNoVeTesisAdi = rowView.findViewById(R.id.txtBelgeNoVeTesisAdi);
            txtBelgeTuru = rowView.findViewById(R.id.txtBelgeTuru);
            txtTurSinif = rowView.findViewById(R.id.txtTurSinif);
            txtIlIlce = rowView.findViewById(R.id.txtIlIlce);
            imgDurum = rowView.findViewById(R.id.imgDurum);
            txtDurum = rowView.findViewById(R.id.txtDurum);
            txtTesisKodu = rowView.findViewById(R.id.txtTesisKodu);
            cardViewTesis = rowView.findViewById(R.id.cardViewTesis);

        }

        public void setData(GorevDTO gorevDTO, int position, MyViewHolder holder) {

            txtBelgeNoVeTesisAdi.setText(gorevDTO.BelgeNo + " - " + WordUtils.capitalizeFully(gorevDTO.TesisAdi));
            txtBelgeTuru.setText(WordUtils.capitalizeFully(gorevDTO.BelgeDurumu));
            txtTurSinif.setText(WordUtils.capitalizeFully(gorevDTO.TurSinif) + " / " + WordUtils.capitalizeFully(gorevDTO.DosyaTuru));
            txtIlIlce.setText(WordUtils.capitalizeFully(gorevDTO.Ilce) + " / " + WordUtils.capitalizeFully(gorevDTO.Il));

            if(gorevDTO.TesisKodu.length() == 9){
                txtTesisKodu.setText(gorevDTO.TesisKodu.substring(0,3) + " " + gorevDTO.TesisKodu.substring(3,6) + " " + gorevDTO.TesisKodu.substring(6,9));
            }
            else{
                txtTesisKodu.setText(gorevDTO.TesisKodu);
            }

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
                if(gorevDTO.GorevDurumu == Enums.durum_siniflandirma_baslamadi){
                    cardLeftBorder.setBackgroundColor(context.getResources().getColor(R.color.durumSiniflandirmayaBaslanmamis));
                    imgDurum.setColorFilter(context.getResources().getColor(R.color.durumSiniflandirmayaBaslanmamis), android.graphics.PorterDuff.Mode.SRC_IN);
                    txtDurum.setText(context.getResources().getString(R.string.siniflandirma_baslamadi));
                }
                else if(gorevDTO.GorevDurumu == Enums.durum_siniflandirma_asamasinda){
                    cardLeftBorder.setBackgroundColor(context.getResources().getColor(R.color.durumSiniflandirmaAsamasinda));
                    imgDurum.setColorFilter(context.getResources().getColor(R.color.durumSiniflandirmaAsamasinda), android.graphics.PorterDuff.Mode.SRC_IN);
                    txtDurum.setText(context.getResources().getString(R.string.siniflandirma_asamasinda));
                }
                else if(gorevDTO.GorevDurumu == Enums.durum_veriler_gonderildi){
                    cardLeftBorder.setBackgroundColor(context.getResources().getColor(R.color.durumCevaplarGonderildi));
                    imgDurum.setColorFilter(context.getResources().getColor(R.color.durumCevaplarGonderildi), android.graphics.PorterDuff.Mode.SRC_IN);
                    txtDurum.setText(context.getResources().getString(R.string.veriler_gonderildi));
                }
                else if(gorevDTO.GorevDurumu == Enums.durum_gecmis_gorev){
                    cardLeftBorder.setBackgroundColor(context.getResources().getColor(R.color.durumRaporYazildi));
                    imgDurum.setColorFilter(context.getResources().getColor(R.color.durumRaporYazildi), android.graphics.PorterDuff.Mode.SRC_IN);
                    txtDurum.setText(context.getResources().getString(R.string.gecmis_gorev));
                }
            }
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
                if(gorevDTO.SektorApiyeAktardiMi){
                    cardLeftBorder.setBackgroundColor(context.getResources().getColor(R.color.durumRaporYazildi));
                    imgDurum.setColorFilter(context.getResources().getColor(R.color.durumRaporYazildi), android.graphics.PorterDuff.Mode.SRC_IN);
                    txtDurum.setText("Sınıflandırma Tamamlandı.");
                }
                else {
                    cardLeftBorder.setBackgroundColor(context.getResources().getColor(R.color.durumSiniflandirmaAsamasinda));
                    imgDurum.setColorFilter(context.getResources().getColor(R.color.durumSiniflandirmaAsamasinda), android.graphics.PorterDuff.Mode.SRC_IN);
                    txtDurum.setText(context.getResources().getString(R.string.siniflandirma_asamasinda));
                }
            }

            cardViewTesis.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    fragmentTesisListesi.DetayaGit(gorevDTO);
                }
            });

        }

    }

}
