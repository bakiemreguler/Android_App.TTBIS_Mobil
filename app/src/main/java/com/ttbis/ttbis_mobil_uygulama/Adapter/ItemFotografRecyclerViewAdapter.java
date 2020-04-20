package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivityFullScreenImage;
import com.ttbis.ttbis_mobil_uygulama.ActivitySoruFotograflari;
import com.ttbis.ttbis_mobil_uygulama.Dao.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.io.File;
import java.util.List;

public class ItemFotografRecyclerViewAdapter extends RecyclerView.Adapter<ItemFotografRecyclerViewAdapter.ItemViewHolder> {
    private Context context;
    private List<FotografDto> arrayList;
    private int parentRecyclerViewPosition;
    boolean isImageFitToScreen;
    private OnItemClick itemClick;

    public boolean isDeleteMode() {
        return isDeleteMode;
    }

    public void setDeleteMode(boolean deleteMode) {
        isDeleteMode = deleteMode;
    }

    private  boolean isDeleteMode;

    class ItemViewHolder extends RecyclerView.ViewHolder {
        private ImageView imageViewFotograf;
        private CheckBox checkBoxFotograf;
        private RelativeLayout relativeLayoutFotograf;
        public ItemViewHolder(View itemView) {
            super(itemView);
            imageViewFotograf = itemView.findViewById(R.id.ivCevapFotograf);
            checkBoxFotograf = itemView.findViewById(R.id.cbImage);
            relativeLayoutFotograf = itemView.findViewById(R.id.rlFotograf);
        }
    }



    public void setItemClick(OnItemClick itemClick) {
        this.itemClick = itemClick;
    }
    public ItemFotografRecyclerViewAdapter(Context context, List<FotografDto> arrayList,int parentRecyclerViewPosition) {
        this.context = context;
        this.arrayList = arrayList;
        this.parentRecyclerViewPosition = parentRecyclerViewPosition;
    }

    @Override
    public ItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_soru_fotograflari_row_layout, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ItemViewHolder holder, int position) {
        FotografDto fotografDto = arrayList.get(position);
        String imagePath =  context.getFilesDir()+File.separator+Enums.FOTOGRAF_FILE_PATH+ File.separator+fotografDto.getFotografYolu();
        Bitmap bmImg = GeneralHelper.getImageBitmap(imagePath);
        holder.imageViewFotograf.setImageBitmap(bmImg);





        holder.relativeLayoutFotograf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (itemClick == null) return;
                FotografDto fotografDto = arrayList.get(position);
                itemClick.onItemClick(v, fotografDto,fotografDto.getCevapFotografId(),parentRecyclerViewPosition);

            }
        });
        holder.relativeLayoutFotograf.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                if(itemClick==null) return false;

                itemClick.onLongPress(v,arrayList.get(position),fotografDto.getCevapFotografId(),parentRecyclerViewPosition);
                return true;
            }
        });
        toggleIcon(holder,fotografDto);
    }

    private void TamEkranFotografGoster(String imagePath) {
        Intent fullScreenIntent = new Intent(context, ActivityFullScreenImage.class);
        fullScreenIntent.putExtra("imagePath",imagePath);
        context.startActivity(fullScreenIntent);
    }

    @Override
    public int getItemCount() {
        if(arrayList!=null)
        return arrayList.size();
        return 0;
    }

    public void FotografiAc(){

    }
    private void toggleIcon(ItemViewHolder holder,FotografDto fotografDto) {
        ActivitySoruFotograflari activity = (ActivitySoruFotograflari)getActivity(context);


        if (activity.getAdapter().isItemSelected(fotografDto.getCevapFotografId())) {
            holder.checkBoxFotograf.setVisibility(View.VISIBLE);
            holder.checkBoxFotograf.setChecked(true);
        } else {
            holder.checkBoxFotograf.setChecked(false);
            holder.checkBoxFotograf.setVisibility(View.GONE);
        }
    }
    public interface OnItemClick {
        void onItemClick(View view, FotografDto fotografDto, int cevapFotografId,int parentPosition);
        void onLongPress(View view, FotografDto fotografDto, int cevapFotografId,int parentPosition);
    }
    public Activity getActivity(Context context) {
        if (context == null) return null;
        if (context instanceof Activity) return (Activity) context;
        if (context instanceof ContextWrapper) return getActivity(((ContextWrapper)context).getBaseContext());
        return null;
    }
}
