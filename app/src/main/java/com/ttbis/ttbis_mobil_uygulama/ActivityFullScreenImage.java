package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.util.FloatMath;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;

import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterImage;
import com.ttbis.ttbis_mobil_uygulama.Dao.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;

import java.util.ArrayList;
import java.util.ListIterator;
import java.util.stream.IntStream;

public class ActivityFullScreenImage extends AppCompatActivity {
    FotografDto selectedImage;
    ArrayList<FotografDto> fotografDtoArrayList;
    ViewPager2 viewPager2;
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
                    viewPager2 = findViewById(R.id.viewImagePager);
                    AdapterImage adapterImage = new AdapterImage(fotografDtoArrayList,viewPager2);
                    viewPager2.setAdapter(adapterImage);
                    int position = IntStream.range(0, fotografDtoArrayList.size())
                            .filter(i -> fotografDtoArrayList.get(i).getFotografYolu().equals(selectedImagePath))
                            .findFirst()
                            .orElse(-1);
                    selectedImage = fotografDtoArrayList.get(position);
                    viewPager2.setCurrentItem(position,false);
                    setViewPagerOnClick(viewPager2);
                }

            }
        }
    }

    private void setViewPagerOnClick(ViewPager2 viewPager) {
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                getSupportActionBar().setTitle(String.format( "Soru: %3d",fotografDtoArrayList.get(position).getSoruNo()));

            }
        });
    }


}
