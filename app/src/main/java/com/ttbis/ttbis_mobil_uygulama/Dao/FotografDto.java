package com.ttbis.ttbis_mobil_uygulama.Dao;

public class FotografDto {
    private int soruNo;
    private String fotografYolu;
    private int cevapFotografId;
    private boolean seciliMi;




    public int getCevapFotografId() {
        return cevapFotografId;
    }

    public void setCevapFotografId(int cevapFotografId) {
        this.cevapFotografId = cevapFotografId;
    }

    public FotografDto(int soruNo, String fotografYolu, int cevapFotografId, boolean seciliMi) {
        this.soruNo = soruNo;
        this.fotografYolu = fotografYolu;
        this.cevapFotografId = cevapFotografId;
        this.seciliMi = seciliMi;
    }

    public int getSoruNo() {
        return soruNo;
    }

    public void setSoruNo(int soruNo) {
        this.soruNo = soruNo;
    }

    public String getFotografYolu() {
        return fotografYolu;
    }

    public void setFotografYolu(String fotografYolu) {
        this.fotografYolu = fotografYolu;
    }

    public boolean isSeciliMi() {
        return seciliMi;
    }

    public void setSeciliMi(boolean seciliMi) {
        this.seciliMi = seciliMi;
    }
}
