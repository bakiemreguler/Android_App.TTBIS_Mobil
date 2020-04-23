package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.ttbis.ttbis_mobil_uygulama.CustomViews.ZoomableImageView;
import com.ttbis.ttbis_mobil_uygulama.Dao.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

public class AdapterImage extends RecyclerView.Adapter<AdapterImage.ViewHolder>{
    private ArrayList<FotografDto> imageItems;
    private ViewPager2 viewPager2;

    public AdapterImage(ArrayList<FotografDto> imageItems,ViewPager2 viewPager2) {
        this.imageItems = imageItems;

        this.viewPager2 = viewPager2;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.layout_item_full_screen_image,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.setImage(imageItems.get(position).getFotografYolu());

    }

    @Override
    public int getItemCount() {
        return imageItems.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private ZoomableImageView imageView;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.ivFullScreenImage);
        }

        void setImage(String path){
            File file = new File(getFotografFolderPath()+path);
            if(file.exists()){
                imageView.setImageURI(Uri.fromFile(file));

            }
        }
        private String getFotografFolderPath(){
            return   itemView.getContext().getFilesDir()+ File.separator+ Enums.FOTOGRAF_FILE_PATH+ File.separator;
        }
    }
}
