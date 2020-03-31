package com.ttbis.ttbis_mobil_uygulama.Dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class SoruDao_Impl implements SoruDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfSoru;

  private final EntityInsertionAdapter __insertionAdapterOfCevap;

  private final EntityDeletionOrUpdateAdapter __updateAdapterOfCevap;

  public SoruDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSoru = new EntityInsertionAdapter<Soru>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `Soru`(`SoruId`,`FormKategoriId`,`SoruAdi`,`SoruTipiId`,`Aciklama`,`MinDeger`,`MaxDeger`,`ArtisMiktari`,`Sira`,`TebligNo`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Soru value) {
        stmt.bindLong(1, value.getSoruId());
        stmt.bindLong(2, value.getFormKategoriId());
        if (value.getSoruAdi() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getSoruAdi());
        }
        stmt.bindLong(4, value.getSoruTipiId());
        if (value.getAciklama() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getAciklama());
        }
        stmt.bindLong(6, value.getMinDeger());
        stmt.bindLong(7, value.getMaxDeger());
        stmt.bindLong(8, value.getArtisMiktari());
        stmt.bindLong(9, value.getSira());
        if (value.getTebligNo() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getTebligNo());
        }
      }
    };
    this.__insertionAdapterOfCevap = new EntityInsertionAdapter<Cevap>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `Cevap`(`CevapId`,`SoruId`,`TesisKoduId`,`CevapDegeri`,`Aciklama`,`OlusturanKullaniciId`,`OlusturanSektorTemsilcisiId`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Cevap value) {
        stmt.bindLong(1, value.getCevapId());
        stmt.bindLong(2, value.getSoruId());
        stmt.bindLong(3, value.getTesisKoduId());
        stmt.bindLong(4, value.getCevapDegeri());
        if (value.getAciklama() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getAciklama());
        }
        stmt.bindLong(6, value.getOlusturanKullaniciId());
        stmt.bindLong(7, value.getOlusturanSektorTemsilcisiId());
      }
    };
    this.__updateAdapterOfCevap = new EntityDeletionOrUpdateAdapter<Cevap>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `Cevap` SET `CevapId` = ?,`SoruId` = ?,`TesisKoduId` = ?,`CevapDegeri` = ?,`Aciklama` = ?,`OlusturanKullaniciId` = ?,`OlusturanSektorTemsilcisiId` = ? WHERE `CevapId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Cevap value) {
        stmt.bindLong(1, value.getCevapId());
        stmt.bindLong(2, value.getSoruId());
        stmt.bindLong(3, value.getTesisKoduId());
        stmt.bindLong(4, value.getCevapDegeri());
        if (value.getAciklama() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getAciklama());
        }
        stmt.bindLong(6, value.getOlusturanKullaniciId());
        stmt.bindLong(7, value.getOlusturanSektorTemsilcisiId());
        stmt.bindLong(8, value.getCevapId());
      }
    };
  }

  @Override
  public void InsertSoru(List<Soru> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfSoru.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertCevap(List<Cevap> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfCevap.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertCevap(Cevap data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfCevap.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void UpdateCevap(Cevap data) {
    __db.beginTransaction();
    try {
      __updateAdapterOfCevap.handle(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<Soru> GetAllSorular() {
    final String _sql = "SELECT * FROM Soru ORDER BY sira";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfSoruId = _cursor.getColumnIndexOrThrow("SoruId");
      final int _cursorIndexOfFormKategoriId = _cursor.getColumnIndexOrThrow("FormKategoriId");
      final int _cursorIndexOfSoruAdi = _cursor.getColumnIndexOrThrow("SoruAdi");
      final int _cursorIndexOfSoruTipiId = _cursor.getColumnIndexOrThrow("SoruTipiId");
      final int _cursorIndexOfAciklama = _cursor.getColumnIndexOrThrow("Aciklama");
      final int _cursorIndexOfMinDeger = _cursor.getColumnIndexOrThrow("MinDeger");
      final int _cursorIndexOfMaxDeger = _cursor.getColumnIndexOrThrow("MaxDeger");
      final int _cursorIndexOfArtisMiktari = _cursor.getColumnIndexOrThrow("ArtisMiktari");
      final int _cursorIndexOfSira = _cursor.getColumnIndexOrThrow("Sira");
      final int _cursorIndexOfTebligNo = _cursor.getColumnIndexOrThrow("TebligNo");
      final List<Soru> _result = new ArrayList<Soru>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final Soru _item;
        _item = new Soru();
        final int _tmpSoruId;
        _tmpSoruId = (int) _cursor.getInt(_cursorIndexOfSoruId);
        _item.setSoruId(_tmpSoruId);
        final int _tmpFormKategoriId;
        _tmpFormKategoriId = (int) _cursor.getInt(_cursorIndexOfFormKategoriId);
        _item.setFormKategoriId(_tmpFormKategoriId);
        final String _tmpSoruAdi;
        _tmpSoruAdi = _cursor.getString(_cursorIndexOfSoruAdi);
        _item.setSoruAdi(_tmpSoruAdi);
        final int _tmpSoruTipiId;
        _tmpSoruTipiId = (int) _cursor.getInt(_cursorIndexOfSoruTipiId);
        _item.setSoruTipiId(_tmpSoruTipiId);
        final String _tmpAciklama;
        _tmpAciklama = _cursor.getString(_cursorIndexOfAciklama);
        _item.setAciklama(_tmpAciklama);
        final int _tmpMinDeger;
        _tmpMinDeger = (int) _cursor.getInt(_cursorIndexOfMinDeger);
        _item.setMinDeger(_tmpMinDeger);
        final int _tmpMaxDeger;
        _tmpMaxDeger = (int) _cursor.getInt(_cursorIndexOfMaxDeger);
        _item.setMaxDeger(_tmpMaxDeger);
        final int _tmpArtisMiktari;
        _tmpArtisMiktari = (int) _cursor.getInt(_cursorIndexOfArtisMiktari);
        _item.setArtisMiktari(_tmpArtisMiktari);
        final int _tmpSira;
        _tmpSira = (int) _cursor.getInt(_cursorIndexOfSira);
        _item.setSira(_tmpSira);
        final String _tmpTebligNo;
        _tmpTebligNo = _cursor.getString(_cursorIndexOfTebligNo);
        _item.setTebligNo(_tmpTebligNo);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Cevap> GetAllCevaplar() {
    final String _sql = "SELECT * FROM Cevap";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfCevapId = _cursor.getColumnIndexOrThrow("CevapId");
      final int _cursorIndexOfSoruId = _cursor.getColumnIndexOrThrow("SoruId");
      final int _cursorIndexOfTesisKoduId = _cursor.getColumnIndexOrThrow("TesisKoduId");
      final int _cursorIndexOfCevapDegeri = _cursor.getColumnIndexOrThrow("CevapDegeri");
      final int _cursorIndexOfAciklama = _cursor.getColumnIndexOrThrow("Aciklama");
      final int _cursorIndexOfOlusturanKullaniciId = _cursor.getColumnIndexOrThrow("OlusturanKullaniciId");
      final int _cursorIndexOfOlusturanSektorTemsilcisiId = _cursor.getColumnIndexOrThrow("OlusturanSektorTemsilcisiId");
      final List<Cevap> _result = new ArrayList<Cevap>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final Cevap _item;
        _item = new Cevap();
        final int _tmpCevapId;
        _tmpCevapId = (int) _cursor.getInt(_cursorIndexOfCevapId);
        _item.setCevapId(_tmpCevapId);
        final int _tmpSoruId;
        _tmpSoruId = (int) _cursor.getInt(_cursorIndexOfSoruId);
        _item.setSoruId(_tmpSoruId);
        final int _tmpTesisKoduId;
        _tmpTesisKoduId = (int) _cursor.getInt(_cursorIndexOfTesisKoduId);
        _item.setTesisKoduId(_tmpTesisKoduId);
        final int _tmpCevapDegeri;
        _tmpCevapDegeri = (int) _cursor.getInt(_cursorIndexOfCevapDegeri);
        _item.setCevapDegeri(_tmpCevapDegeri);
        final String _tmpAciklama;
        _tmpAciklama = _cursor.getString(_cursorIndexOfAciklama);
        _item.setAciklama(_tmpAciklama);
        final int _tmpOlusturanKullaniciId;
        _tmpOlusturanKullaniciId = (int) _cursor.getInt(_cursorIndexOfOlusturanKullaniciId);
        _item.setOlusturanKullaniciId(_tmpOlusturanKullaniciId);
        final int _tmpOlusturanSektorTemsilcisiId;
        _tmpOlusturanSektorTemsilcisiId = (int) _cursor.getInt(_cursorIndexOfOlusturanSektorTemsilcisiId);
        _item.setOlusturanSektorTemsilcisiId(_tmpOlusturanSektorTemsilcisiId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Cevap GetCevapBySoruId(int soruId) {
    final String _sql = "SELECT * FROM Cevap WHERE SoruId =?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, soruId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfCevapId = _cursor.getColumnIndexOrThrow("CevapId");
      final int _cursorIndexOfSoruId = _cursor.getColumnIndexOrThrow("SoruId");
      final int _cursorIndexOfTesisKoduId = _cursor.getColumnIndexOrThrow("TesisKoduId");
      final int _cursorIndexOfCevapDegeri = _cursor.getColumnIndexOrThrow("CevapDegeri");
      final int _cursorIndexOfAciklama = _cursor.getColumnIndexOrThrow("Aciklama");
      final int _cursorIndexOfOlusturanKullaniciId = _cursor.getColumnIndexOrThrow("OlusturanKullaniciId");
      final int _cursorIndexOfOlusturanSektorTemsilcisiId = _cursor.getColumnIndexOrThrow("OlusturanSektorTemsilcisiId");
      final Cevap _result;
      if(_cursor.moveToFirst()) {
        _result = new Cevap();
        final int _tmpCevapId;
        _tmpCevapId = (int) _cursor.getInt(_cursorIndexOfCevapId);
        _result.setCevapId(_tmpCevapId);
        final int _tmpSoruId;
        _tmpSoruId = (int) _cursor.getInt(_cursorIndexOfSoruId);
        _result.setSoruId(_tmpSoruId);
        final int _tmpTesisKoduId;
        _tmpTesisKoduId = (int) _cursor.getInt(_cursorIndexOfTesisKoduId);
        _result.setTesisKoduId(_tmpTesisKoduId);
        final int _tmpCevapDegeri;
        _tmpCevapDegeri = (int) _cursor.getInt(_cursorIndexOfCevapDegeri);
        _result.setCevapDegeri(_tmpCevapDegeri);
        final String _tmpAciklama;
        _tmpAciklama = _cursor.getString(_cursorIndexOfAciklama);
        _result.setAciklama(_tmpAciklama);
        final int _tmpOlusturanKullaniciId;
        _tmpOlusturanKullaniciId = (int) _cursor.getInt(_cursorIndexOfOlusturanKullaniciId);
        _result.setOlusturanKullaniciId(_tmpOlusturanKullaniciId);
        final int _tmpOlusturanSektorTemsilcisiId;
        _tmpOlusturanSektorTemsilcisiId = (int) _cursor.getInt(_cursorIndexOfOlusturanSektorTemsilcisiId);
        _result.setOlusturanSektorTemsilcisiId(_tmpOlusturanSektorTemsilcisiId);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
