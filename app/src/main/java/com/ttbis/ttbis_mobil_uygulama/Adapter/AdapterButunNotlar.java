package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Entity.Model;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;

public class AdapterButunNotlar extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private ArrayList<Model> modelsAll = new ArrayList<>();
    private static final int TYPE_NOTLAR=0;
    private static final int TYPE_TESISLER=1;


    public AdapterButunNotlar(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if(viewType==TYPE_TESISLER){
            return new TesisViewHolder(LayoutInflater.from(context).inflate(R.layout.layout_butun_notlar_list_item, parent, false));
        }
        return new NotViewholder(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_layout_notlar_listesi_item, parent, false));

    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if(holder instanceof TesisViewHolder)
            bindTesisViewHolder(holder,position);
        else if(holder instanceof  NotViewholder){
            NotViewholder notViewholder = (NotViewholder) holder;
            final Model model = modelsAll.get(position);

            notViewholder.textAciklama.setText(model.name);
            notViewholder.textSoruNo.setText(String.format("Soru %3d",model.identifier));
            String[] designations = model.designation.split(",");
            if(designations[1].equals(String.valueOf(Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE))){
                notViewholder.textTebligNo.setText(String.format("Kapasite Sorusu"));
            }
            else notViewholder.textTebligNo.setText(String.format("Tebliğ No:%4s",designations[0]));




        }
    }

    @Override
    public int getItemViewType(int position) {
        Model model = modelsAll.get(position);
        Model.TYPE type = model.type;
        if(type== Model.TYPE.NOTLAR)
            return TYPE_NOTLAR;
        else if(type==Model.TYPE.TESISLER)
            return TYPE_TESISLER;
        return -1;
    }

    @Override
    public int getItemCount() {
        return modelsAll.size();
    }

    public void setData(ArrayList<Model> list) {
        modelsAll = list;
        notifyDataSetChanged();
    }

    private  class TesisViewHolder extends RecyclerView.ViewHolder {

        RelativeLayout rlContent;
        TextView textView;
        ImageView imgArrow;
        LinearLayout llContent;

        public TesisViewHolder(View itemView) {

            super(itemView);
            textView = itemView.findViewById(R.id.tvName);
            imgArrow = itemView.findViewById(R.id.imgArrow);
            rlContent = itemView.findViewById(R.id.rlContent);
            llContent = itemView.findViewById(R.id.llButunNotlar);

        }
    }

    private class NotViewholder extends RecyclerView.ViewHolder{
        TextView textSoruNo;
        TextView textAciklama;
        TextView textTebligNo;
        CardView container;

        public NotViewholder(@NonNull View itemView) {
            super(itemView);
            textSoruNo = itemView.findViewById(R.id.tvNotlarSoruNo);
            textAciklama  = itemView.findViewById(R.id.tvNotlarAciklama);
            textTebligNo = itemView.findViewById(R.id.tvNotlarTebligNo);
            container = itemView.findViewById(R.id.cardViewNot);
        }

    }




    private void bindTesisViewHolder(RecyclerView.ViewHolder holder,int position) {
        TesisViewHolder tesisViewHolder = (TesisViewHolder) holder;
        final Model model = modelsAll.get(position);
        tesisViewHolder.textView.setText(model.name);

        tesisViewHolder.itemView.setTag(R.string.MODEL, model);
        tesisViewHolder.itemView.setTag(R.string.position, position);
        if(model.level==1){
            tesisViewHolder.llContent.setBackgroundColor(ContextCompat.getColor( context,R.color.colorGraySoft));
            tesisViewHolder.textView.setTextColor(ContextCompat.getColor(context,R.color.colorPrimary));
        }
        else {
            tesisViewHolder.llContent.setBackgroundColor(Color.TRANSPARENT);
            tesisViewHolder.textView.setTextColor(Color.DKGRAY);

        }



        switch (model.state) {
            case CLOSED:
                tesisViewHolder.imgArrow.setImageResource(R.drawable.ic_keyboard_arrow_left_black);
                break;
            case OPENED:
                tesisViewHolder.imgArrow.setImageResource(R.drawable.ic_keyboard_arrow_down_black);
                break;
        }

        if (model.models.isEmpty()) {
            tesisViewHolder.imgArrow.setVisibility(View.INVISIBLE);
        } else {
            tesisViewHolder.imgArrow.setVisibility(View.VISIBLE);
        }

        tesisViewHolder.itemView.setOnClickListener(v -> {

            int position1 = (int) v.getTag(R.string.position);
            Model rootModel = (Model) v.getTag(R.string.MODEL);
            if (rootModel.models.isEmpty()) {
                return;
            }
            switch (rootModel.state) {

                case CLOSED:
                    modelsAll.addAll(position1 + 1, rootModel.models);
                    notifyItemRangeInserted(position1 + 1, rootModel.models.size());
                    notifyItemRangeChanged(position1 + rootModel.models.size(), modelsAll.size() - (position1 + rootModel.models.size()));
                    notifyItemRangeChanged(position1, modelsAll.size() - position1);
                    rootModel.state = Model.STATE.OPENED;
                    break;

                case OPENED:

                    int start = position1 + 1;
                    int end = modelsAll.size();
                    for (int i = start; i < modelsAll.size(); i++) {
                        Model model1 = modelsAll.get(i);
                        if (model1.level <= rootModel.level) {
                            end = i;
                            break;
                        } else {
                            if (model1.state == Model.STATE.OPENED) {
                                model1.state = Model.STATE.CLOSED;
                            }
                        }
                    }

                    if (end != -1) {
                        modelsAll.subList(start, end).clear();
                        notifyItemRangeRemoved(start, end - start);
                        notifyItemRangeChanged(start, end - start);
                        notifyItemRangeChanged(position1, modelsAll.size() - position1);
                    }

                    rootModel.state = Model.STATE.CLOSED;
                    break;
            }


        });
    }

}
