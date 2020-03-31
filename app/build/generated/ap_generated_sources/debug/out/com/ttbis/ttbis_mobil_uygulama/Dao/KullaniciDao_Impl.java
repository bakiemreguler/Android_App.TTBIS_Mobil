package com.ttbis.ttbis_mobil_uygulama.Dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class KullaniciDao_Impl implements KullaniciDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfKullanici;

  public KullaniciDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfKullanici = new EntityInsertionAdapter<Kullanici>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `Kullanici`(`KullaniciId`,`UnvanId`,`KadroId`,`KullaniciAd`,`Sifre`,`Ad`,`Soyad`,`MailAdres`,`KidemSirasi`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Kullanici value) {
        stmt.bindLong(1, value.getKullaniciId());
        stmt.bindLong(2, value.getUnvanId());
        stmt.bindLong(3, value.getKadroId());
        if (value.getKullaniciAd() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getKullaniciAd());
        }
        if (value.getSifre() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getSifre());
        }
        if (value.getAd() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getAd());
        }
        if (value.getSoyad() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getSoyad());
        }
        if (value.getMailAdres() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getMailAdres());
        }
        stmt.bindLong(9, value.getKidemSirasi());
      }
    };
  }

  @Override
  public void InsertKullanici(Kullanici data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfKullanici.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<Kullanici> GetAllKullanicilar() {
    final String _sql = "SELECT * FROM Kullanici ORDER BY KullaniciId";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfKullaniciId = _cursor.getColumnIndexOrThrow("KullaniciId");
      final int _cursorIndexOfUnvanId = _cursor.getColumnIndexOrThrow("UnvanId");
      final int _cursorIndexOfKadroId = _cursor.getColumnIndexOrThrow("KadroId");
      final int _cursorIndexOfKullaniciAd = _cursor.getColumnIndexOrThrow("KullaniciAd");
      final int _cursorIndexOfSifre = _cursor.getColumnIndexOrThrow("Sifre");
      final int _cursorIndexOfAd = _cursor.getColumnIndexOrThrow("Ad");
      final int _cursorIndexOfSoyad = _cursor.getColumnIndexOrThrow("Soyad");
      final int _cursorIndexOfMailAdres = _cursor.getColumnIndexOrThrow("MailAdres");
      final int _cursorIndexOfKidemSirasi = _cursor.getColumnIndexOrThrow("KidemSirasi");
      final List<Kullanici> _result = new ArrayList<Kullanici>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final Kullanici _item;
        _item = new Kullanici();
        final int _tmpKullaniciId;
        _tmpKullaniciId = (int) _cursor.getInt(_cursorIndexOfKullaniciId);
        _item.setKullaniciId(_tmpKullaniciId);
        final int _tmpUnvanId;
        _tmpUnvanId = (int) _cursor.getInt(_cursorIndexOfUnvanId);
        _item.setUnvanId(_tmpUnvanId);
        final int _tmpKadroId;
        _tmpKadroId = (int) _cursor.getInt(_cursorIndexOfKadroId);
        _item.setKadroId(_tmpKadroId);
        final String _tmpKullaniciAd;
        _tmpKullaniciAd = _cursor.getString(_cursorIndexOfKullaniciAd);
        _item.setKullaniciAd(_tmpKullaniciAd);
        final String _tmpSifre;
        _tmpSifre = _cursor.getString(_cursorIndexOfSifre);
        _item.setSifre(_tmpSifre);
        final String _tmpAd;
        _tmpAd = _cursor.getString(_cursorIndexOfAd);
        _item.setAd(_tmpAd);
        final String _tmpSoyad;
        _tmpSoyad = _cursor.getString(_cursorIndexOfSoyad);
        _item.setSoyad(_tmpSoyad);
        final String _tmpMailAdres;
        _tmpMailAdres = _cursor.getString(_cursorIndexOfMailAdres);
        _item.setMailAdres(_tmpMailAdres);
        final int _tmpKidemSirasi;
        _tmpKidemSirasi = (int) _cursor.getInt(_cursorIndexOfKidemSirasi);
        _item.setKidemSirasi(_tmpKidemSirasi);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Kullanici> GetKullaniciById(int id) {
    final String _sql = "SELECT * FROM Kullanici WHERE KullaniciId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfKullaniciId = _cursor.getColumnIndexOrThrow("KullaniciId");
      final int _cursorIndexOfUnvanId = _cursor.getColumnIndexOrThrow("UnvanId");
      final int _cursorIndexOfKadroId = _cursor.getColumnIndexOrThrow("KadroId");
      final int _cursorIndexOfKullaniciAd = _cursor.getColumnIndexOrThrow("KullaniciAd");
      final int _cursorIndexOfSifre = _cursor.getColumnIndexOrThrow("Sifre");
      final int _cursorIndexOfAd = _cursor.getColumnIndexOrThrow("Ad");
      final int _cursorIndexOfSoyad = _cursor.getColumnIndexOrThrow("Soyad");
      final int _cursorIndexOfMailAdres = _cursor.getColumnIndexOrThrow("MailAdres");
      final int _cursorIndexOfKidemSirasi = _cursor.getColumnIndexOrThrow("KidemSirasi");
      final List<Kullanici> _result = new ArrayList<Kullanici>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final Kullanici _item;
        _item = new Kullanici();
        final int _tmpKullaniciId;
        _tmpKullaniciId = (int) _cursor.getInt(_cursorIndexOfKullaniciId);
        _item.setKullaniciId(_tmpKullaniciId);
        final int _tmpUnvanId;
        _tmpUnvanId = (int) _cursor.getInt(_cursorIndexOfUnvanId);
        _item.setUnvanId(_tmpUnvanId);
        final int _tmpKadroId;
        _tmpKadroId = (int) _cursor.getInt(_cursorIndexOfKadroId);
        _item.setKadroId(_tmpKadroId);
        final String _tmpKullaniciAd;
        _tmpKullaniciAd = _cursor.getString(_cursorIndexOfKullaniciAd);
        _item.setKullaniciAd(_tmpKullaniciAd);
        final String _tmpSifre;
        _tmpSifre = _cursor.getString(_cursorIndexOfSifre);
        _item.setSifre(_tmpSifre);
        final String _tmpAd;
        _tmpAd = _cursor.getString(_cursorIndexOfAd);
        _item.setAd(_tmpAd);
        final String _tmpSoyad;
        _tmpSoyad = _cursor.getString(_cursorIndexOfSoyad);
        _item.setSoyad(_tmpSoyad);
        final String _tmpMailAdres;
        _tmpMailAdres = _cursor.getString(_cursorIndexOfMailAdres);
        _item.setMailAdres(_tmpMailAdres);
        final int _tmpKidemSirasi;
        _tmpKidemSirasi = (int) _cursor.getInt(_cursorIndexOfKidemSirasi);
        _item.setKidemSirasi(_tmpKidemSirasi);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
