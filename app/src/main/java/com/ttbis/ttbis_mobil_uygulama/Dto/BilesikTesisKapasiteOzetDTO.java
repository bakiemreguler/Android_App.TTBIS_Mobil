package com.ttbis.ttbis_mobil_uygulama.Dto;

import android.text.SpannableString;

public class BilesikTesisKapasiteOzetDTO {
    private String tesisOzellikAdi;
    private SpannableString[] belgeKapasite;
    private SpannableString[] uygulamaKapasite;

    public BilesikTesisKapasiteOzetDTO(String tesisOzellikAdi, SpannableString[] belgeKapasite, SpannableString[] uygulamaKapasite) {
        this.tesisOzellikAdi = tesisOzellikAdi;
        this.belgeKapasite = belgeKapasite;
        this.uygulamaKapasite = uygulamaKapasite;
    }

    public String getTesisOzellikAdi() {
        return tesisOzellikAdi;
    }

    public void setTesisOzellikAdi(String tesisOzellikAdi) {
        this.tesisOzellikAdi = tesisOzellikAdi;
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
