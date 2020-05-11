package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;
import android.os.Environment;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;

public class LogHelper {

    public static boolean WriteLog_Exception(Context context, Exception ex){

        try{
            File folderApp = new File(context.getFilesDir(), Enums.LOG_FILE_PATH);

            StackTraceElement[] stackTraceElements = ex.getStackTrace();

            String className = stackTraceElements[0].getClassName();
            String fileName = stackTraceElements[0].getFileName();
            String methodName = stackTraceElements[0].getMethodName();
            String lineNumber = String.valueOf(stackTraceElements[0].getLineNumber());
            String exceptionMessage = ex.getMessage();

            String logText = "\r\n" + Calendar.getInstance().getTime().toString() + " - EXCEPTION:";
            logText = logText + "\r\n" + "Class Name: " + className;
            logText = logText + "\r\n" + "File Name: " + fileName;
            logText = logText + "\r\n" + "Method Name: " + methodName;
            logText = logText + "\r\n" + "Line Number: " + lineNumber;
            logText = logText + "\r\n" + "Message: " + exceptionMessage;
            logText = logText + "\r\n" + "-----------------------------------------";

            boolean folderAppCreated = true;
            if(!folderApp.exists())
                folderAppCreated = folderApp.mkdirs();

            if(folderAppCreated){
                File logFile = new File(folderApp, Enums.LOG_FILE_NAME);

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
            File folderApp = new File(context.getFilesDir(), Enums.LOG_FILE_PATH);
            txt = Calendar.getInstance().getTime().toString() + " - INFO: " + txt;

            boolean folderAppCreated = true;
            if(!folderApp.exists())
                folderAppCreated = folderApp.mkdirs();

            if(folderAppCreated){
                File logFile = new File(folderApp, Enums.LOG_FILE_NAME);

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

}
