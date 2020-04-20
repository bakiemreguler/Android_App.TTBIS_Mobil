package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;

import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;

public class ActivityFullScreenImage extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_full_screen_image);

        ImageView fullScreenImageView = (ImageView) findViewById(R.id.fullScreenImageView);

        Intent callingActivityIntent = getIntent();
        if(callingActivityIntent != null) {
            String imagePath = callingActivityIntent.getExtras().getString("imagePath");

            if(imagePath != null && fullScreenImageView != null) {
                Bitmap bitMap = GeneralHelper.getImageBitmap(imagePath);
                fullScreenImageView.setImageBitmap(bitMap);

            }
        }
    }
}
