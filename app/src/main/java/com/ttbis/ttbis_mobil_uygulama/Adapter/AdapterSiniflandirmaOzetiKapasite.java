package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Dto.BilesikTesisKapasiteOzetDTO;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;


public class AdapterSiniflandirmaOzetiKapasite extends RecyclerView.Adapter<AdapterSiniflandirmaOzetiKapasite.ViewHolder>{

    private  Context context;
    private  ArrayList<BilesikTesisKapasiteOzetDTO> list;

    public AdapterSiniflandirmaOzetiKapasite(Context context,ArrayList<BilesikTesisKapasiteOzetDTO> bilesikTesisKapasiteOzetDTOArrayList) {
        this.list = bilesikTesisKapasiteOzetDTOArrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(context).inflate(R.layout.layout_fragment_siniflandirma_ozeti_kapasite_item, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BilesikTesisKapasiteOzetDTO item = list.get(position);
        holder.tvBelgeKapasite.setText(TextUtils.concat(item.getBelgeKapasite()));
        holder.tvUygulamaKapasite.setText(TextUtils.concat(item.getUygulamaKapasite()));
        if(item.getBaslik().equals("")){
            holder.tvTesisOzellikAdi.setVisibility(View.INVISIBLE);
        }
        else {
            holder.tvTesisOzellikAdi.setText(item.getBaslik());
        }
        if(item.getBelgeKapasite().length==0){
            holder.cvBelgeKapasite.setVisibility(View.INVISIBLE);
        }
        if(item.getUygulamaKapasite().length==0){
            holder.cvUygulamaKapasite.setVisibility(View.INVISIBLE);
        }

    }

    @Override
    public int getItemCount() {
      return   list.size();
    }

       class ViewHolder extends RecyclerView.ViewHolder{

        public  TextView tvBelgeKapasite;
        public  TextView tvUygulamaKapasite;
        public  TextView tvTesisOzellikAdi;
        public CardView cvBelgeKapasite;
        public CardView cvUygulamaKapasite;

           public ViewHolder(@NonNull View itemView) {
            super(itemView);
             this.tvBelgeKapasite = itemView.findViewById(R.id.tvBelgeKapasite);
             this.tvUygulamaKapasite = itemView.findViewById(R.id.tvUygulamaKapasite);
             this.tvTesisOzellikAdi = itemView.findViewById(R.id.tvTesisOzellikAdi);
             this.cvBelgeKapasite = itemView.findViewById(R.id.cvBelgeKapasite);
             this.cvUygulamaKapasite = itemView.findViewById(R.id.cvUygulamaKapasite);



        }
    }

}
