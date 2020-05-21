package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;

import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.commons.io.FileUtils;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Calendar;

import static java.nio.file.Files.readAllBytes;

public class LogHelper {
    private static String getExceptionString(Context context, Exception ex, Enums.LOG_TYPES logType){

        try{
            PackageInfo pInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String version = pInfo.versionName;
            String kullaniciId = "";
            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                kullaniciId = String.valueOf(SessionUser.kullaniciBilgisi.getKullaniciId());
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                kullaniciId = String.valueOf(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

            StackTraceElement[] stackTraceElements = ex.getStackTrace();

            String className = stackTraceElements[0].getClassName();
            String fileName = stackTraceElements[0].getFileName();
            String methodName = stackTraceElements[0].getMethodName();
            String lineNumber = String.valueOf(stackTraceElements[0].getLineNumber());
            String exceptionMessage = ex.getMessage();
            String stackTraceString = Log.getStackTraceString(ex);


            String logText = "\r\n" + "Kullanıcı " + kullaniciId + " ," + Calendar.getInstance().getTime().toString() + "(v" + version + ")" + " -"+logType.name()+":";
            logText = logText + "\r\n" + "Class Name: " + className;
            logText = logText + "\r\n" + "File Name: " + fileName;
            logText = logText + "\r\n" + "Method Name: " + methodName;
            logText = logText + "\r\n" + "Line Number: " + lineNumber;
            logText = logText + "\r\n" + "Message: " + exceptionMessage;


            logText = logText +"\r\n"  + "Stack Trace: " + stackTraceString;
            logText = logText + "\r\n" + "-----------------------------------------";

            return logText;
        }
        catch(Exception e){
            return "";
        }

    }

    public static boolean WriteLog_Exception(Context context, Exception ex){

        try{
            File folderApp = new File(context.getFilesDir(), Enums.LOG_FILE_PATH);

            String logText = getExceptionString(context,ex,Enums.LOG_TYPES.ERROR);

            boolean folderAppCreated = true;
            if(!folderApp.exists())
                folderAppCreated = folderApp.mkdirs();

            if(folderAppCreated){
                File logFile = new File(folderApp, Enums.LOG_FILE_NAME_ERRORS);

                if(!logFile.exists()){
                    try {
                        logFile.createNewFile();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                try
                {
                    BufferedWriter buf = new BufferedWriter(new FileWriter(logFile, true));
                    buf.append(logText);
                    buf.newLine();
                    buf.close();
                }
                catch (IOException e)
                {
                    e.printStackTrace();
                }
            }

            return true;
        }
        catch (Exception e){
            return false;
        }

    }

    public static boolean WriteLog_Information(Context context, String txt){

        try{
            PackageInfo pInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String version = pInfo.versionName;
            String kullaniciId = "";
            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                kullaniciId = String.valueOf(SessionUser.kullaniciBilgisi.getKullaniciId());
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                kullaniciId = String.valueOf(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

            File folderApp = new File(context.getFilesDir(), Enums.LOG_FILE_PATH);
            txt = "Kullanıcı " + kullaniciId + " ," + Calendar.getInstance().getTime().toString() + "(v" + version + ") - INFO: " + txt;

            boolean folderAppCreated = true;
            if(!folderApp.exists())
                folderAppCreated = folderApp.mkdirs();

            if(folderAppCreated){
                File logFile = new File(folderApp, Enums.LOG_FILE_NAME_INFO);

                if(!logFile.exists()){
                    try {
                        logFile.createNewFile();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                try
                {
                    BufferedWriter buf = new BufferedWriter(new FileWriter(logFile, true));
                    buf.append(txt);
                    buf.newLine();
                    buf.close();
                }
                catch (IOException e)
                {
                    e.printStackTrace();
                }
            }

            return true;
        }
        catch (Exception ex){
            return false;
        }

    }

     public static boolean WriteCrashException(Context context, Exception ex){

        try{
            //File folderApp = new File(context.getFilesDir(), Enums.LOG_FILE_PATH);
            Path path = Paths.get(context.getFilesDir().toString(),Enums.LOG_FILE_PATH,Enums.CRASH_FILE_NAME);
            String logText = getExceptionString(context,ex,Enums.LOG_TYPES.CRASH);
            try
            {   File file = path.toFile();
                CryptHelper cryptHelper = CryptHelper.getInstance();

                if(file.exists()){
                    byte[] decrpyt= cryptHelper.decode(FileUtils.readFileToByteArray(file));
                    String watch = new String(decrpyt);
                    cryptHelper.appendStringToEncryptedFile(logText,file,context);
                }
                else {
                    if(!file.getParentFile().exists()){
                        file.getParentFile().mkdirs();
                    }
                    cryptHelper.createNewEncryptedFileFromString(path,logText,context);
                }
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }


            return true;
        }
        catch (Exception e){
            return false;
        }

    }
    public static boolean WriteCrashExceptionToExternalResource(Context context, Exception ex){

        try{
            String externalResource = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).toString();
            Path path = Paths.get(externalResource,Enums.CRASH_FILE_NAME);
            String logText = getExceptionString(context,ex,Enums.LOG_TYPES.CRASH);
            File file = path.toFile();
            if(!file.exists())
            file.createNewFile();
            try
            {
                BufferedWriter buf = new BufferedWriter(new FileWriter(file, true));
                buf.append(logText);
                buf.newLine();
                buf.close();
                return true;
            }
            catch (Exception e){

            }


            return false;
        }
        catch (Exception e){
            return false;
        }

    }


    public static boolean WriteLog_NotificationService(Context context, String txt){

        try{
            File folderApp = new File(context.getFilesDir(), Enums.LOG_FILE_PATH);
            txt = "\r\n" + Calendar.getInstance().getTime().toString() + " - INFO: " + txt;

            boolean folderAppCreated = true;
            if(!folderApp.exists())
                folderAppCreated = folderApp.mkdirs();

            if(folderAppCreated){
                File logFile = new File(folderApp, Enums.LOG_FILE_NAME_NOTIFICATION);

                if(!logFile.exists()){
                    try {
                        logFile.createNewFile();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                try
                {
                    BufferedWriter buf = new BufferedWriter(new FileWriter(logFile, true));
                    buf.append(txt);
                    buf.newLine();
                    buf.close();
                }
                catch (IOException e)
                {
                    e.printStackTrace();
                }
            }

            return true;
        }
        catch (Exception ex){
            return false;
        }

    }

    public static boolean WriteCrashExceptionToExternalResource(Context context, Exception ex){

        try{
            String externalResource = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).toString();
            Path path = Paths.get(externalResource,Enums.CRASH_FILE_NAME);
            String logText = getExceptionString(context,ex,Enums.LOG_TYPES.CRASH);
            File file = path.toFile();
            if(!file.exists())
                file.createNewFile();
            try
            {
                BufferedWriter buf = new BufferedWriter(new FileWriter(file, true));
                buf.append(logText);
                buf.newLine();
                buf.close();
                return true;
            }
            catch (Exception e){

            }


            return false;
        }
        catch (Exception e){
            return false;
        }

    }

}
