package com.ttbis.ttbis_mobil_uygulama.Dto;

public class SoruOzetDTO {
    private String kategori;



    private String soruAdi;
    private int soruNo;
    private int tebligNo;
    private int puan;

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public int getSoruNo() {
        return soruNo;
    }

    public void setSoruNo(int soruNo) {
        this.soruNo = soruNo;
    }

    public int getTebligNo() {
        return tebligNo;
    }

    public void setTebligNo(int tebligNo) {
        this.tebligNo = tebligNo;
    }

    public int getPuan() {
        return puan;
    }

    public void setPuan(int puan) {
        this.puan = puan;
    }
    public String getSoruAdi() {
        return soruAdi;
    }

    public void setSoruAdi(String soruAdi) {
        this.soruAdi = soruAdi;
    }
}
