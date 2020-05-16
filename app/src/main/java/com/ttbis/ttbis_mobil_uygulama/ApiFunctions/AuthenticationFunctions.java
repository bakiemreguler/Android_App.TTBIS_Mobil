package com.ttbis.ttbis_mobil_uygulama.ApiFunctions;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisi;
import com.ttbis.ttbis_mobil_uygulama.Helper.ApiHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.JsonHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.Login_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HTTP;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.Map;

public class AuthenticationFunctions {

    /**
     * Sessionda Token ve Id Alanlarını Dolduran Metottur.
     */
    public static boolean SetSessionUserToken(Context context, JSONObject jsonObject){

        try{
            String token = jsonObject.getString("token");
            String jsonStringOfToken = JsonHelper.GetJwtContent(token, context);
            JSONObject jsonObjectToken = new JSONObject(jsonStringOfToken);

            Kullanici kullaniciBilgisi = new Kullanici();
            kullaniciBilgisi.setKullaniciId(jsonObjectToken.getInt("Id"));
            SessionUser.kullaniciBilgisi = kullaniciBilgisi;
            SessionUser.token = token.replace("\"", "");
            SessionUser.kullaniciTipi = Enums.GIRIS_TIPLERI.KONTROLOR;
            SessionUser.sektorTemsilcisiBilgisi = null;

            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public static boolean SetSessionSektorTemsilcisi(Context context, JSONObject jsonObject){

        try{
            String token = jsonObject.getString("token");
            String jsonStringOfToken = JsonHelper.GetJwtContent(token, context);
            JSONObject jsonObjectToken = new JSONObject(jsonStringOfToken);

            SektorTemsilcisi sektorTemsilcisi = new SektorTemsilcisi();
            sektorTemsilcisi.setSektorTemsilcisiId(jsonObjectToken.getInt("Id"));
            sektorTemsilcisi.setAd(jsonObjectToken.getString("Name"));
            sektorTemsilcisi.setSoyad(jsonObjectToken.getString("Surname"));
            sektorTemsilcisi.setKullaniciAdi(jsonObjectToken.getString("Username"));

            SessionUser.sektorTemsilcisiBilgisi = sektorTemsilcisi;
            SessionUser.token = token.replace("\"", "");
            SessionUser.kullaniciTipi = Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI;
            SessionUser.kullaniciBilgisi = null;

            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

}
