package com.ttbis.ttbis_mobil_uygulama.Workers;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.Helper.CryptHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;

import org.apache.commons.io.FileUtils;

import java.io.File;

public class SendCrashReportWorker extends Worker {
    private Context context;

    public SendCrashReportWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
        this.context = context;
    }
    private static final String TAG = SendCrashReportWorker.class.getSimpleName();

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
            File tempFile = File.createTempFile("crashes", ".txt", context.getCacheDir());
            byte[] encryptedBytes = FileUtils.readFileToByteArray(crashFile);
            byte[] decryptedBytes = cryptHelper.decode(encryptedBytes);
            String deneme = new String(decryptedBytes);
            FileUtils.writeByteArrayToFile(tempFile,decryptedBytes);
            ApiResult result = ApiFunctions.DoHttpPostWithFile(context, "http://192.168.1.29:3000/api/deneme/deneme", tempFile);
            if(result.isSuccess){
                FileUtils.cleanDirectory(tempFile.getParentFile());
                FileUtils.cleanDirectory(crashFile.getParentFile());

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

