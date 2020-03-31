package com.ttbis.ttbis_mobil_uygulama.Database;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomOpenHelper.Delegate;
import androidx.room.util.TableInfo;
import androidx.room.util.TableInfo.Column;
import androidx.room.util.TableInfo.ForeignKey;
import androidx.room.util.TableInfo.Index;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Callback;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Configuration;
import com.ttbis.ttbis_mobil_uygulama.Dao.EvrakDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.EvrakDao_Impl;
import com.ttbis.ttbis_mobil_uygulama.Dao.KodAlanlariDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.KodAlanlariDao_Impl;
import com.ttbis.ttbis_mobil_uygulama.Dao.KullaniciDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.KullaniciDao_Impl;
import com.ttbis.ttbis_mobil_uygulama.Dao.SoruDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.SoruDao_Impl;
import com.ttbis.ttbis_mobil_uygulama.Dao.TesisDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.TesisDao_Impl;
import java.lang.IllegalStateException;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.HashMap;
import java.util.HashSet;

@SuppressWarnings("unchecked")
public final class DatabaseContext_Impl extends DatabaseContext {
  private volatile KullaniciDao _kullaniciDao;

  private volatile KodAlanlariDao _kodAlanlariDao;

  private volatile EvrakDao _evrakDao;

  private volatile TesisDao _tesisDao;

  private volatile SoruDao _soruDao;

  @Override
  protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(SupportSQLiteDatabase _db) {
        _db.execSQL("CREATE TABLE IF NOT EXISTS `Kullanici` (`KullaniciId` INTEGER NOT NULL, `UnvanId` INTEGER NOT NULL, `KadroId` INTEGER NOT NULL, `KullaniciAd` TEXT, `Sifre` TEXT, `Ad` TEXT, `Soyad` TEXT, `MailAdres` TEXT, `KidemSirasi` INTEGER NOT NULL, PRIMARY KEY(`KullaniciId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `KodAlanlari` (`KodAlanlariId` INTEGER NOT NULL, `KodAlanlariParentId` INTEGER NOT NULL, `KodKategoriId` INTEGER NOT NULL, `KodAlanlariAd` TEXT, `EkKod` TEXT, `KodAlanlariOrderBy` INTEGER NOT NULL, PRIMARY KEY(`KodAlanlariId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `KodKategori` (`KodKategoriId` INTEGER NOT NULL, `KodKategoriAd` TEXT, `KodKategoriAciklama` TEXT, PRIMARY KEY(`KodKategoriId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `Tesis` (`TesisId` INTEGER NOT NULL, `BelgeNo` TEXT, `BelgeTarihi` TEXT, `TesisTipId` INTEGER NOT NULL, `BelgeDurumId` INTEGER NOT NULL, `DosyaTurId` INTEGER NOT NULL, `TesisAdi` TEXT, `TesisIsletmeci` TEXT, `TesisIsletmeciTcVkn` TEXT, `SureYil` INTEGER NOT NULL, `IlKodu` TEXT, `IlAdi` TEXT, `IlceKodu` TEXT, `IlceAdi` TEXT, `Adres` TEXT, `Enlem` TEXT, `Boylam` TEXT, PRIMARY KEY(`TesisId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `Evrak` (`EvrakId` INTEGER NOT NULL, `TesisId` INTEGER NOT NULL, `EvrakTipiId` INTEGER NOT NULL, `DosyaYolu` TEXT, `EvrakTarihi` TEXT, `EvrakSayi` TEXT, `Boyut` INTEGER NOT NULL, PRIMARY KEY(`EvrakId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `TesisKapasite` (`TesisKapasiteId` INTEGER NOT NULL, `TesisId` INTEGER NOT NULL, `TesisOzellikId` INTEGER NOT NULL, `KapasiteTurId` INTEGER NOT NULL, `KapasiteBirimId` INTEGER NOT NULL, `Deger1` INTEGER NOT NULL, `Birim1` INTEGER NOT NULL, `Deger2` INTEGER NOT NULL, `Birim2` INTEGER NOT NULL, `Deger3` INTEGER NOT NULL, `Birim3` INTEGER NOT NULL, `KismiDurumId` INTEGER NOT NULL, PRIMARY KEY(`TesisKapasiteId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `TesisBelgeSahibi` (`TesisBelgeSahibiId` INTEGER NOT NULL, `TesisId` INTEGER NOT NULL, `BelgeSahibiAdi` TEXT, `BelgeSahibiTc` TEXT, `BelgeSahibiVkn` TEXT, `VergiDairesi` TEXT, PRIMARY KEY(`TesisBelgeSahibiId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `TesisOzellik` (`TesisOzellikId` INTEGER NOT NULL, `TesisId` INTEGER NOT NULL, `TurId` INTEGER NOT NULL, `AltTurId` INTEGER NOT NULL, `SinifId` INTEGER NOT NULL, PRIMARY KEY(`TesisOzellikId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `TesisEkOzellik` (`TesisEkOzellikId` INTEGER NOT NULL, `TesisId` INTEGER NOT NULL, `TesisOzellikId` INTEGER NOT NULL, `EkOzellikKodAlanlariId` INTEGER NOT NULL, PRIMARY KEY(`TesisEkOzellikId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `TesisMalSahibi` (`TesisMalSahibiId` INTEGER NOT NULL, `TesisId` INTEGER NOT NULL, `MalSahibiAdi` TEXT, PRIMARY KEY(`TesisMalSahibiId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `TesisRuhsatBilgileri` (`TesisRuhsatBilgileriId` INTEGER NOT NULL, `TesisId` INTEGER NOT NULL, `Ada` TEXT, `Pafta` TEXT, `Parsel` TEXT, PRIMARY KEY(`TesisRuhsatBilgileriId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `TesisAltIsletici` (`TesisAltIsleticiId` INTEGER NOT NULL, `TesisId` INTEGER NOT NULL, `KapasiteBirimId` INTEGER NOT NULL, `Unite` TEXT, `Unvan` TEXT, `SerhEdilsinMi` INTEGER NOT NULL, PRIMARY KEY(`TesisAltIsleticiId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `Soru` (`SoruId` INTEGER NOT NULL, `FormKategoriId` INTEGER NOT NULL, `SoruAdi` TEXT, `SoruTipiId` INTEGER NOT NULL, `Aciklama` TEXT, `MinDeger` INTEGER NOT NULL, `MaxDeger` INTEGER NOT NULL, `ArtisMiktari` INTEGER NOT NULL, `Sira` INTEGER NOT NULL, `TebligNo` TEXT, PRIMARY KEY(`SoruId`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `Cevap` (`CevapId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `SoruId` INTEGER NOT NULL, `TesisKoduId` INTEGER NOT NULL, `CevapDegeri` INTEGER NOT NULL, `Aciklama` TEXT, `OlusturanKullaniciId` INTEGER NOT NULL, `OlusturanSektorTemsilcisiId` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"da09c434a1d82fb8fce32d71ee0506c4\")");
      }

