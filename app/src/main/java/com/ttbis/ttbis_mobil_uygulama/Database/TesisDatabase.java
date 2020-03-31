package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dao.TesisDao;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.TesisDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisAltIsletici;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.DatabaseHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import java.util.List;

public class TesisDatabase {

    Context context;
    DatabaseContext dbContext;
    TesisDao tesisDao;

    public TesisDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseHelper.GetDbContext(context);
        tesisDao = dbContext.tesisDao();
    }

    public boolean TesisEkle(Tesis tesis){

        try{
            tesisDao.InsertTesis(tesis);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisOzellikEkle(List<TesisOzellik> tesisOzellikList){

        try{
            tesisDao.InsertTesisOzellik(tesisOzellikList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisOzellikEkle(TesisOzellik tesisOzellik){

        try{
            tesisDao.InsertTesisOzellik(tesisOzellik);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisKapasiteEkle(List<TesisKapasite> tesisKapasiteList){

        try{
            tesisDao.InsertTesisKapasite(tesisKapasiteList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisBelgeSahibiEkle(List<TesisBelgeSahibi> tesisBelgeSahibiList){

        try{
            tesisDao.InsertTesisBelgeSahibi(tesisBelgeSahibiList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisBelgeSahibiEkle(TesisBelgeSahibi tesisBelgeSahibi){

        try{
            tesisDao.InsertTesisBelgeSahibi(tesisBelgeSahibi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisMalSahibiEkle(List<TesisMalSahibi> tesisMalSahibiList){

        try{
            tesisDao.InsertTesisMalSahibi(tesisMalSahibiList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisMalSahibiEkle(TesisMalSahibi tesisMalSahibi){

        try{
            tesisDao.InsertTesisMalSahibi(tesisMalSahibi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisAltIsleticiEkle(List<TesisAltIsletici> tesisAltIsleticiList){

        try{
            tesisDao.InsertTesisAltIsletici(tesisAltIsleticiList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisEkOzellikEkle(List<TesisEkOzellik> tesisEkOzellikList){

        try{
            tesisDao.InsertTesisEkOzellik(tesisEkOzellikList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisRuhsatBilgileriEkle(List<TesisRuhsatBilgileri> tesisRuhsatBilgileriList){

        try{
            tesisDao.InsertTesisRuhsatBilgileri(tesisRuhsatBilgileriList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisRuhsatBilgileriEkle(TesisRuhsatBilgileri tesisRuhsatBilgileri){

        try{
            tesisDao.InsertTesisRuhsatBilgileri(tesisRuhsatBilgileri);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisOzellikSil(TesisOzellik tesisOzellik){

        try{
            tesisDao.DeleteTesisOzellik(tesisOzellik);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisRuhsatBilgileriSil(TesisRuhsatBilgileri tesisRuhsatBilgileri){

        try{
            tesisDao.DeleteTesisRuhsatBilgileri(tesisRuhsatBilgileri);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisMalSahibiSil(TesisMalSahibi tesisMalSahibi){

        try{
            tesisDao.DeleteTesisMalSahibi(tesisMalSahibi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisBelgeSahibiSil(TesisBelgeSahibi tesisBelgeSahibi){

        try{
            tesisDao.DeleteTesisBelgeSahibi(tesisBelgeSahibi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TumTesisleriTemizle(){

        try{
            tesisDao.DeleteAllTesis();
            tesisDao.DeleteAllTesisAltIsletici();
            tesisDao.DeleteAllTesisBelgeSahibi();
            tesisDao.DeleteAllTesisEkOzellik();
            tesisDao.DeleteAllTesisKapasite();
            tesisDao.DeleteAllTesisMalSahibi();
            tesisDao.DeleteAllTesisOzellik();
            tesisDao.DeleteAllTesisRuhsatBilgileri();
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public Tesis GetTesisBilgisi(int tesisId){
        try{
            Tesis tesis = tesisDao.SelectTesisBilgisi(tesisId);
            return tesis;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisDTO> GetTesisDTOListesi(){
        try{
            List<TesisDTO> datas = tesisDao.SelectTesisDTOListesi();

            for(int i=0; i<datas.size(); i++){
                List<TesisOzellik> ozellikListesi = GetTesisOzellikListesi(datas.get(i).TesisId);
                datas.get(i).TurSinif = StringHelper.TesisOzellikStringAl(ozellikListesi, context);
            }

            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisOzellik> GetTesisOzellikListesi(int tesisId){
        try{
            List<TesisOzellik> datas = tesisDao.SelectTesisOzellik(tesisId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisBelgeSahibi> GetBelgeSahibiListesi(int tesisId){
        try{
            List<TesisBelgeSahibi> datas = tesisDao.SelectTesisBelgeSahibi(tesisId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisMalSahibi> GetMalSahibiListesi(int tesisId){
        try{
            List<TesisMalSahibi> datas = tesisDao.SelectTesisMalSahibi(tesisId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisRuhsatBilgileri> GetRuhsatBilgileriListesi(int tesisId){
        try{
            List<TesisRuhsatBilgileri> datas = tesisDao.SelectTesisRuhsatBilgileri(tesisId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisKapasite> GetKapasiteBilgisi(int tesisId){
        try{
            List<TesisKapasite> datas = tesisDao.SelectTesisKapasite(tesisId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<KapasiteDTO> GetKapasiteDTOByTesisId(int tesisId){
        try{
            List<KapasiteDTO> datas = tesisDao.GetKapasiteDtoListesiByTesisId(tesisId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public int GetMaxTesisOzellikId(){
        try{
            long maxValue = tesisDao.SelectMaxTesisOzellikId();
            return (int) maxValue;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int GetMaxTesisRuhsatBilgileriId(){
        try{
            long maxValue = tesisDao.SelectMaxTesisRuhsatBilgileriId();
            return (int) maxValue;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int GetMaxTesisMalSahibiIdId(){
        try{
            long maxValue = tesisDao.SelectMaxTesisMalSahibiId();
            return (int) maxValue;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int GetMaxTesisBelgeSahibiId(){
        try{
            long maxValue = tesisDao.SelectMaxTesisBelgeSahibiId();
            return (int) maxValue;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

}
