package com.ttbis.ttbis_mobil_uygulama.Model.PostModel;

public class LoginSektorTemsilcisi_PostModel {
    private String username;
    private String otelKodu;

    public LoginSektorTemsilcisi_PostModel(String username, String otelKodu) {
        this.username = username;
        this.otelKodu = otelKodu;
    }
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getOtelKodu() {
        return otelKodu;
    }

    public void setOtelKodu(String otelKodu) {
        this.otelKodu = otelKodu;
    }



}