      @Override
      public void dropAllTables(SupportSQLiteDatabase _db) {
        _db.execSQL("DROP TABLE IF EXISTS `Kullanici`");
        _db.execSQL("DROP TABLE IF EXISTS `KodAlanlari`");
        _db.execSQL("DROP TABLE IF EXISTS `KodKategori`");
        _db.execSQL("DROP TABLE IF EXISTS `Tesis`");
        _db.execSQL("DROP TABLE IF EXISTS `Evrak`");
        _db.execSQL("DROP TABLE IF EXISTS `TesisKapasite`");
        _db.execSQL("DROP TABLE IF EXISTS `TesisBelgeSahibi`");
        _db.execSQL("DROP TABLE IF EXISTS `TesisOzellik`");
        _db.execSQL("DROP TABLE IF EXISTS `TesisEkOzellik`");
        _db.execSQL("DROP TABLE IF EXISTS `TesisMalSahibi`");
        _db.execSQL("DROP TABLE IF EXISTS `TesisRuhsatBilgileri`");
        _db.execSQL("DROP TABLE IF EXISTS `TesisAltIsletici`");
        _db.execSQL("DROP TABLE IF EXISTS `Soru`");
        _db.execSQL("DROP TABLE IF EXISTS `Cevap`");
      }

      @Override
      protected void onCreate(SupportSQLiteDatabase _db) {
        if (mCallbacks != null) {
          for (int _i = 0, _size = mCallbacks.size(); _i < _size; _i++) {
            mCallbacks.get(_i).onCreate(_db);
          }
        }
      }

      @Override
      public void onOpen(SupportSQLiteDatabase _db) {
        mDatabase = _db;
        internalInitInvalidationTracker(_db);
        if (mCallbacks != null) {
          for (int _i = 0, _size = mCallbacks.size(); _i < _size; _i++) {
            mCallbacks.get(_i).onOpen(_db);
          }
        }
      }

