package com.ttbis.ttbis_mobil_uygulama.Helper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class Enums {

    public static int JOB_ID_Notification_Service = 501;

    //region Api Sabitleri

    //private static String API_ROOT_URL = "http://ttbistest.turizm.gov.tr:82/api/";
    private static String API_ROOT_URL = "https://ttbis.kultur.gov.tr:82/api/";
    public static  String AUTHENTICATION_LOGIN_URL = API_ROOT_URL + "Authentication/authentication/login";
    public static  String AUTHENTICATION_LOGIN_SEKTOR_TEMSILCISI_URL = API_ROOT_URL + "Authentication/authentication/loginST";

    public static String USER_GET_KULLANICI_BILGILERI_URL = API_ROOT_URL + "User/getKullaniciBilgileri";
    public static String KODYONETIM_GET_KOD_KATEGORI_URL = API_ROOT_URL + "KodYonetim/getKategori";
    public static String KODYONETIM_GET_KOD_ALANLARI_URL = API_ROOT_URL + "KodYonetim/getKodluDeger";
    public static String KODYONETIM_GET_KOD_ALANLARI_KAPASITE_URL = API_ROOT_URL + "KodYonetim/getKapasite";
    public static String OTEL_GET_TESIS_BILGILERI_URL = API_ROOT_URL + "Otel/getOtelBilgileriGenel";
    public static String VARAKA_GET_TESIS_DOSYALARI_URL = API_ROOT_URL + "Varaka/getOteleAitVarakaBilgileri";
    public static String VARAKA_GET_EVRAK_LISTESI_ICERIKSIZ_URL = API_ROOT_URL + "Varaka/getOteleAitVarakaListesiIcereksiz";
    public static String VARAKA_POST_EVRAK_LISTESI_URL = API_ROOT_URL + "Varaka/postOteleAitVarakaListesi";
    public static String FORM_GET_VERSIYON_NUMARALARI = API_ROOT_URL + "Form/getFormVersiyonSelect";
    public static String FORM_POST_FORM_BILGILERI = API_ROOT_URL + "Form/postFormSelect";
    public static String FORM_POST_KATEGORI_SELECT = API_ROOT_URL + "Form/postFormKategoriSelect";
    public static String FORM_POST_SINIF_SELECT = API_ROOT_URL + "Form/postKategoriSinifSelect";
    public static String FORM_POST_SORU_SELECT = API_ROOT_URL + "Form/postSoruSelect";
    public static String FORM_POST_SORU_KAPASITE_SELECT = API_ROOT_URL + "Form/postSoruKapasiteSelect";
    public static String FORM_POST_VIEW_SORU_SELECT = API_ROOT_URL + "Form/postViewSoruSelect";
    public static String VARAKA_POST_GOREV_BILGILERI = API_ROOT_URL + "Varaka/getGorevliOlduguOtelBilgileri";
    public static String FORM_POST_CEVAP = API_ROOT_URL + "Form/postCevapTaslakJSONDataInsert";
    public static String GET_NOTIFICATION_URL = API_ROOT_URL + "Notification/getNotification";
    public static String GET_NOTIFICATION_MOBILE_ALINDI = API_ROOT_URL + "Notification/getNotificationMobileAlindi";
    public static String KODYONETIM_GET_MOBIL_GUNCEL_VERSIYON_URL = API_ROOT_URL + "KodYonetim/getMobilGuncelVersiyon";
    public static String FORM_POST_GET_CEVAP_TASLAK_FROM_API_URL = API_ROOT_URL + "Form/selectCevapTaslakByTesisKoduIdVeTesisOzellikIdVeKullaniciId";
    public static String FORM_GET_DOWNLOAD_APK_URL = API_ROOT_URL + "Form/downloadAPKFile";
    public static String FORM_POST_SINIF_PUAN_SELECT_URL = API_ROOT_URL + "Form/postSinifPuanSelect";
    public static String VARAKA_POST_SEKTOR_TESIS_KODU_URL = API_ROOT_URL + "Varaka/postOtelKoduSektorInsert";
    public static String OTEL_GET_TESIS_KODU_URL = API_ROOT_URL + "Otel/getSelectOtelKodu";

    //endregion

    //region Result Enums

    public enum APP_RESULT_CODES{
        SUCCESSFUL,
        ERROR,
        INTERNAL_ERROR,
        NO_INTERNET
    };

    //endregion

    //region Uyarı Mesajları Tipleri

    public enum DIALOG_MESSAGE_TYPES{
        SUCCESS,
        WARNING,
        ERROR,
        INFO
    };

    //endregion

    //region Giriş Tipleri

    public enum GIRIS_TIPLERI{
        KONTROLOR,
        SEKTOR_TEMSILCISI
    };

    //endregion

    //region Kod Alanları Sabitleri

    public static int KOD_KATEGORI_IL = 11;
    public static int KOD_KATEGORI_ILCE = 34;
    public static int KOD_KATEGORI_DOSYA_TURLERI = 14;
    public static int KOD_KATEGORI_OZELLIK_TURLERI = 15;
    public static int KOD_KATEGORI_OZELLIK_ALT_TURLERI = 16;
    public static int KOD_KATEGORI_OZELLIK_SINIFLARI = 17;
    public static int KOD_KATEGORI_EK_OZELLIK = 51;
    public static int KOD_KATEGORI_KAPASITE_TURLERI = 58;
    public static int KOD_KATEGORI_KAPASITE_ALT_TURLERI = 57;
    public static int KOD_KATEGORI_SORU_KATEGORILERI = 91;
    public static int KOD_KATEGORI_KISMI_DURUMLARI = 87;
    public static int KOD_ALANLARI_DOSYA_TURU_TIB = 7144;
    public static int KOD_ALANLARI_DOSYA_TURU_KTIB = 7145;
    public static int KOD_ALANLARI_DOSYA_TURU_TYB = 7146;
    public static int KOD_ALANLARI_KISMI_DURUM_ISLETMEDE = 11004;
    public static int KOD_ALANLARI_KISMI_DURUM_YATIRIMDA = 11005;
    public static int KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE = 7460;
    public static int KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA = 7457;
    public static int KOD_ALANLARI_SORU_TIPI_COKTAN_SECMELI = 14227;
    public static int KOD_ALANLARI_SORU_TIPI_KAPASITE = 14226;
    public static int KOD_ALANLARI_SORU_TIPI_DIGER = 14228;
    public static int KOD_ALANLARI_SINIF_1_YILDIZLI = 7160;
    public static int KOD_ALANLARI_SINIF_2_YILDIZLI = 7161;
    public static int KOD_ALANLARI_SINIF_3_YILDIZLI = 7162;
    public static int KOD_ALANLARI_SINIF_4_YILDIZLI = 7163;
    public static int KOD_ALANLARI_SINIF_5_YILDIZLI = 7164;

    //endregion

    //region Dosya Yolu Sabitleri

    public static String EVRAK_FILE_PATH = "Dosyalar" + File.separator + "Evraklar";
    public static String FOTOGRAF_FILE_PATH = "Dosyalar" + File.separator + "SiniflandirmaFotograflar";
    public static String LOG_FILE_PATH = "Dosyalar" + File.separator + "Logs";
    public static String APK_FILE_PATH = "Dosyalar" + File.separator + "Apps";
    public static String LOG_FILE_NAME_ERRORS = "logs_error.txt";
    public static String LOG_FILE_NAME_INFO = "logs_info.txt";
    public static String CRASH_FILE_NAME = "crashs.txt";
    public static String LOG_ZIP_NAME = "logZipped.zip";
    public static String LOG_FILE_NAME_NOTIFICATION = "logs_notification_service.txt";
    public static String APK_FILE_NAME = "ttbis.apk";

    //endregion

    //region Mail Sabitleri

    public static String MAIL_USERNAME = "bakiemreguler@hotmail.com";
    public static String MAIL_PASSWORD = "Bkmrglr.94";

    //endregion

    public static int INTENT_REQUEST_CAMERA = 201;
    public static int INTENT_REQUEST_GALLERY = 202;
    public static int REQUEST_LOCATION = 203;

    //region İzin Sabitleri

    public static String[] PERMISSIONS = {
            android.Manifest.permission.READ_EXTERNAL_STORAGE,
            android.Manifest.permission.WRITE_EXTERNAL_STORAGE
    };

    //endregion

    public static String SharedTagKullaniciId = "SharedTagKullaniciId";

    public enum  RecyclerViewType {
        GRID;
    }

    public enum SORU_GORUNUMLERI{
        CEVAPLANMIS,
        CEVAPLANMAMIS,
        PASIF
    };

    public enum YAZI_BOYUTLARI {
        KUCUK(0),
        ORTA(1),
        BUYUK(2);

        private int value;
        private static Map map = new HashMap<>();

        private YAZI_BOYUTLARI(int value) {
            this.value = value;
        }

        static {
            for (YAZI_BOYUTLARI deger : YAZI_BOYUTLARI.values()) {
                map.put(deger.value, deger);
            }
        }

        public static YAZI_BOYUTLARI valueOf(int deger) {
            return (YAZI_BOYUTLARI) map.get(deger);
        }

        public int getValue() {
            return value;
        }
        public float getFontSize(){
            switch (this){
                case KUCUK:
                    return 0.8f;
                case ORTA:
                    return 1;
                case BUYUK:
                    return 1.2f;
            }
            return 1;
        }
    }

    public enum LOG_TYPES{
        ERROR,
        INFORMATION,
        CRASH
    }

    public static String KEY_STORE_ALIAS_PASSWORD = "aliasPass";

    //region Görev Durumlari

    public static int durum_siniflandirma_baslamadi = 1;
    public static int durum_siniflandirma_asamasinda = 2;
    public static int durum_veriler_gonderildi = 3;
    public static int durum_gecmis_gorev = 4;

    //endregion

    //region Duyuru Sabitleri

    public static int DuyuruTipi_GorevOnayi = 14343;
    public static int DuyuruTipi_Duyuru = 14344;
    public static int DuyuruTipi_MobilUygulamaVersiyonGuncellemesi = 14346;
    public static int DuyuruTipi_FormVersiyonGuncellemesi = 14347;
    public static int DuyuruTipi_SistemVerileriGuncellemesi = 14348;

    //endregion

}
