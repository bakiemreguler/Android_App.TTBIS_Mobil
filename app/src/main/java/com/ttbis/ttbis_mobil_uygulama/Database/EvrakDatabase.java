package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;
import android.os.Build;
import android.util.Base64;

import androidx.annotation.RequiresApi;

import com.ttbis.ttbis_mobil_uygulama.Dao.EvrakDao;
import com.ttbis.ttbis_mobil_uygulama.Dto.EvrakDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Evrak;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EvrakDatabase {

    Context context;
    DatabaseContext dbContext;
    EvrakDao evrakDao;

    public EvrakDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseContext.getInstance(context);
        evrakDao = dbContext.evrakDao();
    }

    public boolean EvrakEkle(List<Evrak> evrakListesi){

        try{
            evrakListesi = DosyalariSistemeYukle(evrakListesi);
            if(evrakListesi != null){
                for(Evrak evrak : evrakListesi){
                    Evrak evrakBilgisi = evrakDao.GetEvrakByEvrakId(evrak.getEvrakId());
                    if(evrakBilgisi == null)
                        evrakDao.InsertEvrak(evrak);
                }

                return true;
            }
            return false;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<EvrakDTO> SelectEvrakListesiByTesisId(int tesisId){

        try{
            List<EvrakDTO> evrakListesi = evrakDao.GetEvrakListesiByTesisId(tesisId);
            return evrakListesi;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public boolean TumEvraklariTemizle(){

        try{
            evrakDao.DeleteAllEvrak();
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<Evrak> DosyalariSistemeYukle(List<Evrak> evrakListesi){

        List<Evrak> evrakListesiYeni = new ArrayList<>();
        try{
            for (int i=0; i<evrakListesi.size(); i++){
                Evrak evrak = evrakListesi.get(i);
                String icerikBase64 = evrak.getDosyaYolu();
                String path = FileHelper.Base64EvrakYukle(context, icerikBase64);
                if(StringHelper.IsStringValid(path)){
                    evrak.setDosyaYolu(path);
                    evrak.setBoyut(Base64.decode(icerikBase64, Base64.DEFAULT).length);
                }

                evrakListesiYeni.add(evrak);
            }

            return evrakListesiYeni;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }


    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    public List<EvrakDTO> GetIndirilebilirEvraklarDto(List<Evrak> evrakListesi){
        List<EvrakDTO> evrakListesiYeni = new ArrayList<>();
        KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(context);
        TesisDatabase tesisDatabase = new TesisDatabase(context);
        try{
            for (int i=0; i<evrakListesi.size(); i++){

                Evrak evrak = evrakListesi.get(i);
                EvrakDTO evrakDTO = new EvrakDTO();

                List<EvrakDTO> mevcutEvraklar = SelectEvrakListesiByTesisId(evrak.getTesisId());
                List<Integer> mevcutEvrakIds = mevcutEvraklar.stream().map(EvrakDTO::getEvrakId).collect(Collectors.toList());

                evrakDTO.TesisAdi = tesisDatabase.GetTesisBilgisi(evrak.getTesisId()).getTesisAdi();
                evrakDTO.Boyut = 0;
                evrakDTO.DosyaYolu = "";
                evrakDTO.EvrakId = evrak.getEvrakId();
                evrakDTO.EvrakTipi = kodAlanlariDatabase.GetKodAlanlariById(evrak.getEvrakTipiId()).getKodAlanlariAd();
                evrakDTO.Sayi = evrak.getEvrakSayi();
                evrakDTO.Tarih = evrak.getEvrakTarihi();

                if(!mevcutEvrakIds.contains(evrakDTO.EvrakId)){
                    evrakListesiYeni.add(evrakDTO);
                }

            }

            return evrakListesiYeni;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

}
