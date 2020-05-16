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
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.NotificationFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.Dto.NotificationDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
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
            protected void onPostExecute(NotificationDTO notificationDTO) {
                if(notificationDTO == null){
                    LogHelper.WriteLog_NotificationService(getApplicationContext(), "Notification Yok!");
                }
                else{
                    LogHelper.WriteLog_NotificationService(getApplicationContext(), "Notification Var!");
                    CreateNotification(notificationDTO);
                }

                /*NotificationDTO notificationDTO_Test = new NotificationDTO();
                notificationDTO_Test.userId = 59;
                notificationDTO_Test.notificationTipId = 0;
                notificationDTO_Test.notificationTipi = "";
                notificationDTO_Test.icerik = "Mobil Uygulama Versiyonu Güncellenmiştir. Uygulamayı Kullanabilmeniz İçin Güncel Versiyonu İndirmeniz Gerekmektedir.";
                notificationDTO_Test.baslik = "Mobil Uygulama Versiyonu Hakkında";
                notificationDTO_Test.evrakId = 0;
                notificationDTO_Test.notificationId = 0;

                CreateNotification(notificationDTO_Test);*/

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
            Intent intent = new Intent(getApplicationContext(), ActivityLogin.class);
            PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, intent, PendingIntent.FLAG_UPDATE_CURRENT);

            Uri alarmSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

            NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

            NotificationCompat.Builder notification = new NotificationCompat.Builder(getApplicationContext(), CHANNEL_ID)
                    .setContentTitle(notificationDTO.baslik)
                    .setContentText(notificationDTO.icerik)
                    .setSmallIcon(R.drawable.kulturlogo)
                    .setAutoCancel(true)
                    .setDefaults(NotificationCompat.DEFAULT_ALL)
                    .setContentIntent(pendingIntent)
                    .setSound(alarmSound)
                    .setVibrate(new long[] { 1000, 1000, 1000, 1000, 1000 });

            manager.notify(1, notification.build());
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
            return false;
        }

    }

    class BildirimKontroluTask extends AsyncTask<Void, Void, NotificationDTO> {

        @Override
        protected NotificationDTO doInBackground(Void... voids) {

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
                List<NameValuePair> params = new ArrayList<>();
                params.add(new BasicNameValuePair("userId", String.valueOf(SessionUser.kullaniciBilgisi.getKullaniciId())));
                ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.GET_NOTIFICATION_URL, params);

                if(apiResult != null && apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    NotificationDTO notificationDTO = NotificationFunctions.GetNotificationFromJson(getApplicationContext(), apiResult.jsonObject);
                    if(notificationDTO != null){
                        return notificationDTO;
                    }
                }
            }

            return null;
        }

    }

}


