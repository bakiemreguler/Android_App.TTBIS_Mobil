package com.ttbis.ttbis_mobil_uygulama.Dto;

import android.text.SpannableString;

public class BilesikTesisKapasiteOzetDTO {

    private String baslik;
    private SpannableString[] belgeKapasite;
    private SpannableString[] uygulamaKapasite;

    public BilesikTesisKapasiteOzetDTO(String baslik, SpannableString[] belgeKapasite, SpannableString[] uygulamaKapasite) {
        this.baslik = baslik;
        this.belgeKapasite = belgeKapasite;
        this.uygulamaKapasite = uygulamaKapasite;
    }

    public String getBaslik() {
        return baslik;
    }

    public void setBaslik(String baslik) {
        this.baslik = baslik;
    }


    public SpannableString[] getBelgeKapasite() {
        return belgeKapasite;
    }

    public void setBelgeKapasite(SpannableString[] belgeKapasite) {
        this.belgeKapasite = belgeKapasite;
    }

    public SpannableString[] getUygulamaKapasite() {
        return uygulamaKapasite;
    }

    public void setUygulamaKapasite(SpannableString[] uygulamaKapasite) {
        this.uygulamaKapasite = uygulamaKapasite;
    }
}
