package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Dto.NotDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;

public class AdapterNotlarListesi extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<NotDTO> notlar;
    private Context context;

    public AdapterNotlarListesi(List<NotDTO> notlar, Context context) {
        this.notlar = notlar;
        this.context = context;
    }



    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_layout_notlar_listesi_item, parent, false);
        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Toast.makeText(context,"Tıkladı",Toast.LENGTH_LONG);
            }
        });
        return new ItemViewHolder(itemView);


    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if(holder instanceof ItemViewHolder){
            ItemViewHolder itemViewHolder = (ItemViewHolder) holder;
            NotDTO not = notlar.get(position);
            itemViewHolder.bindNot(not);
        }
    }


    @Override
    public int getItemCount() {
        return notlar.size();
    }

    class ItemViewHolder extends RecyclerView.ViewHolder{
        TextView textSoruNo;
        TextView textAciklama;
        TextView textTebligNo;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            textSoruNo = itemView.findViewById(R.id.tvNotlarSoruNo);
            textAciklama  = itemView.findViewById(R.id.tvNotlarAciklama);
            textTebligNo = itemView.findViewById(R.id.tvNotlarTebligNo);
        }

        public void bindNot(NotDTO notDTO){

            textAciklama.setText(notDTO.getAciklama());
            textSoruNo.setText(String.valueOf(notDTO.getSoruNo()));

            if(notDTO.getSoruTipId()== Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE)
                textTebligNo.setText("Kapasite Sorusu");

            else textTebligNo.setText(String.format("Tebliğ No:%4s",notDTO.getTebligNo()));
        }
    }

}
