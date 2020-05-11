package com.ttbis.ttbis_mobil_uygulama.Model;

import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;

/**
 * Login İşlemi Başarılı Olduğunda Kullanıcı Id ve Token Doldurulur.
 * Daha Sonra Kullanıcı Id ve Token İle Kullanıcı Bilgilerini Aldığımız (Ad Soyad, Unvan, Kıdem vs) Metoda Gönderilir.
 * Bu Metot Sonrası Dönen Kullanıcı Veritabanına Yazılır ve Bu Sınıf Temizlenir.
 * Yani Bu Sınıf 2 Metot Arası Token ve Id Değerlerini Geçici Olarak Tutar, Sonrasında Siler.
 */
public class SessionUser {

    public static Kullanici kullaniciBilgisi;
    public static Enum kullaniciTipi;
    public static String token;
    public static String iv;

}
