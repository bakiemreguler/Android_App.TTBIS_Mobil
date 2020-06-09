package com.ttbis.ttbis_mobil_uygulama.Dto;

public class NotDTO {

    private int soruNo;
    private String aciklama;
    private String tebligNo;
    private int tesisOzellikId;


    private int soruTipId;



    public int getTesisOzellikId() {
        return tesisOzellikId;
    }

    public void setTesisOzellikId(int tesisOzellikId) {
        this.tesisOzellikId = tesisOzellikId;
    }

    public NotDTO(int soruNo, String aciklama, String tebligNo) {
        this.soruNo = soruNo;
        this.aciklama = aciklama;
        this.tebligNo = tebligNo;
    }

    public int getSoruNo() {
        return soruNo;
    }

    public void setSoruNo(int soruNo) {
        this.soruNo = soruNo;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public String getTebligNo() {
        return tebligNo;
    }

    public void setTebligNo(String tebligNo) {
        this.tebligNo = tebligNo;
    }

    public int getSoruTipId() {
        return soruTipId;
    }

    public void setSoruTipId(int soruTipId) {
        this.soruTipId = soruTipId;
    }

}
