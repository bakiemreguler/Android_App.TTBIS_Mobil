package com.ttbis.ttbis_mobil_uygulama.Dto;

public class KunyeFarkDTO {
    private String kunyeAdi;
    private String belgede;
    private String uygulamada;

    public KunyeFarkDTO(String kunyeAdi, String belgede, String uygulamada) {
        this.kunyeAdi = kunyeAdi;
        this.belgede = belgede;
        this.uygulamada = uygulamada;
    }

    public String getKunyeAdi() {
        return kunyeAdi;
    }

    public void setKunyeAdi(String kunyeAdi) {
        this.kunyeAdi = kunyeAdi;
    }

    public String getBelgede() {
        return belgede;
    }

    public void setBelgede(String belgede) {
        this.belgede = belgede;
    }

    public String getUygulamada() {
        return uygulamada;
    }

    public void setUygulamada(String uygulamada) {
        this.uygulamada = uygulamada;
    }
}
