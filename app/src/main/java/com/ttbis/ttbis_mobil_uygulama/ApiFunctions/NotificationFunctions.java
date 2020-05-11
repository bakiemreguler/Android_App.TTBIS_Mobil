package com.ttbis.ttbis_mobil_uygulama.ApiFunctions;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dto.NotificationDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;

import org.json.JSONObject;

public class NotificationFunctions {

    public static NotificationDTO GetNotificationFromJson(Context context, JSONObject jsonObject){

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONObject jsonObjectData = jsonObject.getJSONObject("sonuc").getJSONObject("data");

                NotificationDTO notificationDTO = new NotificationDTO();

                notificationDTO.baslik = jsonObjectData.getString("baslik");
                notificationDTO.evrakId = jsonObjectData.getInt("varakaId");
                notificationDTO.icerik = jsonObjectData.getString("icerik");
                notificationDTO.notificationId = jsonObjectData.getInt("notificationId");
                notificationDTO.notificationTipi = jsonObjectData.getString("notificationTipi");
                notificationDTO.notificationTipId = jsonObjectData.getInt("notificationTipiId");
                notificationDTO.userId = jsonObjectData.getInt("userId");

                return notificationDTO;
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
