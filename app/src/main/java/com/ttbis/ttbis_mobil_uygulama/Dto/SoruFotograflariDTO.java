package com.ttbis.ttbis_mobil_uygulama.Dto;

import java.util.ArrayList;

public class SoruFotograflariDTO {
    private String soruNo;
    private ArrayList<String> fotograflar;

    public SoruFotograflariDTO(String soruNo, ArrayList<String> fotograflar) {
        this.soruNo = soruNo;
        this.fotograflar = fotograflar;
    }

    public String getSoruNo() {
        return soruNo;
    }

    public void setSoruNo(String soruNo) {
        this.soruNo = soruNo;
    }

    public ArrayList<String> getFotograflar() {
        return fotograflar;
    }

    public void setFotograflar(ArrayList<String> fotograflar) {
        this.fotograflar = fotograflar;
    }
}
