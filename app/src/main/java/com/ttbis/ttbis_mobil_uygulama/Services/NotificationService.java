package com.ttbis.ttbis_mobil_uygulama.Services;

import android.annotation.SuppressLint;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.AsyncTask;

import androidx.core.app.NotificationCompat;

import com.ttbis.ttbis_mobil_uygulama.ActivityLogin;
import com.ttbis.ttbis_mobil_uygulama.ActivitySplash;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.NotificationFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.BildirimDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.NotificationDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Bildirim;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;
import java.util.List;

import static com.ttbis.ttbis_mobil_uygulama.Applications.NotificationChannelApplication.CHANNEL_ID;

@SuppressLint("SpecifyJobSchedulerIdRange")
public class NotificationService extends JobService {

    private BildirimKontroluTask bildirimKontroluTask;

    @SuppressLint("StaticFieldLeak")
    @Override
    public boolean onStartJob(final JobParameters jobParameters) {

        //region Bildirim Kontrolü Yapan İşlem

        bildirimKontroluTask = new BildirimKontroluTask(){

            @Override
            protected void onPostExecute(List<NotificationDTO> notifications) {
                if(notifications != null){
                    KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());
                    if(kodAlanlariDatabase.VerilerMevcutMu()){
                        if(notifications != null && notifications.size() > 0){
                            for(NotificationDTO notificationDTO : notifications){
                                InsertNotification(notificationDTO);
                                CreateNotification(notificationDTO);
                            }
                            new BildirimOkunduYapTask().execute(notifications.get(0).userId);
                        }
                    }
                }

                jobFinished(jobParameters, false);
            }

        };

        bildirimKontroluTask.execute();

        //endregion

        return true;
    }

    @Override
    public boolean onStopJob(JobParameters params) {

        bildirimKontroluTask.cancel(true);
        return false;

    }

    public boolean CreateNotification(NotificationDTO notificationDTO){

        try{
            Intent intent = new Intent(getApplicationContext(), ActivitySplash.class);
            PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, intent, PendingIntent.FLAG_UPDATE_CURRENT);

            Uri alarmSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

            NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

            NotificationCompat.Builder notification = new NotificationCompat.Builder(getApplicationContext(), CHANNEL_ID)
                    .setContentTitle(notificationDTO.notificationTipi)
                    .setContentText(notificationDTO.icerik)
                    .setSmallIcon(R.drawable.kulturlogo)
                    .setAutoCancel(true)
                    .setDefaults(NotificationCompat.DEFAULT_ALL)
                    .setContentIntent(pendingIntent)
                    .setSound(alarmSound)
                    .setVibrate(new long[] { 1000, 1000, 1000, 1000, 1000 });

            manager.notify(notificationDTO.notificationId, notification.build());
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
            return false;
        }

    }

    public boolean InsertNotification(NotificationDTO notificationDTO){
        try{
            Bildirim bildirim = new Bildirim();

            bildirim.setBildirimId(notificationDTO.notificationId);
            bildirim.setTarih(notificationDTO.createdDate);
            bildirim.setKullaniciId(notificationDTO.userId);
            bildirim.setIcerik(notificationDTO.icerik);
            bildirim.setEvrakId(notificationDTO.evrakId);
            bildirim.setBildirimTipId(notificationDTO.notificationTipId);
            bildirim.setBaslik(notificationDTO.baslik);

            BildirimDatabase bildirimDatabase = new BildirimDatabase(getApplicationContext());
            return bildirimDatabase.InsertBildirim(bildirim);
        }
        catch (Exception ex){
            return false;
        }
    }

    class BildirimKontroluTask extends AsyncTask<Void, Void, List<NotificationDTO>> {

        @Override
        protected List<NotificationDTO> doInBackground(Void... voids) {

            try{
                int varsayilanKullaniciId = SharedPreferencesHelper.GetIntegerSharedPreferences(getApplicationContext(), Enums.SharedTagKullaniciId);
                if(varsayilanKullaniciId > 0){
                    List<NameValuePair> params = new ArrayList<>();
                    params.add(new BasicNameValuePair("userId", String.valueOf(varsayilanKullaniciId)));
                    ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.GET_NOTIFICATION_URL, params);

                    if(apiResult != null && apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                        List<NotificationDTO> notifications = NotificationFunctions.GetNotificationFromJson(getApplicationContext(), apiResult.jsonObject);
                        return notifications;
                    }
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_NotificationService(getApplicationContext(), ex.getMessage());
            }

            return null;
        }

    }

    class BildirimOkunduYapTask extends AsyncTask<Integer, Void, Void> {

        @Override
        protected Void doInBackground(Integer... integers) {

            try{
                int userId = integers[0];
                if(userId > 0){
                    List<NameValuePair> params = new ArrayList<>();
                    params.add(new BasicNameValuePair("userId", String.valueOf(userId)));
                    ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.GET_NOTIFICATION_MOBILE_ALINDI, params);
                }
            }
            catch (Exception ex){

            }

            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
        }
    }

}


