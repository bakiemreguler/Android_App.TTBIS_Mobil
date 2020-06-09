package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.view.View;
import android.widget.EditText;

import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class ValidationHelper {

    public static boolean IsJobServiceOn(int jobId, Context mContext) {
        JobScheduler scheduler = (JobScheduler) mContext.getSystemService( Context.JOB_SCHEDULER_SERVICE ) ;

        boolean hasBeenScheduled = false ;

        for ( JobInfo jobInfo : scheduler.getAllPendingJobs() ) {
            if ( jobInfo.getId() == jobId ) {
                hasBeenScheduled = true ;
                break ;
            }
        }

        return hasBeenScheduled ;
    }

    public static boolean IsInternetConnectionExist(Context mContext) {
        ConnectivityManager cm =
                (ConnectivityManager) mContext.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null && netInfo.isConnectedOrConnecting()) {
            return true;
        }
        return false;
    }

    public static boolean IsLocationEnabled(Context mContext) {
        LocationManager lm = (LocationManager)mContext.getSystemService(Context.LOCATION_SERVICE);
        boolean gps_enabled = false;

        try
        {
            gps_enabled = lm.isProviderEnabled(LocationManager.GPS_PROVIDER);
        }
        catch(Exception ex)
        {
            return false;
        }

        return gps_enabled;
    }

    public static boolean VknDogrulama(String vkn) {

        try{
            int tmp;
            int sum = 0;
            if (vkn != null && vkn.length() == 10) {
                int lastDigit = Character.getNumericValue(vkn.charAt(9));
                for (int i = 0; i < 9; i++) {
                    int digit = Character.getNumericValue(vkn.charAt(i));
                    tmp = (digit + 10 - (i + 1)) % 10;
                    sum = (int) (tmp == 9 ? sum + tmp : sum + ((tmp * (Math.pow(2, 10 - (i + 1)))) % 9));
                }
                return lastDigit == (10 - (sum % 10)) % 10;
            }
            return false;
        }
        catch (Exception ex){
            return false;
        }

    }

    public static boolean TcDogrulama(String tc) {
        if (!StringHelper.IsStringValid(tc) || tc.length() != 11 || !tc.matches("^([1-9]{1}[0-9]{10})$")) {
            return false;
        }
        int oddNumberTotal = 0;
        int evenNumberTotal = 0;
        int total = 0;
        int tenthNumber = 0;
        int eleventhNumber = 0;
        for (int i = 0; i < 11; i++) {
            int charNumber = Character.getNumericValue(tc.toCharArray()[i]);
            if (i == 0 || i == 2 || i == 4 || i == 6 || i == 8) {
                oddNumberTotal = oddNumberTotal + charNumber;
                total = total + charNumber;
            } else if (i == 1 || i == 3 || i == 5 || i == 7) {
                evenNumberTotal = evenNumberTotal + charNumber;
                total = total + charNumber;
            } else if (i == 9) {
                tenthNumber = charNumber;
                total = total + charNumber;
            } else if (i == 10) {
                eleventhNumber = charNumber;
            }
        }
        return ((((oddNumberTotal * 7) - evenNumberTotal) % 10) == tenthNumber) && ((total % 10) == eleventhNumber) && (eleventhNumber % 2 == 0);
    }

    public static boolean CheckRequiredEdittext(List<EditText> elements, Context context){
        try{
            boolean isSuccess = true;

            for (int i=0; i<elements.size(); i++){
                String value = elements.get(i).getText().toString();
                if(!StringHelper.IsStringValid(value)){
                    isSuccess = false;
                    ToggleEdittextBackground(elements.get(i), context, false);
                }
                else{
                    ToggleEdittextBackground(elements.get(i), context, true);
                }
            }

            return isSuccess;
        }
        catch (Exception ex){
            return false;
        }
    }

    public static void ToggleEdittextBackground(EditText viewToControl, Context context, boolean isSuccess){
        if(isSuccess){
            viewToControl.setBackground(context.getResources().getDrawable(R.drawable.edittext_bordered));
        }
        else{
            viewToControl.setBackground(context.getResources().getDrawable(R.drawable.edittext_bordered_error));
        }

    }

}
