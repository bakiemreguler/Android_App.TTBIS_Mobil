package com.ttbis.ttbis_mobil_uygulama.Dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodKategori;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class KodAlanlariDao_Impl implements KodAlanlariDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfKodAlanlari;

  private final EntityInsertionAdapter __insertionAdapterOfKodKategori;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllKodAlanlari;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllKodKategori;

  public KodAlanlariDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfKodAlanlari = new EntityInsertionAdapter<KodAlanlari>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `KodAlanlari`(`KodAlanlariId`,`KodAlanlariParentId`,`KodKategoriId`,`KodAlanlariAd`,`EkKod`,`KodAlanlariOrderBy`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, KodAlanlari value) {
        stmt.bindLong(1, value.getKodAlanlariId());
        stmt.bindLong(2, value.getKodAlanlariParentId());
        stmt.bindLong(3, value.getKodKategoriId());
        if (value.getKodAlanlariAd() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getKodAlanlariAd());
        }
        if (value.getEkKod() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getEkKod());
        }
        stmt.bindLong(6, value.getKodAlanlariOrderBy());
      }
    };
    this.__insertionAdapterOfKodKategori = new EntityInsertionAdapter<KodKategori>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `KodKategori`(`KodKategoriId`,`KodKategoriAd`,`KodKategoriAciklama`) VALUES (?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, KodKategori value) {
        stmt.bindLong(1, value.getKodKategoriId());
        if (value.getKodKategoriAd() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getKodKategoriAd());
        }
        if (value.getKodKategoriAciklama() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getKodKategoriAciklama());
        }
      }
    };
    this.__preparedStmtOfDeleteAllKodAlanlari = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM KodAlanlari";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllKodKategori = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM KodKategori";
        return _query;
      }
    };
  }

  @Override
  public void InsertKodAlanlari(KodAlanlari data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfKodAlanlari.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertKodAlanlari(List<KodAlanlari> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfKodAlanlari.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertKodKategori(KodKategori data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfKodKategori.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertKodKategori(List<KodKategori> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfKodKategori.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void DeleteAllKodAlanlari() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllKodAlanlari.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllKodAlanlari.release(_stmt);
    }
  }

  @Override
  public void DeleteAllKodKategori() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllKodKategori.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllKodKategori.release(_stmt);
    }
  }

  @Override
  public List<KodAlanlari> GetAllKodAlanlari() {
    final String _sql = "SELECT * FROM KodAlanlari ORDER BY KodAlanlariId";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfKodAlanlariId = _cursor.getColumnIndexOrThrow("KodAlanlariId");
      final int _cursorIndexOfKodAlanlariParentId = _cursor.getColumnIndexOrThrow("KodAlanlariParentId");
      final int _cursorIndexOfKodKategoriId = _cursor.getColumnIndexOrThrow("KodKategoriId");
      final int _cursorIndexOfKodAlanlariAd = _cursor.getColumnIndexOrThrow("KodAlanlariAd");
      final int _cursorIndexOfEkKod = _cursor.getColumnIndexOrThrow("EkKod");
      final int _cursorIndexOfKodAlanlariOrderBy = _cursor.getColumnIndexOrThrow("KodAlanlariOrderBy");
      final List<KodAlanlari> _result = new ArrayList<KodAlanlari>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final KodAlanlari _item;
        _item = new KodAlanlari();
        final int _tmpKodAlanlariId;
        _tmpKodAlanlariId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariId);
        _item.setKodAlanlariId(_tmpKodAlanlariId);
        final int _tmpKodAlanlariParentId;
        _tmpKodAlanlariParentId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariParentId);
        _item.setKodAlanlariParentId(_tmpKodAlanlariParentId);
        final int _tmpKodKategoriId;
        _tmpKodKategoriId = (int) _cursor.getInt(_cursorIndexOfKodKategoriId);
        _item.setKodKategoriId(_tmpKodKategoriId);
        final String _tmpKodAlanlariAd;
        _tmpKodAlanlariAd = _cursor.getString(_cursorIndexOfKodAlanlariAd);
        _item.setKodAlanlariAd(_tmpKodAlanlariAd);
        final String _tmpEkKod;
        _tmpEkKod = _cursor.getString(_cursorIndexOfEkKod);
        _item.setEkKod(_tmpEkKod);
        final int _tmpKodAlanlariOrderBy;
        _tmpKodAlanlariOrderBy = (int) _cursor.getInt(_cursorIndexOfKodAlanlariOrderBy);
        _item.setKodAlanlariOrderBy(_tmpKodAlanlariOrderBy);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public KodAlanlari GetKodAlanlariByKodAlanlariId(int id) {
    final String _sql = "SELECT * FROM KodAlanlari WHERE KodAlanlariId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfKodAlanlariId = _cursor.getColumnIndexOrThrow("KodAlanlariId");
      final int _cursorIndexOfKodAlanlariParentId = _cursor.getColumnIndexOrThrow("KodAlanlariParentId");
      final int _cursorIndexOfKodKategoriId = _cursor.getColumnIndexOrThrow("KodKategoriId");
      final int _cursorIndexOfKodAlanlariAd = _cursor.getColumnIndexOrThrow("KodAlanlariAd");
      final int _cursorIndexOfEkKod = _cursor.getColumnIndexOrThrow("EkKod");
      final int _cursorIndexOfKodAlanlariOrderBy = _cursor.getColumnIndexOrThrow("KodAlanlariOrderBy");
      final KodAlanlari _result;
      if(_cursor.moveToFirst()) {
        _result = new KodAlanlari();
        final int _tmpKodAlanlariId;
        _tmpKodAlanlariId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariId);
        _result.setKodAlanlariId(_tmpKodAlanlariId);
        final int _tmpKodAlanlariParentId;
        _tmpKodAlanlariParentId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariParentId);
        _result.setKodAlanlariParentId(_tmpKodAlanlariParentId);
        final int _tmpKodKategoriId;
        _tmpKodKategoriId = (int) _cursor.getInt(_cursorIndexOfKodKategoriId);
        _result.setKodKategoriId(_tmpKodKategoriId);
        final String _tmpKodAlanlariAd;
        _tmpKodAlanlariAd = _cursor.getString(_cursorIndexOfKodAlanlariAd);
        _result.setKodAlanlariAd(_tmpKodAlanlariAd);
        final String _tmpEkKod;
        _tmpEkKod = _cursor.getString(_cursorIndexOfEkKod);
        _result.setEkKod(_tmpEkKod);
        final int _tmpKodAlanlariOrderBy;
        _tmpKodAlanlariOrderBy = (int) _cursor.getInt(_cursorIndexOfKodAlanlariOrderBy);
        _result.setKodAlanlariOrderBy(_tmpKodAlanlariOrderBy);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<KodAlanlari> GetKodAlanlariByKodKategoriId(int kodKategoriId) {
    final String _sql = "SELECT * FROM KodAlanlari WHERE KodKategoriId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, kodKategoriId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfKodAlanlariId = _cursor.getColumnIndexOrThrow("KodAlanlariId");
      final int _cursorIndexOfKodAlanlariParentId = _cursor.getColumnIndexOrThrow("KodAlanlariParentId");
      final int _cursorIndexOfKodKategoriId = _cursor.getColumnIndexOrThrow("KodKategoriId");
      final int _cursorIndexOfKodAlanlariAd = _cursor.getColumnIndexOrThrow("KodAlanlariAd");
      final int _cursorIndexOfEkKod = _cursor.getColumnIndexOrThrow("EkKod");
      final int _cursorIndexOfKodAlanlariOrderBy = _cursor.getColumnIndexOrThrow("KodAlanlariOrderBy");
      final List<KodAlanlari> _result = new ArrayList<KodAlanlari>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final KodAlanlari _item;
        _item = new KodAlanlari();
        final int _tmpKodAlanlariId;
        _tmpKodAlanlariId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariId);
        _item.setKodAlanlariId(_tmpKodAlanlariId);
        final int _tmpKodAlanlariParentId;
        _tmpKodAlanlariParentId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariParentId);
        _item.setKodAlanlariParentId(_tmpKodAlanlariParentId);
        final int _tmpKodKategoriId;
        _tmpKodKategoriId = (int) _cursor.getInt(_cursorIndexOfKodKategoriId);
        _item.setKodKategoriId(_tmpKodKategoriId);
        final String _tmpKodAlanlariAd;
        _tmpKodAlanlariAd = _cursor.getString(_cursorIndexOfKodAlanlariAd);
        _item.setKodAlanlariAd(_tmpKodAlanlariAd);
        final String _tmpEkKod;
        _tmpEkKod = _cursor.getString(_cursorIndexOfEkKod);
        _item.setEkKod(_tmpEkKod);
        final int _tmpKodAlanlariOrderBy;
        _tmpKodAlanlariOrderBy = (int) _cursor.getInt(_cursorIndexOfKodAlanlariOrderBy);
        _item.setKodAlanlariOrderBy(_tmpKodAlanlariOrderBy);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<KodAlanlari> GetKodAlanlariByParentId(int parentId) {
    final String _sql = "SELECT * FROM KodAlanlari WHERE KodAlanlariParentId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, parentId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfKodAlanlariId = _cursor.getColumnIndexOrThrow("KodAlanlariId");
      final int _cursorIndexOfKodAlanlariParentId = _cursor.getColumnIndexOrThrow("KodAlanlariParentId");
      final int _cursorIndexOfKodKategoriId = _cursor.getColumnIndexOrThrow("KodKategoriId");
      final int _cursorIndexOfKodAlanlariAd = _cursor.getColumnIndexOrThrow("KodAlanlariAd");
      final int _cursorIndexOfEkKod = _cursor.getColumnIndexOrThrow("EkKod");
      final int _cursorIndexOfKodAlanlariOrderBy = _cursor.getColumnIndexOrThrow("KodAlanlariOrderBy");
      final List<KodAlanlari> _result = new ArrayList<KodAlanlari>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final KodAlanlari _item;
        _item = new KodAlanlari();
        final int _tmpKodAlanlariId;
        _tmpKodAlanlariId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariId);
        _item.setKodAlanlariId(_tmpKodAlanlariId);
        final int _tmpKodAlanlariParentId;
        _tmpKodAlanlariParentId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariParentId);
        _item.setKodAlanlariParentId(_tmpKodAlanlariParentId);
        final int _tmpKodKategoriId;
        _tmpKodKategoriId = (int) _cursor.getInt(_cursorIndexOfKodKategoriId);
        _item.setKodKategoriId(_tmpKodKategoriId);
        final String _tmpKodAlanlariAd;
        _tmpKodAlanlariAd = _cursor.getString(_cursorIndexOfKodAlanlariAd);
        _item.setKodAlanlariAd(_tmpKodAlanlariAd);
        final String _tmpEkKod;
        _tmpEkKod = _cursor.getString(_cursorIndexOfEkKod);
        _item.setEkKod(_tmpEkKod);
        final int _tmpKodAlanlariOrderBy;
        _tmpKodAlanlariOrderBy = (int) _cursor.getInt(_cursorIndexOfKodAlanlariOrderBy);
        _item.setKodAlanlariOrderBy(_tmpKodAlanlariOrderBy);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<KodAlanlari> GetKodAlanlariByKategoriAndParentId(int kodKategoriId, int parentId) {
    final String _sql = "SELECT * FROM KodAlanlari WHERE KodKategoriId = ? AND KodAlanlariParentId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, kodKategoriId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, parentId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfKodAlanlariId = _cursor.getColumnIndexOrThrow("KodAlanlariId");
      final int _cursorIndexOfKodAlanlariParentId = _cursor.getColumnIndexOrThrow("KodAlanlariParentId");
      final int _cursorIndexOfKodKategoriId = _cursor.getColumnIndexOrThrow("KodKategoriId");
      final int _cursorIndexOfKodAlanlariAd = _cursor.getColumnIndexOrThrow("KodAlanlariAd");
      final int _cursorIndexOfEkKod = _cursor.getColumnIndexOrThrow("EkKod");
      final int _cursorIndexOfKodAlanlariOrderBy = _cursor.getColumnIndexOrThrow("KodAlanlariOrderBy");
      final List<KodAlanlari> _result = new ArrayList<KodAlanlari>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final KodAlanlari _item;
        _item = new KodAlanlari();
        final int _tmpKodAlanlariId;
        _tmpKodAlanlariId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariId);
        _item.setKodAlanlariId(_tmpKodAlanlariId);
        final int _tmpKodAlanlariParentId;
        _tmpKodAlanlariParentId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariParentId);
        _item.setKodAlanlariParentId(_tmpKodAlanlariParentId);
        final int _tmpKodKategoriId;
        _tmpKodKategoriId = (int) _cursor.getInt(_cursorIndexOfKodKategoriId);
        _item.setKodKategoriId(_tmpKodKategoriId);
        final String _tmpKodAlanlariAd;
        _tmpKodAlanlariAd = _cursor.getString(_cursorIndexOfKodAlanlariAd);
        _item.setKodAlanlariAd(_tmpKodAlanlariAd);
        final String _tmpEkKod;
        _tmpEkKod = _cursor.getString(_cursorIndexOfEkKod);
        _item.setEkKod(_tmpEkKod);
        final int _tmpKodAlanlariOrderBy;
        _tmpKodAlanlariOrderBy = (int) _cursor.getInt(_cursorIndexOfKodAlanlariOrderBy);
        _item.setKodAlanlariOrderBy(_tmpKodAlanlariOrderBy);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<KodAlanlari> GetKodAlanlariByKategoriAndEkKod(int kodKategoriId, String ekKod) {
    final String _sql = "SELECT * FROM KodAlanlari WHERE KodKategoriId = ? AND EkKod = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, kodKategoriId);
    _argIndex = 2;
    if (ekKod == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, ekKod);
    }
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfKodAlanlariId = _cursor.getColumnIndexOrThrow("KodAlanlariId");
      final int _cursorIndexOfKodAlanlariParentId = _cursor.getColumnIndexOrThrow("KodAlanlariParentId");
      final int _cursorIndexOfKodKategoriId = _cursor.getColumnIndexOrThrow("KodKategoriId");
      final int _cursorIndexOfKodAlanlariAd = _cursor.getColumnIndexOrThrow("KodAlanlariAd");
      final int _cursorIndexOfEkKod = _cursor.getColumnIndexOrThrow("EkKod");
      final int _cursorIndexOfKodAlanlariOrderBy = _cursor.getColumnIndexOrThrow("KodAlanlariOrderBy");
      final List<KodAlanlari> _result = new ArrayList<KodAlanlari>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final KodAlanlari _item;
        _item = new KodAlanlari();
        final int _tmpKodAlanlariId;
        _tmpKodAlanlariId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariId);
        _item.setKodAlanlariId(_tmpKodAlanlariId);
        final int _tmpKodAlanlariParentId;
        _tmpKodAlanlariParentId = (int) _cursor.getInt(_cursorIndexOfKodAlanlariParentId);
        _item.setKodAlanlariParentId(_tmpKodAlanlariParentId);
        final int _tmpKodKategoriId;
        _tmpKodKategoriId = (int) _cursor.getInt(_cursorIndexOfKodKategoriId);
        _item.setKodKategoriId(_tmpKodKategoriId);
        final String _tmpKodAlanlariAd;
        _tmpKodAlanlariAd = _cursor.getString(_cursorIndexOfKodAlanlariAd);
        _item.setKodAlanlariAd(_tmpKodAlanlariAd);
        final String _tmpEkKod;
        _tmpEkKod = _cursor.getString(_cursorIndexOfEkKod);
        _item.setEkKod(_tmpEkKod);
        final int _tmpKodAlanlariOrderBy;
        _tmpKodAlanlariOrderBy = (int) _cursor.getInt(_cursorIndexOfKodAlanlariOrderBy);
        _item.setKodAlanlariOrderBy(_tmpKodAlanlariOrderBy);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<KodKategori> GetAllKodKategori() {
    final String _sql = "SELECT * FROM KodKategori ORDER BY KodKategoriId";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfKodKategoriId = _cursor.getColumnIndexOrThrow("KodKategoriId");
      final int _cursorIndexOfKodKategoriAd = _cursor.getColumnIndexOrThrow("KodKategoriAd");
      final int _cursorIndexOfKodKategoriAciklama = _cursor.getColumnIndexOrThrow("KodKategoriAciklama");
      final List<KodKategori> _result = new ArrayList<KodKategori>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final KodKategori _item;
        _item = new KodKategori();
        final int _tmpKodKategoriId;
        _tmpKodKategoriId = (int) _cursor.getInt(_cursorIndexOfKodKategoriId);
        _item.setKodKategoriId(_tmpKodKategoriId);
        final String _tmpKodKategoriAd;
        _tmpKodKategoriAd = _cursor.getString(_cursorIndexOfKodKategoriAd);
        _item.setKodKategoriAd(_tmpKodKategoriAd);
        final String _tmpKodKategoriAciklama;
        _tmpKodKategoriAciklama = _cursor.getString(_cursorIndexOfKodKategoriAciklama);
        _item.setKodKategoriAciklama(_tmpKodKategoriAciklama);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
