package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import androidx.core.graphics.BitmapCompat;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

public class BitmapHelper {

    public static List<Bitmap> CompressPhoto(Bitmap bitmap, Context context){
        try {
            Bitmap compressedBitmap = bitmap;
            List<Bitmap> bitmaps = new ArrayList<>();

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            compressedBitmap.compress(Bitmap.CompressFormat.JPEG, 50, out);
            Bitmap decoded = BitmapFactory.decodeStream(new ByteArrayInputStream(out.toByteArray()));

            bitmaps.add(bitmap);
            bitmaps.add(decoded);
            return bitmaps;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

}
