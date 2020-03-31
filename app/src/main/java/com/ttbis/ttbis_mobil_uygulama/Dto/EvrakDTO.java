package com.ttbis.ttbis_mobil_uygulama.Dto;

public class EvrakDTO {

    public int EvrakId;
    public String EvrakTipi;
    public String TesisAdi;
    public String Sayi;
    public String Tarih;
    public String DosyaYolu;
    public int Boyut;
    private boolean checked = false;

    public boolean isChecked() {
        return checked;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }

    public void toggleChecked() {
        checked = !checked;
    }

    public int getEvrakId(){
        return EvrakId;
    }

}
