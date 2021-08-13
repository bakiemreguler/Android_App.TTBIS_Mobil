package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

public class SharedPreferencesHelper {

    public static void PutIntegerSharedPreferences(Context ctx, String tag, Integer value){

        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(ctx);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putInt(tag, value);
        editor.commit();

    }

    public static boolean GetBooleanSharedPreferences(Context ctx, String tag){

        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(ctx);
        return sharedPref.getBoolean(tag, true);

    }

    public static boolean GetBooleanSharedPreferencesNightMode(Context ctx, String tag){

        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(ctx);
        return sharedPref.getBoolean(tag, false);

    }

    public static int GetTextSizePreference(Context ctx){
        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(ctx);
        return sharedPref.getInt("text_size",1);
    }

    public static Integer GetIntegerSharedPreferences(Context ctx, String tag){

        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(ctx);
        return sharedPref.getInt(tag,0);

    }

    public static void PutFloatSharedPreferences(Context ctx, String tag, Float value){

        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(ctx);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putFloat(tag, value);
        editor.commit();

    }

    public static float GetFloatSharedPreferences(Context ctx, String tag){

        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(ctx);
        return sharedPref.getFloat(tag, 0f);

    }
}
