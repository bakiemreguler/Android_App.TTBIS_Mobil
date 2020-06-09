package com.ttbis.ttbis_mobil_uygulama;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.ttbis.ttbis_mobil_uygulama.CustomUI.CustomViewPager;
import com.ttbis.ttbis_mobil_uygulama.CustomUI.TouchImageView;
import com.ttbis.ttbis_mobil_uygulama.Dto.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ActivityFullScreenImage extends AppCompatActivity {
    ArrayList<FotografDto> fotografDtoArrayList;
    CustomViewPager viewPager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_full_screen_image);

        Intent callingActivityIntent = getIntent();
        if(callingActivityIntent != null) {
            Bundle bundle = callingActivityIntent.getExtras();
            if(bundle != null) {
                this.fotografDtoArrayList =  bundle.getParcelableArrayList("images");
                String selectedImagePath = bundle.getString("selectedImagePath");
                if(selectedImagePath!=null&&fotografDtoArrayList!=null){
                    viewPager = findViewById(R.id.viewImagePager);
                    viewPager.setAdapter(new ImagePagerAdapter(fotografDtoArrayList
                            .stream()
                            .map(FotografDto::getFotografYolu)
                            .collect(Collectors.toList())
                            ));
                    viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
                        @Override
                        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                            getSupportActionBar().setTitle(String.format( "Soru: %3d",fotografDtoArrayList.get(position).getSoruNo()));

                        }

                        @Override
                        public void onPageSelected(int position) {

                        }

                        @Override
                        public void onPageScrollStateChanged(int state) {

                        }
                    });
                }

            }
        }
    }
    class ImagePagerAdapter extends PagerAdapter{
        List<String> imageList;
         ImagePagerAdapter(List<String> imageList) {
            this.imageList = imageList;
        }
        @Override
        public int getCount() {
            return (null!=imageList)?imageList.size():0;
        }
        @Override
        public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
            return view==object;
        }
        @NonNull
        @Override
        public Object instantiateItem(@NonNull ViewGroup container, int position) {
            TouchImageView touchImageView = new TouchImageView(getApplicationContext());
            Glide.with(getApplicationContext())
                    .asBitmap()
                    .load(Uri.fromFile(new File(getFotografFolderPath()+imageList.get(position))))
                    .thumbnail(0.2f)
                    .into(touchImageView);
            container.addView(touchImageView);
             return touchImageView;
        }
        @Override
        public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
            container.removeView((View) object);
        }
    }
    private String getFotografFolderPath(){
        return   getApplicationContext().getFilesDir()+ File.separator+ Enums.FOTOGRAF_FILE_PATH+ File.separator;
    }
}
