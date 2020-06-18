package com.ttbis.ttbis_mobil_uygulama.Workers;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.Data;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.Helper.CryptHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SendCrashReportWorker extends Worker {
    private Context context;

    public SendCrashReportWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
        this.context = context;
    }

    @NonNull
    @Override
    public Result doWork() {

        if(getRunAttemptCount()>5){
            return Result.failure();
        }
        Context context =getApplicationContext();
        File folderApp = new File(getApplicationContext().getFilesDir(), Enums.LOG_FILE_PATH);
        CryptHelper cryptHelper = CryptHelper.getInstance();
        File crashFile = new File(folderApp, Enums.CRASH_FILE_NAME);

        try{
            Date guncellemeTarihi = new Date(crashFile.lastModified());
            DateFormat dateFormat = new SimpleDateFormat("ddmmyyyy");
            String tarihString = dateFormat.format(guncellemeTarihi);
            File tempFile = File.createTempFile(tarihString+"_crashLogs", ".txt", context.getCacheDir());
            byte[] encryptedBytes = FileUtils.readFileToByteArray(crashFile);
            byte[] decryptedBytes = cryptHelper.decode(encryptedBytes);
            FileUtils.writeByteArrayToFile(tempFile,decryptedBytes);
            Data data = getInputData();
            int kullaniciId = data.getInt("kullaniciId",0);
            int kullaniciTipi = data.getInt("kullaniciTipi",-1);
            String queryString =String.format("?userId=%d",kullaniciId);
            if(kullaniciTipi==Enums.GIRIS_TIPLERI.KONTROLOR.ordinal()){
                queryString = String.format("?userId=%d&userType=%d",kullaniciId,Enums.GIRIS_TIPLERI.KONTROLOR.ordinal());

            }
            else if(kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI.ordinal()){
                queryString = String.format("?userId=%d&userType=%d",kullaniciId,Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI.ordinal());

            }

            ApiResult result = ApiFunctions.DoHttpPostWithFile(context, Enums.SEND_CRASH_URL+queryString, tempFile);
            if(result.isSuccess){
                FileUtils.cleanDirectory(tempFile.getParentFile());
                crashFile.delete();
                return Result.success();
            }
            else {
                return Result.retry();

            }
        }
        catch(Exception ex) {
            return Result.retry();

        }



    }


    }

