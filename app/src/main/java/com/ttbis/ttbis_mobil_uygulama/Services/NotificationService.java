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
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import static com.ttbis.ttbis_mobil_uygulama.Applications.NotificationChannelApplication.CHANNEL_ID;

public class NotificationService extends JobService {

    private BildirimKontroluTask bildirimKontroluTask;

    @SuppressLint("StaticFieldLeak")
    @Override
    public boolean onStartJob(final JobParameters jobParameters) {

        bildirimKontroluTask = new BildirimKontroluTask(){

            @Override
            protected void onPostExecute(Integer bildirimDurumu) {

                LogHelper.WriteLog_Information(getApplicationContext(), "Servis Çalıştı");
                CreateNotification("Test Başlığı", "Test İçeriği");
                jobFinished(jobParameters, false);

            }

        };

        bildirimKontroluTask.execute();
        return true;
    }

    @Override
    public boolean onStopJob(JobParameters params) {

        bildirimKontroluTask.cancel(true);
        return false;

    }

    public void CreateNotification(String title, String content){
        Intent intent = new Intent(getApplicationContext(), ActivityLogin.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, intent, PendingIntent.FLAG_UPDATE_CURRENT);

        Uri alarmSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        NotificationCompat.Builder notification = new NotificationCompat.Builder(getApplicationContext(), CHANNEL_ID)
                .setContentTitle(title)
                .setContentText(content)
                .setSmallIcon(R.mipmap.ic_launcher_round)
                .setAutoCancel(true)
                .setDefaults(NotificationCompat.DEFAULT_ALL)
                .setContentIntent(pendingIntent)
                .setSound(alarmSound);

        manager.notify(1, notification.build());
    }

    class BildirimKontroluTask extends AsyncTask<Void, Void, Integer> {

        @Override
        protected Integer doInBackground(Void... voids) {
            return 0;
        }
    }

}


