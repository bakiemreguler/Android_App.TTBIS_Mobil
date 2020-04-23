package com.ttbis.ttbis_mobil_uygulama.Dto;

import java.util.List;

public class SoruFotograflariDTO {
    private int soruNo;
    private List<String> fotograflar;

    public SoruFotograflariDTO(int soruNo, List<String> fotograflar) {
        this.soruNo = soruNo;
        this.fotograflar = fotograflar;
    }

    public int getSoruNo() {
        return soruNo;
    }

    public void setSoruNo(int soruNo) {
        this.soruNo = soruNo;
    }

    public List<String> getFotograflar() {
        return fotograflar;
    }

    public void setFotograflar(List<String> fotograflar) {
        this.fotograflar = fotograflar;
    }



}