      @Override
      protected void validateMigration(SupportSQLiteDatabase _db) {
        final HashMap<String, TableInfo.Column> _columnsKullanici = new HashMap<String, TableInfo.Column>(9);
        _columnsKullanici.put("KullaniciId", new TableInfo.Column("KullaniciId", "INTEGER", true, 1));
        _columnsKullanici.put("UnvanId", new TableInfo.Column("UnvanId", "INTEGER", true, 0));
        _columnsKullanici.put("KadroId", new TableInfo.Column("KadroId", "INTEGER", true, 0));
        _columnsKullanici.put("KullaniciAd", new TableInfo.Column("KullaniciAd", "TEXT", false, 0));
        _columnsKullanici.put("Sifre", new TableInfo.Column("Sifre", "TEXT", false, 0));
        _columnsKullanici.put("Ad", new TableInfo.Column("Ad", "TEXT", false, 0));
        _columnsKullanici.put("Soyad", new TableInfo.Column("Soyad", "TEXT", false, 0));
        _columnsKullanici.put("MailAdres", new TableInfo.Column("MailAdres", "TEXT", false, 0));
        _columnsKullanici.put("KidemSirasi", new TableInfo.Column("KidemSirasi", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysKullanici = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesKullanici = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoKullanici = new TableInfo("Kullanici", _columnsKullanici, _foreignKeysKullanici, _indicesKullanici);
        final TableInfo _existingKullanici = TableInfo.read(_db, "Kullanici");
        if (! _infoKullanici.equals(_existingKullanici)) {
          throw new IllegalStateException("Migration didn't properly handle Kullanici(com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici).\n"
                  + " Expected:\n" + _infoKullanici + "\n"
                  + " Found:\n" + _existingKullanici);
        }
        final HashMap<String, TableInfo.Column> _columnsKodAlanlari = new HashMap<String, TableInfo.Column>(6);
        _columnsKodAlanlari.put("KodAlanlariId", new TableInfo.Column("KodAlanlariId", "INTEGER", true, 1));
        _columnsKodAlanlari.put("KodAlanlariParentId", new TableInfo.Column("KodAlanlariParentId", "INTEGER", true, 0));
        _columnsKodAlanlari.put("KodKategoriId", new TableInfo.Column("KodKategoriId", "INTEGER", true, 0));
        _columnsKodAlanlari.put("KodAlanlariAd", new TableInfo.Column("KodAlanlariAd", "TEXT", false, 0));
        _columnsKodAlanlari.put("EkKod", new TableInfo.Column("EkKod", "TEXT", false, 0));
        _columnsKodAlanlari.put("KodAlanlariOrderBy", new TableInfo.Column("KodAlanlariOrderBy", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysKodAlanlari = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesKodAlanlari = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoKodAlanlari = new TableInfo("KodAlanlari", _columnsKodAlanlari, _foreignKeysKodAlanlari, _indicesKodAlanlari);
        final TableInfo _existingKodAlanlari = TableInfo.read(_db, "KodAlanlari");
        if (! _infoKodAlanlari.equals(_existingKodAlanlari)) {
          throw new IllegalStateException("Migration didn't properly handle KodAlanlari(com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari).\n"
                  + " Expected:\n" + _infoKodAlanlari + "\n"
                  + " Found:\n" + _existingKodAlanlari);
        }
        final HashMap<String, TableInfo.Column> _columnsKodKategori = new HashMap<String, TableInfo.Column>(3);
        _columnsKodKategori.put("KodKategoriId", new TableInfo.Column("KodKategoriId", "INTEGER", true, 1));
        _columnsKodKategori.put("KodKategoriAd", new TableInfo.Column("KodKategoriAd", "TEXT", false, 0));
        _columnsKodKategori.put("KodKategoriAciklama", new TableInfo.Column("KodKategoriAciklama", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysKodKategori = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesKodKategori = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoKodKategori = new TableInfo("KodKategori", _columnsKodKategori, _foreignKeysKodKategori, _indicesKodKategori);
        final TableInfo _existingKodKategori = TableInfo.read(_db, "KodKategori");
        if (! _infoKodKategori.equals(_existingKodKategori)) {
          throw new IllegalStateException("Migration didn't properly handle KodKategori(com.ttbis.ttbis_mobil_uygulama.Entity.KodKategori).\n"
                  + " Expected:\n" + _infoKodKategori + "\n"
                  + " Found:\n" + _existingKodKategori);
        }
        final HashMap<String, TableInfo.Column> _columnsTesis = new HashMap<String, TableInfo.Column>(17);
        _columnsTesis.put("TesisId", new TableInfo.Column("TesisId", "INTEGER", true, 1));
        _columnsTesis.put("BelgeNo", new TableInfo.Column("BelgeNo", "TEXT", false, 0));
        _columnsTesis.put("BelgeTarihi", new TableInfo.Column("BelgeTarihi", "TEXT", false, 0));
        _columnsTesis.put("TesisTipId", new TableInfo.Column("TesisTipId", "INTEGER", true, 0));
        _columnsTesis.put("BelgeDurumId", new TableInfo.Column("BelgeDurumId", "INTEGER", true, 0));
        _columnsTesis.put("DosyaTurId", new TableInfo.Column("DosyaTurId", "INTEGER", true, 0));
        _columnsTesis.put("TesisAdi", new TableInfo.Column("TesisAdi", "TEXT", false, 0));
        _columnsTesis.put("TesisIsletmeci", new TableInfo.Column("TesisIsletmeci", "TEXT", false, 0));
        _columnsTesis.put("TesisIsletmeciTcVkn", new TableInfo.Column("TesisIsletmeciTcVkn", "TEXT", false, 0));
        _columnsTesis.put("SureYil", new TableInfo.Column("SureYil", "INTEGER", true, 0));
        _columnsTesis.put("IlKodu", new TableInfo.Column("IlKodu", "TEXT", false, 0));
        _columnsTesis.put("IlAdi", new TableInfo.Column("IlAdi", "TEXT", false, 0));
        _columnsTesis.put("IlceKodu", new TableInfo.Column("IlceKodu", "TEXT", false, 0));
        _columnsTesis.put("IlceAdi", new TableInfo.Column("IlceAdi", "TEXT", false, 0));
        _columnsTesis.put("Adres", new TableInfo.Column("Adres", "TEXT", false, 0));
        _columnsTesis.put("Enlem", new TableInfo.Column("Enlem", "TEXT", false, 0));
        _columnsTesis.put("Boylam", new TableInfo.Column("Boylam", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTesis = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTesis = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTesis = new TableInfo("Tesis", _columnsTesis, _foreignKeysTesis, _indicesTesis);
        final TableInfo _existingTesis = TableInfo.read(_db, "Tesis");
        if (! _infoTesis.equals(_existingTesis)) {
          throw new IllegalStateException("Migration didn't properly handle Tesis(com.ttbis.ttbis_mobil_uygulama.Entity.Tesis).\n"
                  + " Expected:\n" + _infoTesis + "\n"
                  + " Found:\n" + _existingTesis);
        }
        final HashMap<String, TableInfo.Column> _columnsEvrak = new HashMap<String, TableInfo.Column>(7);
        _columnsEvrak.put("EvrakId", new TableInfo.Column("EvrakId", "INTEGER", true, 1));
        _columnsEvrak.put("TesisId", new TableInfo.Column("TesisId", "INTEGER", true, 0));
        _columnsEvrak.put("EvrakTipiId", new TableInfo.Column("EvrakTipiId", "INTEGER", true, 0));
        _columnsEvrak.put("DosyaYolu", new TableInfo.Column("DosyaYolu", "TEXT", false, 0));
        _columnsEvrak.put("EvrakTarihi", new TableInfo.Column("EvrakTarihi", "TEXT", false, 0));
        _columnsEvrak.put("EvrakSayi", new TableInfo.Column("EvrakSayi", "TEXT", false, 0));
        _columnsEvrak.put("Boyut", new TableInfo.Column("Boyut", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysEvrak = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesEvrak = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoEvrak = new TableInfo("Evrak", _columnsEvrak, _foreignKeysEvrak, _indicesEvrak);
        final TableInfo _existingEvrak = TableInfo.read(_db, "Evrak");
        if (! _infoEvrak.equals(_existingEvrak)) {
          throw new IllegalStateException("Migration didn't properly handle Evrak(com.ttbis.ttbis_mobil_uygulama.Entity.Evrak).\n"
                  + " Expected:\n" + _infoEvrak + "\n"
                  + " Found:\n" + _existingEvrak);
        }
        final HashMap<String, TableInfo.Column> _columnsTesisKapasite = new HashMap<String, TableInfo.Column>(12);
        _columnsTesisKapasite.put("TesisKapasiteId", new TableInfo.Column("TesisKapasiteId", "INTEGER", true, 1));
        _columnsTesisKapasite.put("TesisId", new TableInfo.Column("TesisId", "INTEGER", true, 0));
        _columnsTesisKapasite.put("TesisOzellikId", new TableInfo.Column("TesisOzellikId", "INTEGER", true, 0));
        _columnsTesisKapasite.put("KapasiteTurId", new TableInfo.Column("KapasiteTurId", "INTEGER", true, 0));
        _columnsTesisKapasite.put("KapasiteBirimId", new TableInfo.Column("KapasiteBirimId", "INTEGER", true, 0));
        _columnsTesisKapasite.put("Deger1", new TableInfo.Column("Deger1", "INTEGER", true, 0));
        _columnsTesisKapasite.put("Birim1", new TableInfo.Column("Birim1", "INTEGER", true, 0));
        _columnsTesisKapasite.put("Deger2", new TableInfo.Column("Deger2", "INTEGER", true, 0));
        _columnsTesisKapasite.put("Birim2", new TableInfo.Column("Birim2", "INTEGER", true, 0));
        _columnsTesisKapasite.put("Deger3", new TableInfo.Column("Deger3", "INTEGER", true, 0));
        _columnsTesisKapasite.put("Birim3", new TableInfo.Column("Birim3", "INTEGER", true, 0));
        _columnsTesisKapasite.put("KismiDurumId", new TableInfo.Column("KismiDurumId", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTesisKapasite = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTesisKapasite = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTesisKapasite = new TableInfo("TesisKapasite", _columnsTesisKapasite, _foreignKeysTesisKapasite, _indicesTesisKapasite);
        final TableInfo _existingTesisKapasite = TableInfo.read(_db, "TesisKapasite");
        if (! _infoTesisKapasite.equals(_existingTesisKapasite)) {
          throw new IllegalStateException("Migration didn't properly handle TesisKapasite(com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite).\n"
                  + " Expected:\n" + _infoTesisKapasite + "\n"
                  + " Found:\n" + _existingTesisKapasite);
        }
        final HashMap<String, TableInfo.Column> _columnsTesisBelgeSahibi = new HashMap<String, TableInfo.Column>(6);
        _columnsTesisBelgeSahibi.put("TesisBelgeSahibiId", new TableInfo.Column("TesisBelgeSahibiId", "INTEGER", true, 1));
        _columnsTesisBelgeSahibi.put("TesisId", new TableInfo.Column("TesisId", "INTEGER", true, 0));
        _columnsTesisBelgeSahibi.put("BelgeSahibiAdi", new TableInfo.Column("BelgeSahibiAdi", "TEXT", false, 0));
        _columnsTesisBelgeSahibi.put("BelgeSahibiTc", new TableInfo.Column("BelgeSahibiTc", "TEXT", false, 0));
        _columnsTesisBelgeSahibi.put("BelgeSahibiVkn", new TableInfo.Column("BelgeSahibiVkn", "TEXT", false, 0));
        _columnsTesisBelgeSahibi.put("VergiDairesi", new TableInfo.Column("VergiDairesi", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTesisBelgeSahibi = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTesisBelgeSahibi = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTesisBelgeSahibi = new TableInfo("TesisBelgeSahibi", _columnsTesisBelgeSahibi, _foreignKeysTesisBelgeSahibi, _indicesTesisBelgeSahibi);
        final TableInfo _existingTesisBelgeSahibi = TableInfo.read(_db, "TesisBelgeSahibi");
        if (! _infoTesisBelgeSahibi.equals(_existingTesisBelgeSahibi)) {
          throw new IllegalStateException("Migration didn't properly handle TesisBelgeSahibi(com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi).\n"
                  + " Expected:\n" + _infoTesisBelgeSahibi + "\n"
                  + " Found:\n" + _existingTesisBelgeSahibi);
        }
        final HashMap<String, TableInfo.Column> _columnsTesisOzellik = new HashMap<String, TableInfo.Column>(5);
        _columnsTesisOzellik.put("TesisOzellikId", new TableInfo.Column("TesisOzellikId", "INTEGER", true, 1));
        _columnsTesisOzellik.put("TesisId", new TableInfo.Column("TesisId", "INTEGER", true, 0));
        _columnsTesisOzellik.put("TurId", new TableInfo.Column("TurId", "INTEGER", true, 0));
        _columnsTesisOzellik.put("AltTurId", new TableInfo.Column("AltTurId", "INTEGER", true, 0));
        _columnsTesisOzellik.put("SinifId", new TableInfo.Column("SinifId", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTesisOzellik = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTesisOzellik = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTesisOzellik = new TableInfo("TesisOzellik", _columnsTesisOzellik, _foreignKeysTesisOzellik, _indicesTesisOzellik);
        final TableInfo _existingTesisOzellik = TableInfo.read(_db, "TesisOzellik");
        if (! _infoTesisOzellik.equals(_existingTesisOzellik)) {
          throw new IllegalStateException("Migration didn't properly handle TesisOzellik(com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik).\n"
                  + " Expected:\n" + _infoTesisOzellik + "\n"
                  + " Found:\n" + _existingTesisOzellik);
        }
        final HashMap<String, TableInfo.Column> _columnsTesisEkOzellik = new HashMap<String, TableInfo.Column>(4);
        _columnsTesisEkOzellik.put("TesisEkOzellikId", new TableInfo.Column("TesisEkOzellikId", "INTEGER", true, 1));
        _columnsTesisEkOzellik.put("TesisId", new TableInfo.Column("TesisId", "INTEGER", true, 0));
        _columnsTesisEkOzellik.put("TesisOzellikId", new TableInfo.Column("TesisOzellikId", "INTEGER", true, 0));
        _columnsTesisEkOzellik.put("EkOzellikKodAlanlariId", new TableInfo.Column("EkOzellikKodAlanlariId", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTesisEkOzellik = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTesisEkOzellik = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTesisEkOzellik = new TableInfo("TesisEkOzellik", _columnsTesisEkOzellik, _foreignKeysTesisEkOzellik, _indicesTesisEkOzellik);
        final TableInfo _existingTesisEkOzellik = TableInfo.read(_db, "TesisEkOzellik");
        if (! _infoTesisEkOzellik.equals(_existingTesisEkOzellik)) {
          throw new IllegalStateException("Migration didn't properly handle TesisEkOzellik(com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik).\n"
                  + " Expected:\n" + _infoTesisEkOzellik + "\n"
                  + " Found:\n" + _existingTesisEkOzellik);
        }
        final HashMap<String, TableInfo.Column> _columnsTesisMalSahibi = new HashMap<String, TableInfo.Column>(3);
        _columnsTesisMalSahibi.put("TesisMalSahibiId", new TableInfo.Column("TesisMalSahibiId", "INTEGER", true, 1));
        _columnsTesisMalSahibi.put("TesisId", new TableInfo.Column("TesisId", "INTEGER", true, 0));
        _columnsTesisMalSahibi.put("MalSahibiAdi", new TableInfo.Column("MalSahibiAdi", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTesisMalSahibi = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTesisMalSahibi = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTesisMalSahibi = new TableInfo("TesisMalSahibi", _columnsTesisMalSahibi, _foreignKeysTesisMalSahibi, _indicesTesisMalSahibi);
        final TableInfo _existingTesisMalSahibi = TableInfo.read(_db, "TesisMalSahibi");
        if (! _infoTesisMalSahibi.equals(_existingTesisMalSahibi)) {
          throw new IllegalStateException("Migration didn't properly handle TesisMalSahibi(com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi).\n"
                  + " Expected:\n" + _infoTesisMalSahibi + "\n"
                  + " Found:\n" + _existingTesisMalSahibi);
        }
        final HashMap<String, TableInfo.Column> _columnsTesisRuhsatBilgileri = new HashMap<String, TableInfo.Column>(5);
        _columnsTesisRuhsatBilgileri.put("TesisRuhsatBilgileriId", new TableInfo.Column("TesisRuhsatBilgileriId", "INTEGER", true, 1));
        _columnsTesisRuhsatBilgileri.put("TesisId", new TableInfo.Column("TesisId", "INTEGER", true, 0));
        _columnsTesisRuhsatBilgileri.put("Ada", new TableInfo.Column("Ada", "TEXT", false, 0));
        _columnsTesisRuhsatBilgileri.put("Pafta", new TableInfo.Column("Pafta", "TEXT", false, 0));
        _columnsTesisRuhsatBilgileri.put("Parsel", new TableInfo.Column("Parsel", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTesisRuhsatBilgileri = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTesisRuhsatBilgileri = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTesisRuhsatBilgileri = new TableInfo("TesisRuhsatBilgileri", _columnsTesisRuhsatBilgileri, _foreignKeysTesisRuhsatBilgileri, _indicesTesisRuhsatBilgileri);
        final TableInfo _existingTesisRuhsatBilgileri = TableInfo.read(_db, "TesisRuhsatBilgileri");
        if (! _infoTesisRuhsatBilgileri.equals(_existingTesisRuhsatBilgileri)) {
          throw new IllegalStateException("Migration didn't properly handle TesisRuhsatBilgileri(com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri).\n"
                  + " Expected:\n" + _infoTesisRuhsatBilgileri + "\n"
                  + " Found:\n" + _existingTesisRuhsatBilgileri);
        }
        final HashMap<String, TableInfo.Column> _columnsTesisAltIsletici = new HashMap<String, TableInfo.Column>(6);
        _columnsTesisAltIsletici.put("TesisAltIsleticiId", new TableInfo.Column("TesisAltIsleticiId", "INTEGER", true, 1));
        _columnsTesisAltIsletici.put("TesisId", new TableInfo.Column("TesisId", "INTEGER", true, 0));
        _columnsTesisAltIsletici.put("KapasiteBirimId", new TableInfo.Column("KapasiteBirimId", "INTEGER", true, 0));
        _columnsTesisAltIsletici.put("Unite", new TableInfo.Column("Unite", "TEXT", false, 0));
        _columnsTesisAltIsletici.put("Unvan", new TableInfo.Column("Unvan", "TEXT", false, 0));
        _columnsTesisAltIsletici.put("SerhEdilsinMi", new TableInfo.Column("SerhEdilsinMi", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTesisAltIsletici = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTesisAltIsletici = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTesisAltIsletici = new TableInfo("TesisAltIsletici", _columnsTesisAltIsletici, _foreignKeysTesisAltIsletici, _indicesTesisAltIsletici);
        final TableInfo _existingTesisAltIsletici = TableInfo.read(_db, "TesisAltIsletici");
        if (! _infoTesisAltIsletici.equals(_existingTesisAltIsletici)) {
          throw new IllegalStateException("Migration didn't properly handle TesisAltIsletici(com.ttbis.ttbis_mobil_uygulama.Entity.TesisAltIsletici).\n"
                  + " Expected:\n" + _infoTesisAltIsletici + "\n"
                  + " Found:\n" + _existingTesisAltIsletici);
        }
        final HashMap<String, TableInfo.Column> _columnsSoru = new HashMap<String, TableInfo.Column>(10);
        _columnsSoru.put("SoruId", new TableInfo.Column("SoruId", "INTEGER", true, 1));
        _columnsSoru.put("FormKategoriId", new TableInfo.Column("FormKategoriId", "INTEGER", true, 0));
        _columnsSoru.put("SoruAdi", new TableInfo.Column("SoruAdi", "TEXT", false, 0));
        _columnsSoru.put("SoruTipiId", new TableInfo.Column("SoruTipiId", "INTEGER", true, 0));
        _columnsSoru.put("Aciklama", new TableInfo.Column("Aciklama", "TEXT", false, 0));
        _columnsSoru.put("MinDeger", new TableInfo.Column("MinDeger", "INTEGER", true, 0));
        _columnsSoru.put("MaxDeger", new TableInfo.Column("MaxDeger", "INTEGER", true, 0));
        _columnsSoru.put("ArtisMiktari", new TableInfo.Column("ArtisMiktari", "INTEGER", true, 0));
        _columnsSoru.put("Sira", new TableInfo.Column("Sira", "INTEGER", true, 0));
        _columnsSoru.put("TebligNo", new TableInfo.Column("TebligNo", "TEXT", false, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSoru = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSoru = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSoru = new TableInfo("Soru", _columnsSoru, _foreignKeysSoru, _indicesSoru);
        final TableInfo _existingSoru = TableInfo.read(_db, "Soru");
        if (! _infoSoru.equals(_existingSoru)) {
          throw new IllegalStateException("Migration didn't properly handle Soru(com.ttbis.ttbis_mobil_uygulama.Entity.Soru).\n"
                  + " Expected:\n" + _infoSoru + "\n"
                  + " Found:\n" + _existingSoru);
        }
        final HashMap<String, TableInfo.Column> _columnsCevap = new HashMap<String, TableInfo.Column>(7);
        _columnsCevap.put("CevapId", new TableInfo.Column("CevapId", "INTEGER", true, 1));
        _columnsCevap.put("SoruId", new TableInfo.Column("SoruId", "INTEGER", true, 0));
        _columnsCevap.put("TesisKoduId", new TableInfo.Column("TesisKoduId", "INTEGER", true, 0));
        _columnsCevap.put("CevapDegeri", new TableInfo.Column("CevapDegeri", "INTEGER", true, 0));
        _columnsCevap.put("Aciklama", new TableInfo.Column("Aciklama", "TEXT", false, 0));
        _columnsCevap.put("OlusturanKullaniciId", new TableInfo.Column("OlusturanKullaniciId", "INTEGER", true, 0));
        _columnsCevap.put("OlusturanSektorTemsilcisiId", new TableInfo.Column("OlusturanSektorTemsilcisiId", "INTEGER", true, 0));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCevap = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCevap = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCevap = new TableInfo("Cevap", _columnsCevap, _foreignKeysCevap, _indicesCevap);
        final TableInfo _existingCevap = TableInfo.read(_db, "Cevap");
        if (! _infoCevap.equals(_existingCevap)) {
          throw new IllegalStateException("Migration didn't properly handle Cevap(com.ttbis.ttbis_mobil_uygulama.Entity.Cevap).\n"
                  + " Expected:\n" + _infoCevap + "\n"
                  + " Found:\n" + _existingCevap);
        }
      }
    }, "da09c434a1d82fb8fce32d71ee0506c4", "2057fcb49c2d8b72ceb15e7f8688f04b");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(configuration.context)
        .name(configuration.name)
        .callback(_openCallback)
        .build();
    final SupportSQLiteOpenHelper _helper = configuration.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  protected InvalidationTracker createInvalidationTracker() {
    return new InvalidationTracker(this, "Kullanici","KodAlanlari","KodKategori","Tesis","Evrak","TesisKapasite","TesisBelgeSahibi","TesisOzellik","TesisEkOzellik","TesisMalSahibi","TesisRuhsatBilgileri","TesisAltIsletici","Soru","Cevap");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `Kullanici`");
      _db.execSQL("DELETE FROM `KodAlanlari`");
      _db.execSQL("DELETE FROM `KodKategori`");
      _db.execSQL("DELETE FROM `Tesis`");
      _db.execSQL("DELETE FROM `Evrak`");
      _db.execSQL("DELETE FROM `TesisKapasite`");
      _db.execSQL("DELETE FROM `TesisBelgeSahibi`");
      _db.execSQL("DELETE FROM `TesisOzellik`");
      _db.execSQL("DELETE FROM `TesisEkOzellik`");
      _db.execSQL("DELETE FROM `TesisMalSahibi`");
      _db.execSQL("DELETE FROM `TesisRuhsatBilgileri`");
      _db.execSQL("DELETE FROM `TesisAltIsletici`");
      _db.execSQL("DELETE FROM `Soru`");
      _db.execSQL("DELETE FROM `Cevap`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  public KullaniciDao kullaniciDao() {
    if (_kullaniciDao != null) {
      return _kullaniciDao;
    } else {
      synchronized(this) {
        if(_kullaniciDao == null) {
          _kullaniciDao = new KullaniciDao_Impl(this);
        }
        return _kullaniciDao;
      }
    }
  }

  @Override
  public KodAlanlariDao kodAlanlariDao() {
    if (_kodAlanlariDao != null) {
      return _kodAlanlariDao;
    } else {
      synchronized(this) {
        if(_kodAlanlariDao == null) {
          _kodAlanlariDao = new KodAlanlariDao_Impl(this);
        }
        return _kodAlanlariDao;
      }
    }
  }

  @Override
  public EvrakDao evrakDao() {
    if (_evrakDao != null) {
      return _evrakDao;
    } else {
      synchronized(this) {
        if(_evrakDao == null) {
          _evrakDao = new EvrakDao_Impl(this);
        }
        return _evrakDao;
      }
    }
  }

  @Override
  public TesisDao tesisDao() {
    if (_tesisDao != null) {
      return _tesisDao;
    } else {
      synchronized(this) {
        if(_tesisDao == null) {
          _tesisDao = new TesisDao_Impl(this);
        }
        return _tesisDao;
      }
    }
  }

  @Override
  public SoruDao soruDao() {
    if (_soruDao != null) {
      return _soruDao;
    } else {
      synchronized(this) {
        if(_soruDao == null) {
          _soruDao = new SoruDao_Impl(this);
        }
        return _soruDao;
      }
    }
  }
}
