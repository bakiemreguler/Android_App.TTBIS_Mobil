package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.util.Base64;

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

    public static Bitmap SetOriantationFixed(String path, Bitmap bitmap){

        try{
            path = path.replace("file:///", "");
            ExifInterface exif = new ExifInterface(path);
            int orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
            int rotationInDegrees = 0;

            switch (orientation) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    rotationInDegrees = 90;
                    break;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    rotationInDegrees = 180;
                    break;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    rotationInDegrees = 270;
                    break;
            }

            Matrix matrix = new Matrix();
            matrix.postRotate(rotationInDegrees);
            Bitmap scaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
            Bitmap rotatedBitmap = Bitmap.createBitmap(scaledBitmap, 0, 0, scaledBitmap.getWidth(), scaledBitmap.getHeight(), matrix, false);

            return rotatedBitmap;
        }
        catch (Exception ex){
            return bitmap;
        }

    }

}
