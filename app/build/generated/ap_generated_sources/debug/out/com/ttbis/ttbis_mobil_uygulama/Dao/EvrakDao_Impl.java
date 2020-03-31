package com.ttbis.ttbis_mobil_uygulama.Dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ttbis.ttbis_mobil_uygulama.Dto.EvrakDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Evrak;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class EvrakDao_Impl implements EvrakDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfEvrak;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllEvrak;

  public EvrakDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfEvrak = new EntityInsertionAdapter<Evrak>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `Evrak`(`EvrakId`,`TesisId`,`EvrakTipiId`,`DosyaYolu`,`EvrakTarihi`,`EvrakSayi`,`Boyut`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Evrak value) {
        stmt.bindLong(1, value.getEvrakId());
        stmt.bindLong(2, value.getTesisId());
        stmt.bindLong(3, value.getEvrakTipiId());
        if (value.getDosyaYolu() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getDosyaYolu());
        }
        if (value.getEvrakTarihi() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getEvrakTarihi());
        }
        if (value.getEvrakSayi() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEvrakSayi());
        }
        stmt.bindLong(7, value.getBoyut());
      }
    };
    this.__preparedStmtOfDeleteAllEvrak = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM Evrak";
        return _query;
      }
    };
  }

  @Override
  public void InsertEvrak(List<Evrak> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfEvrak.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void DeleteAllEvrak() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllEvrak.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllEvrak.release(_stmt);
    }
  }

  @Override
  public List<EvrakDTO> GetEvrakListesiByTesisId(int tesisId) {
    final String _sql = "SELECT e.EvrakId as EvrakId, k.KodAlanlariAd as EvrakTipi, t.TesisAdi as TesisAdi, e.EvrakSayi as Sayi, e.EvrakTarihi as Tarih, e.DosyaYolu as DosyaYolu, e.Boyut as Boyut, 0 as checked FROM Evrak e JOIN KodAlanlari k ON e.EvrakTipiId = k.KodAlanlariId JOIN Tesis t ON e.TesisId = t.TesisId WHERE t.TesisId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tesisId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfEvrakId = _cursor.getColumnIndexOrThrow("EvrakId");
      final int _cursorIndexOfEvrakTipi = _cursor.getColumnIndexOrThrow("EvrakTipi");
      final int _cursorIndexOfTesisAdi = _cursor.getColumnIndexOrThrow("TesisAdi");
      final int _cursorIndexOfSayi = _cursor.getColumnIndexOrThrow("Sayi");
      final int _cursorIndexOfTarih = _cursor.getColumnIndexOrThrow("Tarih");
      final int _cursorIndexOfDosyaYolu = _cursor.getColumnIndexOrThrow("DosyaYolu");
      final int _cursorIndexOfBoyut = _cursor.getColumnIndexOrThrow("Boyut");
      final int _cursorIndexOfChecked = _cursor.getColumnIndexOrThrow("checked");
      final List<EvrakDTO> _result = new ArrayList<EvrakDTO>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final EvrakDTO _item;
        _item = new EvrakDTO();
        _item.EvrakId = (int) _cursor.getInt(_cursorIndexOfEvrakId);
        _item.EvrakTipi = _cursor.getString(_cursorIndexOfEvrakTipi);
        _item.TesisAdi = _cursor.getString(_cursorIndexOfTesisAdi);
        _item.Sayi = _cursor.getString(_cursorIndexOfSayi);
        _item.Tarih = _cursor.getString(_cursorIndexOfTarih);
        _item.DosyaYolu = _cursor.getString(_cursorIndexOfDosyaYolu);
        _item.Boyut = (int) _cursor.getInt(_cursorIndexOfBoyut);
        final boolean _tmpChecked;
        final int _tmp;
        _tmp = (int) _cursor.getInt(_cursorIndexOfChecked);
        _tmpChecked = _tmp != 0;
        _item.setChecked(_tmpChecked);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
