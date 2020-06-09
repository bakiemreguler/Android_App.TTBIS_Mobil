package com.ttbis.ttbis_mobil_uygulama.ApiFunctions;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dto.NotificationDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class NotificationFunctions {

    public static List<NotificationDTO> GetNotificationFromJson(Context context, JSONObject jsonObject){

        try{
            List<NotificationDTO> notificationDTOS = new ArrayList<>();
            if(jsonObject.getBoolean("isSuccess")){
                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for(int i=0; i<jsonArrayData.length(); i++){
                    NotificationDTO notificationDTO = new NotificationDTO();

                    JSONObject jsonObjectNotification = jsonArrayData.getJSONObject(i);

                    notificationDTO.baslik = jsonObjectNotification.getString("baslik");
                    notificationDTO.evrakId = 0;
                    if(!jsonObjectNotification.isNull("varakaId"))
                        notificationDTO.evrakId = jsonObjectNotification.getInt("varakaId");

                    notificationDTO.icerik = jsonObjectNotification.getString("icerik");
                    notificationDTO.notificationId = jsonObjectNotification.getInt("notificationId");
                    notificationDTO.notificationTipi = jsonObjectNotification.getString("notificationTipi");
                    notificationDTO.notificationTipId = jsonObjectNotification.getInt("notificationTipiId");
                    notificationDTO.userId = jsonObjectNotification.getInt("userId");
                    notificationDTO.createdDate = jsonObjectNotification.getString("createdDate");

                    notificationDTOS.add(notificationDTO);
                }

                return notificationDTOS;
            }
            else{
                return null;
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

}
