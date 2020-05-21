package com.ttbis.ttbis_mobil_uygulama.Dto;

import android.os.Parcel;
import android.os.Parcelable;

import java.io.Serializable;

public class FotografDto implements Parcelable, Serializable {
    private int soruNo;
    private int soruId;
    private String fotografYolu;
    private int cevapFotografId;
    private boolean seciliMi;

    public int getSoruId() {
        return soruId;
    }

    public void setSoruId(int soruId) {
        this.soruId = soruId;
    }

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



    protected FotografDto(Parcel in) {
        soruNo = in.readInt();
        fotografYolu = in.readString();
        cevapFotografId = in.readInt();
        seciliMi = in.readByte() != 0;
    }

    public static final Creator<FotografDto> CREATOR = new Creator<FotografDto>() {
        @Override
        public FotografDto createFromParcel(Parcel in) {
            return new FotografDto(in);
        }

        @Override
        public FotografDto[] newArray(int size) {
            return new FotografDto[size];
        }
    };





    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {

        dest.writeInt(soruNo);
        dest.writeString(fotografYolu);
        dest.writeInt(cevapFotografId);
        dest.writeByte((byte) (seciliMi ? 1 : 0));
    }
}
