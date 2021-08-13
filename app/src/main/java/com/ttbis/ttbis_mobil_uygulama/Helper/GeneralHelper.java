package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.preference.PreferenceManager;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.io.File;
import java.security.MessageDigest;

public class GeneralHelper {

    /**
     * Kullanıcıya Başarılı, Hata ve Uyarı Mesajları Çıkaran Dialog Yapısıdır.
     * @param type --> Enum Mesaj Tipi
     * @param message --> String Gösterilecek Mesaj
     * @param activity --> Current Activity
     */
    public static void ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES type, final String message, final Activity activity) {

        final Context mContext = activity.getApplicationContext();
        AlertDialog dialogAnim = new AlertDialog.Builder(activity).create();
        LayoutInflater layoutInflater = activity.getLayoutInflater();
        View toastView = layoutInflater.inflate(R.layout.layout_dialog_notification, null);

        TextView textMessage = (TextView) toastView.findViewById(R.id.textViewMessageDialogBildirim);
        TextView textBaslik = (TextView) toastView.findViewById(R.id.textViewBaslikDialogBildirim);

        int stringResourceId = 0; // Başlık String
        int colorTextResourceId = 0; // Yazı Rengi
        int colorBackgroundResourceId = 0; //Background Rengi

        switch (type){
            case SUCCESS:
                stringResourceId = R.string.dialogMesaj_basariliIslem;
                colorTextResourceId = R.color.colorSuccessText;
                colorBackgroundResourceId = R.color.colorSuccessBackground;
                break;
            case ERROR:
                stringResourceId = R.string.dialogMesaj_basarisizIslem;
                colorTextResourceId = R.color.colorErrorText;
                colorBackgroundResourceId = R.color.colorErrorBackground;
                break;
            case INFO:
                stringResourceId = R.string.dialogMesaj_bilgilendirme;
                colorTextResourceId = R.color.colorInfoText;
                colorBackgroundResourceId = R.color.colorInfoBackground;
                break;
            case WARNING:
                stringResourceId = R.string.dialogMesaj_uyari;
                colorTextResourceId = R.color.colorWarningText;
                colorBackgroundResourceId = R.color.colorWarningBackground;
                break;
        }

        textMessage.setText(message);

        textBaslik.setText(activity.getResources().getString(stringResourceId));
        textBaslik.setTextColor(mContext.getResources().getColor(colorTextResourceId));
        textBaslik.setBackgroundColor(mContext.getResources().getColor(colorBackgroundResourceId));

        dialogAnim.getWindow().getAttributes().windowAnimations = R.style.DialogSlideAnim;
        dialogAnim.setView(toastView);
        dialogAnim.show();

    }

    public static AlertDialog ShowSnackDialogAndRedirect(Enums.DIALOG_MESSAGE_TYPES type, final String message, final Activity activity) {

        final Context mContext = activity.getApplicationContext();
        AlertDialog dialogAnim = new AlertDialog.Builder(activity).create();
        LayoutInflater layoutInflater = activity.getLayoutInflater();
        View toastView = layoutInflater.inflate(R.layout.layout_dialog_notification, null);

        TextView textMessage = (TextView) toastView.findViewById(R.id.textViewMessageDialogBildirim);
        TextView textBaslik = (TextView) toastView.findViewById(R.id.textViewBaslikDialogBildirim);

        int stringResourceId = 0; // Başlık String
        int colorTextResourceId = 0; // Yazı Rengi
        int colorBackgroundResourceId = 0; //Background Rengi

        switch (type){
            case SUCCESS:
                stringResourceId = R.string.dialogMesaj_basariliIslem;
                colorTextResourceId = R.color.colorSuccessText;
                colorBackgroundResourceId = R.color.colorSuccessBackground;
                break;
            case ERROR:
                stringResourceId = R.string.dialogMesaj_basarisizIslem;
                colorTextResourceId = R.color.colorErrorText;
                colorBackgroundResourceId = R.color.colorErrorBackground;
                break;
            case INFO:
                stringResourceId = R.string.dialogMesaj_bilgilendirme;
                colorTextResourceId = R.color.colorInfoText;
                colorBackgroundResourceId = R.color.colorInfoBackground;
                break;
            case WARNING:
                stringResourceId = R.string.dialogMesaj_uyari;
                colorTextResourceId = R.color.colorWarningText;
                colorBackgroundResourceId = R.color.colorWarningBackground;
                break;
        }

        textMessage.setText(message);

        textBaslik.setText(activity.getResources().getString(stringResourceId));
        textBaslik.setTextColor(mContext.getResources().getColor(colorTextResourceId));
        textBaslik.setBackgroundColor(mContext.getResources().getColor(colorBackgroundResourceId));

        dialogAnim.getWindow().getAttributes().windowAnimations = R.style.DialogSlideAnim;
        dialogAnim.setView(toastView);
        dialogAnim.show();

        return dialogAnim;

    }

    /**
     * Api Metodu Tüketimi Sonrasında Hata Oluşması Durumunda Yapılacak İşlemleri İçerir.
     * Kullanıcıya Mesaj Dialog Gösterilir.
     * Eğer Hata Mobil Taraftan Kaynaklanıyorsa ApiResult İçindeki Hata Mesajı,
     * Eğer Api Tarafından Kaynaklanıyorsa Message Parametresi Dikkate Alınacaktır.
     * @param apiResult --> ApiResult Sınıfı
     * @param message --> Apiden Gelen Hata Sonucu Verilecek Mesaj
     * @param activity --> Current Activity
     */
    public static void ApiExceptionOperations(ApiResult apiResult, String message, Activity activity){

        switch (apiResult.app_result_code){
            case ERROR:
                ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, message, activity);
                break;
            case NO_INTERNET:
                ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, apiResult.errorMessage, activity);
                break;
            case INTERNAL_ERROR:
                ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, apiResult.errorMessage, activity);
                break;
            case NO_SESSION:
                ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, message, activity);
                break;
            default:
                ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, activity.getResources().getString(R.string.bir_hata_olustu), activity);
                break;
        }

    }

    public static void SetListViewHeight(ListView listView) {
        ListAdapter myListAdapter = listView.getAdapter();


        if (myListAdapter == null) {


            //do nothing return null


            return;


        }


        //set listAdapter in loop for getting final size


        int totalHeight = 0;


        for (int size = 0; size < myListAdapter.getCount(); size++) {


            View listItem = myListAdapter.getView(size, null, listView);


            listItem.measure(0, 0);


            totalHeight += listItem.getMeasuredHeight();


        }


        //setting listview item in adapter


        ViewGroup.LayoutParams params = listView.getLayoutParams();


        params.height = totalHeight + (listView.getDividerHeight() * (myListAdapter.getCount()));


        listView.setLayoutParams(params);
    }

    public static Bitmap getImageBitmap(String imagePath){

        File imgFile = new  File(imagePath);

        if(imgFile.exists()){

            Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
            return myBitmap;
        }
        return null;
    }

    public static Drawable GetDrawableByName(Context context, String name) {

        try{
            int resourceId = context.getResources().getIdentifier(name, "drawable", context.getPackageName());
            return context.getResources().getDrawable(resourceId);
        }
        catch (Exception ex){
            return null;
        }

    }

    public static void SetAlertDialogWidth(Activity context, float weight, AlertDialog dialog){

        try{
            DisplayMetrics displayMetrics = new DisplayMetrics();
            context.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int displayWidth = displayMetrics.widthPixels;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(dialog.getWindow().getAttributes());
            int dialogWindowWidth = (int) (displayWidth * weight);
            layoutParams.width = dialogWindowWidth;
            layoutParams.height = WindowManager.LayoutParams.WRAP_CONTENT;
            dialog.getWindow().setAttributes(layoutParams);
            dialog.getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|WindowManager.LayoutParams.FLAG_ALT_FOCUSABLE_IM);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context.getApplicationContext(), ex);
        }

    }

    public static String SifreleSha(String input){
        try{
            String inputSha = "";
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            byte[] messageDigest = md.digest(input.getBytes());
            for(byte b : messageDigest){
                inputSha += String.format("%02x", b);
            }
            return inputSha;
        }
        catch (Exception ex){
            return "";
        }
    }

}
