package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.http.HttpStatus;
import org.apache.http.NameValuePair;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.HttpMultipartMode;
import org.apache.http.entity.mime.MultipartEntity;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HTTP;
import org.json.JSONObject;

import java.io.File;
import java.util.List;

public class ApiHelper {

    //region Get & Post Obje İşlemleri

    /**
     Header, Body ve Url Bilgilerini İçeren HttpPost Objesini Alır.
     */
    public static HttpPost GetDefaultHttpPostObject(String url, Object requestBody_PostModel){

        try {
            HttpPost httpPost = new HttpPost(url);
            String jsonString = JsonHelper.GetJsonStringFromModel(requestBody_PostModel);
            httpPost.setEntity(new StringEntity(jsonString, HTTP.UTF_8));

            httpPost.setHeader("Accept", "application/json");
            httpPost.setHeader("Content-type", "application/json");
            httpPost.setHeader("Authorization", "Bearer " + SessionUser.token);

            return httpPost;
        }
        catch (Exception ex){
        }
        return null;
    }
    /**
     Header, Body Dosya ve Url Bilgilerini İçeren HttpPost Objesini Alır.
     */

    public static HttpPost GetDefaultHttpPostObjectWithFile(String url,File file){

        try {
            HttpPost httpPost = new HttpPost(url);

            FileBody fileBody  = new FileBody(file);
            MultipartEntity reqEntity = new MultipartEntity(HttpMultipartMode.BROWSER_COMPATIBLE);
            reqEntity.addPart("file",fileBody);
            httpPost.setEntity(reqEntity);

            httpPost.setHeader("Accept", "application/json");
            httpPost.setHeader("Authorization", "Bearer " + SessionUser.token);

            return httpPost;
        }
        catch (Exception ex){
        }
        return null;
    }

    /**
     Header, Body ve Url Bilgilerini İçeren HttpPost Objesini Alır.
     */
    public static HttpGet GetDefaultHttpGetObject(String url, List<NameValuePair> getParams){

        try {
            HttpGet httpGet;
            if(getParams != null && getParams.size() > 0){
                String paramsString = URLEncodedUtils.format(getParams, "UTF-8");
                httpGet = new HttpGet(url + "?" + paramsString);
            }
            else{
                httpGet = new HttpGet(url);
            }

            httpGet.setHeader("Accept", "application/json");
            httpGet.setHeader("Content-type", "application/json");
            httpGet.setHeader("Authorization", "Bearer " + SessionUser.token);

            return httpGet;
        }
        catch (Exception ex){

        }

        return null;

    }

    /**
     * Timeout Süresini Belirler.
     * @return
     */
    public static HttpParams GetTimeoutParameters(){

        try{
            HttpParams httpParameters = new BasicHttpParams();

            int timeoutConnection = 30000;
            HttpConnectionParams.setConnectionTimeout(httpParameters, timeoutConnection);

            int timeoutSocket = 34000;
            HttpConnectionParams.setSoTimeout(httpParameters, timeoutSocket);

            return httpParameters;
        }
        catch (Exception ex){

        }

        return null;

    }

    //endregion

    //region ApiResult Dönen Sonuç Metotları

    /**
     Api Sorgusu Sırasında İnternet Bağlantısı Olmadığını Dönen Metottur.
     */
    public static ApiResult GetNoInternetResult(Context context){

        ApiResult apiResult = new ApiResult();

        apiResult.errorMessage = context.getResources().getString(R.string.no_internet_connection);
        apiResult.isSuccess = false;
        apiResult.jsonObject = null;
        apiResult.status = 0;
        apiResult.app_result_code = Enums.APP_RESULT_CODES.NO_INTERNET;

        return apiResult;
    }

    /**
     Hata Oluşan Bir İsteğe Ait Sonuç Döndüren Metottur.
     */
    public static ApiResult GetErrorResult(Context context, int status){

        ApiResult apiResult = new ApiResult();

        apiResult.errorMessage = context.getResources().getString(R.string.bir_hata_olustu);
        apiResult.isSuccess = false;
        apiResult.jsonObject = null;
        apiResult.status = status;
        apiResult.app_result_code = Enums.APP_RESULT_CODES.ERROR;

        return apiResult;
    }

    /**
     Mobil Uygulamada Hata Oluşan Bir İsteğe Ait Sonuç Döndüren Metottur.
     */
    public static ApiResult GetInternalErrorResult(Context context){

        ApiResult apiResult = new ApiResult();

        apiResult.errorMessage = context.getResources().getString(R.string.bir_hata_olustu);
        apiResult.isSuccess = false;
        apiResult.jsonObject = null;
        apiResult.status = -1;
        apiResult.app_result_code = Enums.APP_RESULT_CODES.INTERNAL_ERROR;

        return apiResult;
    }

    /**
     Başarılı Bir İsteğe Ait Sonucu Döndüren Metottur.
     */
    public static ApiResult GetSuccessfulResult(Context context, int status, String jsonString){

        try{
            ApiResult apiResult = new ApiResult();

            apiResult.errorMessage = "";
            apiResult.isSuccess = true;
            apiResult.jsonObject = new JSONObject(jsonString);
            apiResult.status = status;
            apiResult.app_result_code = Enums.APP_RESULT_CODES.SUCCESSFUL;

            return apiResult;
        }
        catch (Exception ex){
            return null;
        }

    }

    /**
     Refresh Token Hata Döndürdüğü Zaman Çalışan Metottur.
     */
    public static ApiResult GetNoSessionResult(Context context){

        ApiResult apiResult = new ApiResult();

        apiResult.errorMessage = "Şifreniz Değişmiş Olabilir, Tekrar Giriş Yapınız!";
        apiResult.isSuccess = false;
        apiResult.jsonObject = null;
        apiResult.status = 0;
        apiResult.app_result_code = Enums.APP_RESULT_CODES.NO_SESSION;

        return apiResult;
    }

    //endregion

    //region Kontrol Metotları

    /**
     Http Kodunun Başarılı Olup Olmadığını Dönen Metottur.
     */
    public static boolean IsStatusCodeSuccessful(int statusCode){

        return statusCode == HttpStatus.SC_OK
                || statusCode == HttpStatus.SC_CREATED
                || statusCode == HttpStatus.SC_ACCEPTED;

    }

    //endregion

}
