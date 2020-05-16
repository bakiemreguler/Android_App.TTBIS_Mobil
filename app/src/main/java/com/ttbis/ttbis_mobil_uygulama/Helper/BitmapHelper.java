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

    public static Bitmap CompressPhoto(Bitmap bitmap, Context context){
        try {
            Bitmap compressedBitmap = bitmap;
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            compressedBitmap.compress(Bitmap.CompressFormat.JPEG, 50, out);
            Bitmap decoded = BitmapFactory.decodeStream(new ByteArrayInputStream(out.toByteArray()));
            return decoded;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return bitmap;
        }
    }

}
