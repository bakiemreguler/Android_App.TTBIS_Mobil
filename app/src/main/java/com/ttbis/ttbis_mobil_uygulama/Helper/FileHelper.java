package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;

import androidx.annotation.RequiresApi;

import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.util.Zip4jConstants;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class FileHelper {

    public static String Base64EvrakYukle(Context context, String base64File){

        try{
            String p = StringHelper.GenerateGuid() + ".pdf";
            byte[] inputData = Base64.decode(base64File, Base64.DEFAULT);

            File path = new File(context.getFilesDir(), Enums.EVRAK_FILE_PATH);
            if(!path.exists()){
                path.mkdirs();
            }
            File outFile = new File(path, p);
            FileOutputStream outputStream = new FileOutputStream(outFile);
            outputStream.write(inputData);
            outputStream.close();

            return p;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return "";
        }

    }

    public static String FotografYukle(Context context, Bitmap bitmap){

        try{
            String p = StringHelper.GenerateGuid() + ".jpg";

            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream .toByteArray();

            File path = new File(context.getFilesDir(), Enums.FOTOGRAF_FILE_PATH);
            if(!path.exists()){
                path.mkdirs();
            }
            File outFile = new File(path, p);
            FileOutputStream outputStream = new FileOutputStream(outFile);
            outputStream.write(byteArray);
            outputStream.close();

            return p;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return "";
        }

    }

    public static String readFile(Context context) {
        File folderApp = new File(context.getFilesDir(), Enums.LOG_FILE_PATH);
        File logFile = new File(folderApp, Enums.LOG_FILE_NAME_NOTIFICATION);
        StringBuilder text = new StringBuilder();
        try {
            BufferedReader br = new BufferedReader(new FileReader(logFile));
            String line;
            while ((line = br.readLine()) != null) {
                text.append(line);
                text.append('\n');
            }
            br.close();
        } catch (IOException e) { }
        String result = text.toString();
        return result;
    }

    public static void ZipLogFile(Context context){

        try{
            int BUFFER_SIZE = 6 * 1024;

            File folderApp = new File(context.getFilesDir(), Enums.LOG_FILE_PATH);
            File logZipFile = new File(folderApp, Enums.LOG_ZIP_NAME);
            File logFile = new File(folderApp, Enums.LOG_FILE_NAME_ERRORS);
            File logFileInfo = new File(folderApp, Enums.LOG_FILE_NAME_INFO);

            BufferedInputStream origin = null;
            ZipOutputStream out = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(logZipFile.getAbsolutePath())));

            try {
                byte data[] = new byte[BUFFER_SIZE];

                FileInputStream fi = new FileInputStream(logFile.getAbsolutePath());
                origin = new BufferedInputStream(fi, BUFFER_SIZE);
                try {
                    ZipEntry entry = new ZipEntry(logFile.getAbsolutePath().substring(logFile.getAbsolutePath().lastIndexOf("/") + 1));
                    out.putNextEntry(entry);
                    int count;
                    while ((count = origin.read(data, 0, BUFFER_SIZE)) != -1) {
                        out.write(data, 0, count);
                    }
                }
                catch (Exception ex){
                    LogHelper.WriteLog_Exception(context, ex);
                }
                finally {
                    origin.close();
                }


                byte data2[] = new byte[BUFFER_SIZE];

                FileInputStream fi2 = new FileInputStream(logFileInfo.getAbsolutePath());
                origin = new BufferedInputStream(fi2, BUFFER_SIZE);
                try {
                    ZipEntry entry = new ZipEntry(logFileInfo.getAbsolutePath().substring(logFileInfo.getAbsolutePath().lastIndexOf("/") + 1));
                    out.putNextEntry(entry);
                    int count;
                    while ((count = origin.read(data2, 0, BUFFER_SIZE)) != -1) {
                        out.write(data2, 0, count);
                    }
                }
                catch (Exception ex){
                    LogHelper.WriteLog_Exception(context, ex);
                }
                finally {
                    origin.close();
                }

                File dbFile = new File("/data/data/com.ttbis.ttbis_mobil_uygulama/databases/TTBISMOBILDB");
                File dbFileShm = new File("/data/data/com.ttbis.ttbis_mobil_uygulama/databases/TTBISMOBILDB-shm");
                File dbFileWal = new File("/data/data/com.ttbis.ttbis_mobil_uygulama/databases/TTBISMOBILDB-wal");

                byte dbFileData[] = new byte[BUFFER_SIZE];
                byte dbFileShmData[] = new byte[BUFFER_SIZE];
                byte dbFileWalData[] = new byte[BUFFER_SIZE];

                FileInputStream fiDbFileData = new FileInputStream(dbFile.getAbsolutePath());
                origin = new BufferedInputStream(fiDbFileData, BUFFER_SIZE);
                try {
                    ZipEntry entry = new ZipEntry(dbFile.getAbsolutePath().substring(dbFile.getAbsolutePath().lastIndexOf("/") + 1));
                    out.putNextEntry(entry);
                    int count;
                    while ((count = origin.read(dbFileData, 0, BUFFER_SIZE)) != -1) {
                        out.write(dbFileData, 0, count);
                    }
                }
                catch (Exception ex){
                    LogHelper.WriteLog_Exception(context, ex);
                }
                finally {
                    origin.close();
                }

                FileInputStream fiDbFileShmData = new FileInputStream(dbFileShm.getAbsolutePath());
                origin = new BufferedInputStream(fiDbFileShmData, BUFFER_SIZE);
                try {
                    ZipEntry entry = new ZipEntry(dbFileShm.getAbsolutePath().substring(dbFileShm.getAbsolutePath().lastIndexOf("/") + 1));
                    out.putNextEntry(entry);
                    int count;
                    while ((count = origin.read(dbFileShmData, 0, BUFFER_SIZE)) != -1) {
                        out.write(dbFileShmData, 0, count);
                    }
                }
                catch (Exception ex){
                    LogHelper.WriteLog_Exception(context, ex);
                }
                finally {
                    origin.close();
                }

                FileInputStream fiDbFileWalData = new FileInputStream(dbFileWal.getAbsolutePath());
                origin = new BufferedInputStream(fiDbFileWalData, BUFFER_SIZE);
                try {
                    ZipEntry entry = new ZipEntry(dbFileWal.getAbsolutePath().substring(dbFileWal.getAbsolutePath().lastIndexOf("/") + 1));
                    out.putNextEntry(entry);
                    int count;
                    while ((count = origin.read(dbFileWalData, 0, BUFFER_SIZE)) != -1) {
                        out.write(dbFileWalData, 0, count);
                    }
                }
                catch (Exception ex){
                    LogHelper.WriteLog_Exception(context, ex);
                }
                finally {
                    origin.close();
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(context, ex);
            }
            finally {
                out.close();
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
        }

    }

    public static void ZipLogFileWithPassword(Context context){

        try{
            File folderApp = new File(context.getFilesDir(), Enums.LOG_FILE_PATH);
            File logZipFile = new File(folderApp, Enums.LOG_ZIP_NAME);
            File logFile = new File(folderApp, Enums.LOG_FILE_NAME_ERRORS);

            ZipFile zipFile = new ZipFile(logZipFile.getAbsolutePath());

            ArrayList<File> filesToAdd = new ArrayList<File>();
            filesToAdd.add(new File(logFile.getAbsolutePath()));

            ZipParameters parameters = new ZipParameters();
            parameters.setCompressionMethod(Zip4jConstants.COMP_DEFLATE);
            parameters.setCompressionLevel(Zip4jConstants.DEFLATE_LEVEL_NORMAL);
            parameters.setEncryptFiles(true);
            parameters.setEncryptionMethod(Zip4jConstants.ENC_METHOD_AES);
            parameters.setAesKeyStrength(Zip4jConstants.AES_STRENGTH_256);
            parameters.setPassword("baki");

            zipFile.addFiles(filesToAdd, parameters);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
        }

    }

    public static void saveFile(Context context,byte[] encodedBytes, String path) {
        try {
            File directory = new File(context.getFilesDir(), path);
            if(!directory.exists()){
                directory.mkdirs();
            }
            File file = new File(path);
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(file));
            bos.write(encodedBytes);
            bos.flush();
            bos.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static byte[] readFile(Context context,String filePath) {
        byte[] contents;
        File file = new File(context.getFilesDir(),filePath);
        int size = (int) file.length();
        contents = new byte[size];
        try {
            BufferedInputStream buf = new BufferedInputStream(
                    new FileInputStream(file));
            try {
                buf.read(contents);
                buf.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return contents;
    }

    public static File ApkYukle(Context context, InputStream inputStream){
        try{
            try {
                File folderApp = new File(Environment.getExternalStorageDirectory(), Enums.APK_FILE_PATH);
                boolean folderAppCreated = true;
                if(!folderApp.exists())
                    folderAppCreated = folderApp.mkdirs();

                if(folderAppCreated){
                    File apkFile = new File(folderApp, Enums.APK_FILE_NAME);
                    if(!apkFile.exists())
                        apkFile.createNewFile();
                    apkFile = new File(folderApp, Enums.APK_FILE_NAME);

                    try (OutputStream output = new FileOutputStream(apkFile)) {
                        byte[] buffer = new byte[4 * 1024];
                        int read;

                        while ((read = inputStream.read(buffer)) != -1) {
                            output.write(buffer, 0, read);
                        }

                        output.flush();
                    }

                    inputStream.close();

                   return apkFile;
                }
            }
            catch (Exception ex){
                inputStream.close();
                LogHelper.WriteLog_Exception(context, ex);
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
        }

        return null;
    }

    public static String CreateFolderForPdf(){
        File folderApp = new File(Environment.getExternalStorageDirectory(), Enums.PDF_FILE_PATH);
        boolean folderAppCreated = true;
        if(!folderApp.exists())
            folderAppCreated = folderApp.mkdirs();

        String path = Environment.getExternalStorageDirectory() + File.separator + Enums.PDF_FILE_PATH + File.separator + StringHelper.GenerateGuid() + ".pdf";
        if(folderAppCreated)
            return path;

        return "";
    }

}
