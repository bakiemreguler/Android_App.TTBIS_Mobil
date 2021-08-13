package com.ttbis.ttbis_mobil_uygulama.ApiFunctions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;

import com.ttbis.ttbis_mobil_uygulama.ActivityLogin;
import com.ttbis.ttbis_mobil_uygulama.ActivityMainNavigator;
import com.ttbis.ttbis_mobil_uygulama.Database.KullaniciDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Helper.ApiHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.Decryptor;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.LoginSektorTemsilcisi_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.Login_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpParams;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

public class ApiFunctions {

    /**
     * Http Post İşlemini Yapan Metottur.
     * @param context ApplicationContext
     * @param url Url
     * @param requestBody_PostModel Json Body İçerisindeki Model
     * @return ApiResult Sınıfı
     */
    public static ApiResult DoHttpPost(Context context, String url, Object requestBody_PostModel){

        if(!ValidationHelper.IsInternetConnectionExist(context)){
            return ApiHelper.GetNoInternetResult(context);
        }

        try{
            HttpPost httpPost = ApiHelper.GetDefaultHttpPostObject(url, requestBody_PostModel);
            HttpParams httpParams = ApiHelper.GetTimeoutParameters();
            HttpClient httpclient = new DefaultHttpClient(httpParams);
            HttpResponse httpResponse = httpclient.execute(httpPost);
            int statusCode = httpResponse.getStatusLine().getStatusCode();

            if(statusCode == HttpStatus.SC_UNAUTHORIZED){
                boolean refreshTokenIsSuccess = false;

                if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                    refreshTokenIsSuccess = RefreshToken(context);
                else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                    refreshTokenIsSuccess = RefreshToken_SektorTemsilcisi(context);

                if(refreshTokenIsSuccess){
                    httpPost = ApiHelper.GetDefaultHttpPostObject(url, requestBody_PostModel);
                    httpParams = ApiHelper.GetTimeoutParameters();
                    httpclient = new DefaultHttpClient(httpParams);
                    httpResponse = httpclient.execute(httpPost);
                    statusCode = httpResponse.getStatusLine().getStatusCode();
                }
                else{
                    KullaniciSifreSifirlaVeLogoutYap(context);
                    return ApiHelper.GetNoSessionResult(context);
                }
            }

            if(ApiHelper.IsStatusCodeSuccessful(statusCode)){
                return ApiHelper.GetSuccessfulResult(context, statusCode, StringHelper.ConvertInputStreamToString(httpResponse.getEntity().getContent()));
            }
            else{
                return ApiHelper.GetErrorResult(context, statusCode);
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return ApiHelper.GetInternalErrorResult(context);
        }

    }

    /**
     * Http Get İşlemini Yapan Metottur.
     * @param context ApplicationContext
     * @param url Url
     * @param getParams Get Metoduna Ait Parametreler
     * @return ApiResult Sınıfı
     */
    public static ApiResult DoHttpGet(Context context, String url, List<NameValuePair> getParams){

        if(!ValidationHelper.IsInternetConnectionExist(context)){
            return ApiHelper.GetNoInternetResult(context);
        }

        try{
            HttpGet httpGet = ApiHelper.GetDefaultHttpGetObject(url, getParams);
            HttpParams httpParams = ApiHelper.GetTimeoutParameters();
            HttpClient httpclient = new DefaultHttpClient(httpParams);
            HttpResponse httpResponse = httpclient.execute(httpGet);
            int statusCode = httpResponse.getStatusLine().getStatusCode();

            if(statusCode == HttpStatus.SC_UNAUTHORIZED){
                boolean refreshTokenIsSuccess = false;

                if(SessionUser.kullaniciTipi == null || SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                    refreshTokenIsSuccess = RefreshToken(context);
                else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                    refreshTokenIsSuccess = RefreshToken_SektorTemsilcisi(context);

                if(refreshTokenIsSuccess){
                    httpGet = ApiHelper.GetDefaultHttpGetObject(url, getParams);
                    httpParams = ApiHelper.GetTimeoutParameters();
                    httpclient = new DefaultHttpClient(httpParams);
                    httpResponse = httpclient.execute(httpGet);
                    statusCode = httpResponse.getStatusLine().getStatusCode();
                }
                else{
                    KullaniciSifreSifirlaVeLogoutYap(context);
                    return ApiHelper.GetNoSessionResult(context);
                }
            }

            if(ApiHelper.IsStatusCodeSuccessful(statusCode)){
                return ApiHelper.GetSuccessfulResult(context, statusCode, StringHelper.ConvertInputStreamToString(httpResponse.getEntity().getContent()));
            }
            else{
                return ApiHelper.GetErrorResult(context, statusCode);
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return ApiHelper.GetInternalErrorResult(context);
        }

    }

    public static ApiResult DoHttpPostWithFile(Context context, String url, File file){

        if(!ValidationHelper.IsInternetConnectionExist(context)){
            return ApiHelper.GetNoInternetResult(context);
        }

        try{
            HttpPost httpPost = ApiHelper.GetDefaultHttpPostObjectWithFile(url, file);
            HttpParams httpParams = ApiHelper.GetTimeoutParameters();
            HttpClient httpclient = new DefaultHttpClient(httpParams);
            HttpResponse httpResponse = httpclient.execute(httpPost);
            int statusCode = httpResponse.getStatusLine().getStatusCode();

            if(statusCode == HttpStatus.SC_UNAUTHORIZED){
                if(RefreshToken(context)){
                    httpPost = ApiHelper.GetDefaultHttpPostObjectWithFile(url, file);
                    httpParams = ApiHelper.GetTimeoutParameters();
                    httpclient = new DefaultHttpClient(httpParams);
                    httpResponse = httpclient.execute(httpPost);
                    statusCode = httpResponse.getStatusLine().getStatusCode();
                }
                else{
                    KullaniciSifreSifirlaVeLogoutYap(context);
                    return ApiHelper.GetNoSessionResult(context);
                }
            }

            if(ApiHelper.IsStatusCodeSuccessful(statusCode)){
                return ApiHelper.GetSuccessfulResult(context, statusCode, StringHelper.ConvertInputStreamToString(httpResponse.getEntity().getContent()));
            }
            else{
                return ApiHelper.GetErrorResult(context, statusCode);
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return ApiHelper.GetInternalErrorResult(context);
        }

    }

    public static boolean RefreshToken(Context context){
        try{
            Login_PostModel login_postModel = new Login_PostModel();

            Kullanici kullaniciBilgisi = SessionUser.kullaniciBilgisi;

            if(kullaniciBilgisi == null){
                int varsayilanKullaniciId = SharedPreferencesHelper.GetIntegerSharedPreferences(context, Enums.SharedTagKullaniciId);
                KullaniciDatabase kullaniciDatabase = new KullaniciDatabase(context);
                if(varsayilanKullaniciId > 0)
                    kullaniciBilgisi = kullaniciDatabase.KullaniciBilgisiAl(varsayilanKullaniciId);

                if(kullaniciBilgisi == null)
                    return false;
            }

            login_postModel.userName = kullaniciBilgisi.getKullaniciAd();

            Decryptor decryptor = new Decryptor();
            String decryptedPassword = decryptor.decryptData(Enums.KEY_STORE_ALIAS_PASSWORD, Base64.decode(kullaniciBilgisi.getSifre(), 0), Base64.decode(kullaniciBilgisi.getSifreIv(), 0));
            login_postModel.password = decryptedPassword;

            HttpPost httpPost = ApiHelper.GetDefaultHttpPostObject(Enums.AUTHENTICATION_LOGIN_URL, login_postModel);
            HttpParams httpParams = ApiHelper.GetTimeoutParameters();
            HttpClient httpclient = new DefaultHttpClient(httpParams);
            HttpResponse httpResponse = httpclient.execute(httpPost);
            int statusCode = httpResponse.getStatusLine().getStatusCode();

            if(ApiHelper.IsStatusCodeSuccessful(statusCode)){
                ApiResult resultToken = ApiHelper.GetSuccessfulResult(context, statusCode, StringHelper.ConvertInputStreamToString(httpResponse.getEntity().getContent()));
                String token = resultToken.jsonObject.getString("token");
                SessionUser.token = token.replace("\"", "");
                return true;
            }
            else{
                return false;
            }
        }
        catch (Exception ex){
            return false;
        }
    }

    public static boolean RefreshToken_SektorTemsilcisi(Context context){
        try{
            LoginSektorTemsilcisi_PostModel loginSektorTemsilcisi_postModel = new LoginSektorTemsilcisi_PostModel(SessionUser.sektorTemsilcisiBilgisi.getKullaniciAdi(), SessionUser.sektorTemsilcisiTesisKodu);

            HttpPost httpPost = ApiHelper.GetDefaultHttpPostObject(Enums.AUTHENTICATION_LOGIN_SEKTOR_TEMSILCISI_URL, loginSektorTemsilcisi_postModel);
            HttpParams httpParams = ApiHelper.GetTimeoutParameters();
            HttpClient httpclient = new DefaultHttpClient(httpParams);
            HttpResponse httpResponse = httpclient.execute(httpPost);
            int statusCode = httpResponse.getStatusLine().getStatusCode();

            if(ApiHelper.IsStatusCodeSuccessful(statusCode)){
                ApiResult resultToken = ApiHelper.GetSuccessfulResult(context, statusCode, StringHelper.ConvertInputStreamToString(httpResponse.getEntity().getContent()));
                String token = resultToken.jsonObject.getString("token");
                SessionUser.token = token.replace("\"", "");
                return true;
            }
            else{
                return false;
            }
        }
        catch (Exception ex){
            return false;
        }
    }

    public static InputStream DoHttpGetAndDownloadFile(Context context, String url, List<NameValuePair> getParams){

        if(!ValidationHelper.IsInternetConnectionExist(context)){
            return null;
        }

        try{
            HttpGet httpGet = ApiHelper.GetDefaultHttpGetObject(url, getParams);
            HttpParams httpParams = ApiHelper.GetTimeoutParameters();
            HttpClient httpclient = new DefaultHttpClient(httpParams);
            HttpResponse httpResponse = httpclient.execute(httpGet);
            int statusCode = httpResponse.getStatusLine().getStatusCode();

            if(statusCode == HttpStatus.SC_UNAUTHORIZED){
                if(RefreshToken(context)){
                    httpGet = ApiHelper.GetDefaultHttpGetObject(url, getParams);
                    httpParams = ApiHelper.GetTimeoutParameters();
                    httpclient = new DefaultHttpClient(httpParams);
                    httpResponse = httpclient.execute(httpGet);
                    statusCode = httpResponse.getStatusLine().getStatusCode();
                }
            }

            if(ApiHelper.IsStatusCodeSuccessful(statusCode)){
                InputStream entity = httpResponse.getEntity().getContent();
                if (entity != null) {
                    return entity;
                }
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
        }

        return null;

    }

    public static void KullaniciSifreSifirlaVeLogoutYap(Context context){
        try{

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
                KullaniciDatabase kullaniciDatabase = new KullaniciDatabase(context);
                kullaniciDatabase.KullaniciSifreGuncelle(SessionUser.kullaniciBilgisi.getKullaniciId(), "", "");

                SharedPreferencesHelper.PutIntegerSharedPreferences(context, Enums.SharedTagKullaniciId, 0);
                SessionUser.kullaniciTipi = null;
                SessionUser.sektorTemsilcisiBilgisi = null;
                SessionUser.sektorTemsilcisiTesisKodu = "";
                SessionUser.kullaniciBilgisi = null;
                SessionUser.iv = "";
                SessionUser.token = "";

                Intent intent = new Intent(context, ActivityLogin.class);
                context.startActivity(intent);
            }

        }
        catch (Exception ex){

        }
    }

}
