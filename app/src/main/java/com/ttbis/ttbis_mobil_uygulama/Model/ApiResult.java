package com.ttbis.ttbis_mobil_uygulama.Model;

import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;

import org.json.JSONArray;
import org.json.JSONObject;

public class ApiResult {

    public int status;
    public boolean isSuccess;
    public String errorMessage;
    public JSONObject jsonObject;
    public Enums.APP_RESULT_CODES app_result_code;

}
