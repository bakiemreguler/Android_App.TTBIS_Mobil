package com.ttbis.ttbis_mobil_uygulama.Dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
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
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public final class TesisDao_Impl implements TesisDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter __insertionAdapterOfTesis;

  private final EntityInsertionAdapter __insertionAdapterOfTesisBelgeSahibi;

  private final EntityInsertionAdapter __insertionAdapterOfTesisOzellik;

  private final EntityInsertionAdapter __insertionAdapterOfTesisKapasite;

  private final EntityInsertionAdapter __insertionAdapterOfTesisMalSahibi;

  private final EntityInsertionAdapter __insertionAdapterOfTesisEkOzellik;

  private final EntityInsertionAdapter __insertionAdapterOfTesisRuhsatBilgileri;

  private final EntityInsertionAdapter __insertionAdapterOfTesisAltIsletici;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfTesisOzellik;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfTesisRuhsatBilgileri;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfTesisMalSahibi;

  private final EntityDeletionOrUpdateAdapter __deletionAdapterOfTesisBelgeSahibi;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllTesis;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllTesisBelgeSahibi;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllTesisOzellik;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllTesisKapasite;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllTesisMalSahibi;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllTesisRuhsatBilgileri;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllTesisAltIsletici;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllTesisEkOzellik;

  public TesisDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTesis = new EntityInsertionAdapter<Tesis>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `Tesis`(`TesisId`,`BelgeNo`,`BelgeTarihi`,`TesisTipId`,`BelgeDurumId`,`DosyaTurId`,`TesisAdi`,`TesisIsletmeci`,`TesisIsletmeciTcVkn`,`SureYil`,`IlKodu`,`IlAdi`,`IlceKodu`,`IlceAdi`,`Adres`,`Enlem`,`Boylam`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Tesis value) {
        stmt.bindLong(1, value.getTesisId());
        if (value.getBelgeNo() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getBelgeNo());
        }
        if (value.getBelgeTarihi() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getBelgeTarihi());
        }
        stmt.bindLong(4, value.getTesisTipId());
        stmt.bindLong(5, value.getBelgeDurumId());
        stmt.bindLong(6, value.getDosyaTurId());
        if (value.getTesisAdi() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getTesisAdi());
        }
        if (value.getTesisIsletmeci() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getTesisIsletmeci());
        }
        if (value.getTesisIsletmeciTcVkn() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getTesisIsletmeciTcVkn());
        }
        stmt.bindLong(10, value.getSureYil());
        if (value.getIlKodu() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getIlKodu());
        }
        if (value.getIlAdi() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getIlAdi());
        }
        if (value.getIlceKodu() == null) {
          stmt.bindNull(13);
        } else {
          stmt.bindString(13, value.getIlceKodu());
        }
        if (value.getIlceAdi() == null) {
          stmt.bindNull(14);
        } else {
          stmt.bindString(14, value.getIlceAdi());
        }
        if (value.getAdres() == null) {
          stmt.bindNull(15);
        } else {
          stmt.bindString(15, value.getAdres());
        }
        if (value.getEnlem() == null) {
          stmt.bindNull(16);
        } else {
          stmt.bindString(16, value.getEnlem());
        }
        if (value.getBoylam() == null) {
          stmt.bindNull(17);
        } else {
          stmt.bindString(17, value.getBoylam());
        }
      }
    };
    this.__insertionAdapterOfTesisBelgeSahibi = new EntityInsertionAdapter<TesisBelgeSahibi>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `TesisBelgeSahibi`(`TesisBelgeSahibiId`,`TesisId`,`BelgeSahibiAdi`,`BelgeSahibiTc`,`BelgeSahibiVkn`,`VergiDairesi`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisBelgeSahibi value) {
        stmt.bindLong(1, value.getTesisBelgeSahibiId());
        stmt.bindLong(2, value.getTesisId());
        if (value.getBelgeSahibiAdi() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getBelgeSahibiAdi());
        }
        if (value.getBelgeSahibiTc() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getBelgeSahibiTc());
        }
        if (value.getBelgeSahibiVkn() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getBelgeSahibiVkn());
        }
        if (value.getVergiDairesi() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getVergiDairesi());
        }
      }
    };
    this.__insertionAdapterOfTesisOzellik = new EntityInsertionAdapter<TesisOzellik>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `TesisOzellik`(`TesisOzellikId`,`TesisId`,`TurId`,`AltTurId`,`SinifId`) VALUES (?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisOzellik value) {
        stmt.bindLong(1, value.getTesisOzellikId());
        stmt.bindLong(2, value.getTesisId());
        stmt.bindLong(3, value.getTurId());
        stmt.bindLong(4, value.getAltTurId());
        stmt.bindLong(5, value.getSinifId());
      }
    };
    this.__insertionAdapterOfTesisKapasite = new EntityInsertionAdapter<TesisKapasite>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `TesisKapasite`(`TesisKapasiteId`,`TesisId`,`TesisOzellikId`,`KapasiteTurId`,`KapasiteBirimId`,`Deger1`,`Birim1`,`Deger2`,`Birim2`,`Deger3`,`Birim3`,`KismiDurumId`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisKapasite value) {
        stmt.bindLong(1, value.getTesisKapasiteId());
        stmt.bindLong(2, value.getTesisId());
        stmt.bindLong(3, value.getTesisOzellikId());
        stmt.bindLong(4, value.getKapasiteTurId());
        stmt.bindLong(5, value.getKapasiteBirimId());
        stmt.bindLong(6, value.getDeger1());
        stmt.bindLong(7, value.getBirim1());
        stmt.bindLong(8, value.getDeger2());
        stmt.bindLong(9, value.getBirim2());
        stmt.bindLong(10, value.getDeger3());
        stmt.bindLong(11, value.getBirim3());
        stmt.bindLong(12, value.getKismiDurumId());
      }
    };
    this.__insertionAdapterOfTesisMalSahibi = new EntityInsertionAdapter<TesisMalSahibi>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `TesisMalSahibi`(`TesisMalSahibiId`,`TesisId`,`MalSahibiAdi`) VALUES (?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisMalSahibi value) {
        stmt.bindLong(1, value.getTesisMalSahibiId());
        stmt.bindLong(2, value.getTesisId());
        if (value.getMalSahibiAdi() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMalSahibiAdi());
        }
      }
    };
    this.__insertionAdapterOfTesisEkOzellik = new EntityInsertionAdapter<TesisEkOzellik>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `TesisEkOzellik`(`TesisEkOzellikId`,`TesisId`,`TesisOzellikId`,`EkOzellikKodAlanlariId`) VALUES (?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisEkOzellik value) {
        stmt.bindLong(1, value.getTesisEkOzellikId());
        stmt.bindLong(2, value.getTesisId());
        stmt.bindLong(3, value.getTesisOzellikId());
        stmt.bindLong(4, value.getEkOzellikKodAlanlariId());
      }
    };
    this.__insertionAdapterOfTesisRuhsatBilgileri = new EntityInsertionAdapter<TesisRuhsatBilgileri>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `TesisRuhsatBilgileri`(`TesisRuhsatBilgileriId`,`TesisId`,`Ada`,`Pafta`,`Parsel`) VALUES (?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisRuhsatBilgileri value) {
        stmt.bindLong(1, value.getTesisRuhsatBilgileriId());
        stmt.bindLong(2, value.getTesisId());
        if (value.getAda() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getAda());
        }
        if (value.getPafta() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getPafta());
        }
        if (value.getParsel() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getParsel());
        }
      }
    };
    this.__insertionAdapterOfTesisAltIsletici = new EntityInsertionAdapter<TesisAltIsletici>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `TesisAltIsletici`(`TesisAltIsleticiId`,`TesisId`,`KapasiteBirimId`,`Unite`,`Unvan`,`SerhEdilsinMi`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisAltIsletici value) {
        stmt.bindLong(1, value.getTesisAltIsleticiId());
        stmt.bindLong(2, value.getTesisId());
        stmt.bindLong(3, value.getKapasiteBirimId());
        if (value.getUnite() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getUnite());
        }
        if (value.getUnvan() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getUnvan());
        }
        final int _tmp;
        _tmp = value.isSerhEdilsinMi() ? 1 : 0;
        stmt.bindLong(6, _tmp);
      }
    };
    this.__deletionAdapterOfTesisOzellik = new EntityDeletionOrUpdateAdapter<TesisOzellik>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `TesisOzellik` WHERE `TesisOzellikId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisOzellik value) {
        stmt.bindLong(1, value.getTesisOzellikId());
      }
    };
    this.__deletionAdapterOfTesisRuhsatBilgileri = new EntityDeletionOrUpdateAdapter<TesisRuhsatBilgileri>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `TesisRuhsatBilgileri` WHERE `TesisRuhsatBilgileriId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisRuhsatBilgileri value) {
        stmt.bindLong(1, value.getTesisRuhsatBilgileriId());
      }
    };
    this.__deletionAdapterOfTesisMalSahibi = new EntityDeletionOrUpdateAdapter<TesisMalSahibi>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `TesisMalSahibi` WHERE `TesisMalSahibiId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisMalSahibi value) {
        stmt.bindLong(1, value.getTesisMalSahibiId());
      }
    };
    this.__deletionAdapterOfTesisBelgeSahibi = new EntityDeletionOrUpdateAdapter<TesisBelgeSahibi>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `TesisBelgeSahibi` WHERE `TesisBelgeSahibiId` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TesisBelgeSahibi value) {
        stmt.bindLong(1, value.getTesisBelgeSahibiId());
      }
    };
    this.__preparedStmtOfDeleteAllTesis = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM Tesis";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllTesisBelgeSahibi = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM TesisBelgeSahibi";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllTesisOzellik = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM TesisOzellik";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllTesisKapasite = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM TesisKapasite";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllTesisMalSahibi = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM TesisMalSahibi";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllTesisRuhsatBilgileri = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM TesisRuhsatBilgileri";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllTesisAltIsletici = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM TesisAltIsletici";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllTesisEkOzellik = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM TesisEkOzellik";
        return _query;
      }
    };
  }

  @Override
  public void InsertTesis(Tesis data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesis.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisBelgeSahibi(List<TesisBelgeSahibi> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisBelgeSahibi.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisOzellik(List<TesisOzellik> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisOzellik.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisKapasite(List<TesisKapasite> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisKapasite.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisMalSahibi(List<TesisMalSahibi> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisMalSahibi.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisEkOzellik(List<TesisEkOzellik> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisEkOzellik.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisRuhsatBilgileri(List<TesisRuhsatBilgileri> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisRuhsatBilgileri.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisAltIsletici(List<TesisAltIsletici> data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisAltIsletici.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisOzellik(TesisOzellik data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisOzellik.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisRuhsatBilgileri(TesisRuhsatBilgileri data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisRuhsatBilgileri.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisMalSahibi(TesisMalSahibi data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisMalSahibi.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void InsertTesisBelgeSahibi(TesisBelgeSahibi data) {
    __db.beginTransaction();
    try {
      __insertionAdapterOfTesisBelgeSahibi.insert(data);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void DeleteTesisOzellik(TesisOzellik tesisOzellik) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfTesisOzellik.handle(tesisOzellik);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void DeleteTesisRuhsatBilgileri(TesisRuhsatBilgileri ruhsatBilgileri) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfTesisRuhsatBilgileri.handle(ruhsatBilgileri);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void DeleteTesisMalSahibi(TesisMalSahibi malSahibi) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfTesisMalSahibi.handle(malSahibi);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void DeleteTesisBelgeSahibi(TesisBelgeSahibi belgeSahibi) {
    __db.beginTransaction();
    try {
      __deletionAdapterOfTesisBelgeSahibi.handle(belgeSahibi);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void DeleteAllTesis() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllTesis.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllTesis.release(_stmt);
    }
  }

  @Override
  public void DeleteAllTesisBelgeSahibi() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllTesisBelgeSahibi.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllTesisBelgeSahibi.release(_stmt);
    }
  }

  @Override
  public void DeleteAllTesisOzellik() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllTesisOzellik.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllTesisOzellik.release(_stmt);
    }
  }

  @Override
  public void DeleteAllTesisKapasite() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllTesisKapasite.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllTesisKapasite.release(_stmt);
    }
  }

  @Override
  public void DeleteAllTesisMalSahibi() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllTesisMalSahibi.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllTesisMalSahibi.release(_stmt);
    }
  }

  @Override
  public void DeleteAllTesisRuhsatBilgileri() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllTesisRuhsatBilgileri.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllTesisRuhsatBilgileri.release(_stmt);
    }
  }

  @Override
  public void DeleteAllTesisAltIsletici() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllTesisAltIsletici.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllTesisAltIsletici.release(_stmt);
    }
  }

  @Override
  public void DeleteAllTesisEkOzellik() {
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllTesisEkOzellik.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllTesisEkOzellik.release(_stmt);
    }
  }

  @Override
  public Tesis SelectTesisBilgisi(int tesisId) {
    final String _sql = "SELECT * FROM Tesis WHERE TesisId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tesisId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfTesisId = _cursor.getColumnIndexOrThrow("TesisId");
      final int _cursorIndexOfBelgeNo = _cursor.getColumnIndexOrThrow("BelgeNo");
      final int _cursorIndexOfBelgeTarihi = _cursor.getColumnIndexOrThrow("BelgeTarihi");
      final int _cursorIndexOfTesisTipId = _cursor.getColumnIndexOrThrow("TesisTipId");
      final int _cursorIndexOfBelgeDurumId = _cursor.getColumnIndexOrThrow("BelgeDurumId");
      final int _cursorIndexOfDosyaTurId = _cursor.getColumnIndexOrThrow("DosyaTurId");
      final int _cursorIndexOfTesisAdi = _cursor.getColumnIndexOrThrow("TesisAdi");
      final int _cursorIndexOfTesisIsletmeci = _cursor.getColumnIndexOrThrow("TesisIsletmeci");
      final int _cursorIndexOfTesisIsletmeciTcVkn = _cursor.getColumnIndexOrThrow("TesisIsletmeciTcVkn");
      final int _cursorIndexOfSureYil = _cursor.getColumnIndexOrThrow("SureYil");
      final int _cursorIndexOfIlKodu = _cursor.getColumnIndexOrThrow("IlKodu");
      final int _cursorIndexOfIlAdi = _cursor.getColumnIndexOrThrow("IlAdi");
      final int _cursorIndexOfIlceKodu = _cursor.getColumnIndexOrThrow("IlceKodu");
      final int _cursorIndexOfIlceAdi = _cursor.getColumnIndexOrThrow("IlceAdi");
      final int _cursorIndexOfAdres = _cursor.getColumnIndexOrThrow("Adres");
      final int _cursorIndexOfEnlem = _cursor.getColumnIndexOrThrow("Enlem");
      final int _cursorIndexOfBoylam = _cursor.getColumnIndexOrThrow("Boylam");
      final Tesis _result;
      if(_cursor.moveToFirst()) {
        _result = new Tesis();
        final int _tmpTesisId;
        _tmpTesisId = (int) _cursor.getInt(_cursorIndexOfTesisId);
        _result.setTesisId(_tmpTesisId);
        final String _tmpBelgeNo;
        _tmpBelgeNo = _cursor.getString(_cursorIndexOfBelgeNo);
        _result.setBelgeNo(_tmpBelgeNo);
        final String _tmpBelgeTarihi;
        _tmpBelgeTarihi = _cursor.getString(_cursorIndexOfBelgeTarihi);
        _result.setBelgeTarihi(_tmpBelgeTarihi);
        final int _tmpTesisTipId;
        _tmpTesisTipId = (int) _cursor.getInt(_cursorIndexOfTesisTipId);
        _result.setTesisTipId(_tmpTesisTipId);
        final int _tmpBelgeDurumId;
        _tmpBelgeDurumId = (int) _cursor.getInt(_cursorIndexOfBelgeDurumId);
        _result.setBelgeDurumId(_tmpBelgeDurumId);
        final int _tmpDosyaTurId;
        _tmpDosyaTurId = (int) _cursor.getInt(_cursorIndexOfDosyaTurId);
        _result.setDosyaTurId(_tmpDosyaTurId);
        final String _tmpTesisAdi;
        _tmpTesisAdi = _cursor.getString(_cursorIndexOfTesisAdi);
        _result.setTesisAdi(_tmpTesisAdi);
        final String _tmpTesisIsletmeci;
        _tmpTesisIsletmeci = _cursor.getString(_cursorIndexOfTesisIsletmeci);
        _result.setTesisIsletmeci(_tmpTesisIsletmeci);
        final String _tmpTesisIsletmeciTcVkn;
        _tmpTesisIsletmeciTcVkn = _cursor.getString(_cursorIndexOfTesisIsletmeciTcVkn);
        _result.setTesisIsletmeciTcVkn(_tmpTesisIsletmeciTcVkn);
        final int _tmpSureYil;
        _tmpSureYil = (int) _cursor.getInt(_cursorIndexOfSureYil);
        _result.setSureYil(_tmpSureYil);
        final String _tmpIlKodu;
        _tmpIlKodu = _cursor.getString(_cursorIndexOfIlKodu);
        _result.setIlKodu(_tmpIlKodu);
        final String _tmpIlAdi;
        _tmpIlAdi = _cursor.getString(_cursorIndexOfIlAdi);
        _result.setIlAdi(_tmpIlAdi);
        final String _tmpIlceKodu;
        _tmpIlceKodu = _cursor.getString(_cursorIndexOfIlceKodu);
        _result.setIlceKodu(_tmpIlceKodu);
        final String _tmpIlceAdi;
        _tmpIlceAdi = _cursor.getString(_cursorIndexOfIlceAdi);
        _result.setIlceAdi(_tmpIlceAdi);
        final String _tmpAdres;
        _tmpAdres = _cursor.getString(_cursorIndexOfAdres);
        _result.setAdres(_tmpAdres);
        final String _tmpEnlem;
        _tmpEnlem = _cursor.getString(_cursorIndexOfEnlem);
        _result.setEnlem(_tmpEnlem);
        final String _tmpBoylam;
        _tmpBoylam = _cursor.getString(_cursorIndexOfBoylam);
        _result.setBoylam(_tmpBoylam);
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
  public List<TesisDTO> SelectTesisDTOListesi() {
    final String _sql = "SELECT t.TesisId as TesisId, t.BelgeNo as BelgeNo, t.TesisAdi as TesisAdi, t.IlAdi as Il, t.IlceAdi as Ilce, t.DosyaTurId as DosyaTurId,k.KodAlanlariAd as DosyaTuru, t.BelgeTarihi as BelgeTarihi FROM Tesis t JOIN KodAlanlari k ON t.DosyaTurId = k.KodAlanlariId";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfTesisId = _cursor.getColumnIndexOrThrow("TesisId");
      final int _cursorIndexOfBelgeNo = _cursor.getColumnIndexOrThrow("BelgeNo");
      final int _cursorIndexOfTesisAdi = _cursor.getColumnIndexOrThrow("TesisAdi");
      final int _cursorIndexOfIl = _cursor.getColumnIndexOrThrow("Il");
      final int _cursorIndexOfIlce = _cursor.getColumnIndexOrThrow("Ilce");
      final int _cursorIndexOfDosyaTurId = _cursor.getColumnIndexOrThrow("DosyaTurId");
      final int _cursorIndexOfDosyaTuru = _cursor.getColumnIndexOrThrow("DosyaTuru");
      final int _cursorIndexOfBelgeTarihi = _cursor.getColumnIndexOrThrow("BelgeTarihi");
      final List<TesisDTO> _result = new ArrayList<TesisDTO>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final TesisDTO _item;
        _item = new TesisDTO();
        _item.TesisId = (int) _cursor.getInt(_cursorIndexOfTesisId);
        _item.BelgeNo = _cursor.getString(_cursorIndexOfBelgeNo);
        _item.TesisAdi = _cursor.getString(_cursorIndexOfTesisAdi);
        _item.Il = _cursor.getString(_cursorIndexOfIl);
        _item.Ilce = _cursor.getString(_cursorIndexOfIlce);
        _item.DosyaTurId = (int) _cursor.getInt(_cursorIndexOfDosyaTurId);
        _item.DosyaTuru = _cursor.getString(_cursorIndexOfDosyaTuru);
        _item.BelgeTarihi = _cursor.getString(_cursorIndexOfBelgeTarihi);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<TesisBelgeSahibi> SelectTesisBelgeSahibi(int tesisId) {
    final String _sql = "SELECT * FROM TesisBelgeSahibi WHERE TesisId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tesisId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfTesisBelgeSahibiId = _cursor.getColumnIndexOrThrow("TesisBelgeSahibiId");
      final int _cursorIndexOfTesisId = _cursor.getColumnIndexOrThrow("TesisId");
      final int _cursorIndexOfBelgeSahibiAdi = _cursor.getColumnIndexOrThrow("BelgeSahibiAdi");
      final int _cursorIndexOfBelgeSahibiTc = _cursor.getColumnIndexOrThrow("BelgeSahibiTc");
      final int _cursorIndexOfBelgeSahibiVkn = _cursor.getColumnIndexOrThrow("BelgeSahibiVkn");
      final int _cursorIndexOfVergiDairesi = _cursor.getColumnIndexOrThrow("VergiDairesi");
      final List<TesisBelgeSahibi> _result = new ArrayList<TesisBelgeSahibi>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final TesisBelgeSahibi _item;
        _item = new TesisBelgeSahibi();
        final int _tmpTesisBelgeSahibiId;
        _tmpTesisBelgeSahibiId = (int) _cursor.getInt(_cursorIndexOfTesisBelgeSahibiId);
        _item.setTesisBelgeSahibiId(_tmpTesisBelgeSahibiId);
        final int _tmpTesisId;
        _tmpTesisId = (int) _cursor.getInt(_cursorIndexOfTesisId);
        _item.setTesisId(_tmpTesisId);
        final String _tmpBelgeSahibiAdi;
        _tmpBelgeSahibiAdi = _cursor.getString(_cursorIndexOfBelgeSahibiAdi);
        _item.setBelgeSahibiAdi(_tmpBelgeSahibiAdi);
        final String _tmpBelgeSahibiTc;
        _tmpBelgeSahibiTc = _cursor.getString(_cursorIndexOfBelgeSahibiTc);
        _item.setBelgeSahibiTc(_tmpBelgeSahibiTc);
        final String _tmpBelgeSahibiVkn;
        _tmpBelgeSahibiVkn = _cursor.getString(_cursorIndexOfBelgeSahibiVkn);
        _item.setBelgeSahibiVkn(_tmpBelgeSahibiVkn);
        final String _tmpVergiDairesi;
        _tmpVergiDairesi = _cursor.getString(_cursorIndexOfVergiDairesi);
        _item.setVergiDairesi(_tmpVergiDairesi);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<TesisOzellik> SelectTesisOzellik(int tesisId) {
    final String _sql = "SELECT * FROM TesisOzellik WHERE TesisId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tesisId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfTesisOzellikId = _cursor.getColumnIndexOrThrow("TesisOzellikId");
      final int _cursorIndexOfTesisId = _cursor.getColumnIndexOrThrow("TesisId");
      final int _cursorIndexOfTurId = _cursor.getColumnIndexOrThrow("TurId");
      final int _cursorIndexOfAltTurId = _cursor.getColumnIndexOrThrow("AltTurId");
      final int _cursorIndexOfSinifId = _cursor.getColumnIndexOrThrow("SinifId");
      final List<TesisOzellik> _result = new ArrayList<TesisOzellik>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final TesisOzellik _item;
        _item = new TesisOzellik();
        final int _tmpTesisOzellikId;
        _tmpTesisOzellikId = (int) _cursor.getInt(_cursorIndexOfTesisOzellikId);
        _item.setTesisOzellikId(_tmpTesisOzellikId);
        final int _tmpTesisId;
        _tmpTesisId = (int) _cursor.getInt(_cursorIndexOfTesisId);
        _item.setTesisId(_tmpTesisId);
        final int _tmpTurId;
        _tmpTurId = (int) _cursor.getInt(_cursorIndexOfTurId);
        _item.setTurId(_tmpTurId);
        final int _tmpAltTurId;
        _tmpAltTurId = (int) _cursor.getInt(_cursorIndexOfAltTurId);
        _item.setAltTurId(_tmpAltTurId);
        final int _tmpSinifId;
        _tmpSinifId = (int) _cursor.getInt(_cursorIndexOfSinifId);
        _item.setSinifId(_tmpSinifId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<TesisKapasite> SelectTesisKapasite(int tesisId) {
    final String _sql = "SELECT * FROM TesisKapasite WHERE TesisId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tesisId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfTesisKapasiteId = _cursor.getColumnIndexOrThrow("TesisKapasiteId");
      final int _cursorIndexOfTesisId = _cursor.getColumnIndexOrThrow("TesisId");
      final int _cursorIndexOfTesisOzellikId = _cursor.getColumnIndexOrThrow("TesisOzellikId");
      final int _cursorIndexOfKapasiteTurId = _cursor.getColumnIndexOrThrow("KapasiteTurId");
      final int _cursorIndexOfKapasiteBirimId = _cursor.getColumnIndexOrThrow("KapasiteBirimId");
      final int _cursorIndexOfDeger1 = _cursor.getColumnIndexOrThrow("Deger1");
      final int _cursorIndexOfBirim1 = _cursor.getColumnIndexOrThrow("Birim1");
      final int _cursorIndexOfDeger2 = _cursor.getColumnIndexOrThrow("Deger2");
      final int _cursorIndexOfBirim2 = _cursor.getColumnIndexOrThrow("Birim2");
      final int _cursorIndexOfDeger3 = _cursor.getColumnIndexOrThrow("Deger3");
      final int _cursorIndexOfBirim3 = _cursor.getColumnIndexOrThrow("Birim3");
      final int _cursorIndexOfKismiDurumId = _cursor.getColumnIndexOrThrow("KismiDurumId");
      final List<TesisKapasite> _result = new ArrayList<TesisKapasite>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final TesisKapasite _item;
        _item = new TesisKapasite();
        final int _tmpTesisKapasiteId;
        _tmpTesisKapasiteId = (int) _cursor.getInt(_cursorIndexOfTesisKapasiteId);
        _item.setTesisKapasiteId(_tmpTesisKapasiteId);
        final int _tmpTesisId;
        _tmpTesisId = (int) _cursor.getInt(_cursorIndexOfTesisId);
        _item.setTesisId(_tmpTesisId);
        final int _tmpTesisOzellikId;
        _tmpTesisOzellikId = (int) _cursor.getInt(_cursorIndexOfTesisOzellikId);
        _item.setTesisOzellikId(_tmpTesisOzellikId);
        final int _tmpKapasiteTurId;
        _tmpKapasiteTurId = (int) _cursor.getInt(_cursorIndexOfKapasiteTurId);
        _item.setKapasiteTurId(_tmpKapasiteTurId);
        final int _tmpKapasiteBirimId;
        _tmpKapasiteBirimId = (int) _cursor.getInt(_cursorIndexOfKapasiteBirimId);
        _item.setKapasiteBirimId(_tmpKapasiteBirimId);
        final int _tmpDeger1;
        _tmpDeger1 = (int) _cursor.getInt(_cursorIndexOfDeger1);
        _item.setDeger1(_tmpDeger1);
        final int _tmpBirim1;
        _tmpBirim1 = (int) _cursor.getInt(_cursorIndexOfBirim1);
        _item.setBirim1(_tmpBirim1);
        final int _tmpDeger2;
        _tmpDeger2 = (int) _cursor.getInt(_cursorIndexOfDeger2);
        _item.setDeger2(_tmpDeger2);
        final int _tmpBirim2;
        _tmpBirim2 = (int) _cursor.getInt(_cursorIndexOfBirim2);
        _item.setBirim2(_tmpBirim2);
        final int _tmpDeger3;
        _tmpDeger3 = (int) _cursor.getInt(_cursorIndexOfDeger3);
        _item.setDeger3(_tmpDeger3);
        final int _tmpBirim3;
        _tmpBirim3 = (int) _cursor.getInt(_cursorIndexOfBirim3);
        _item.setBirim3(_tmpBirim3);
        final int _tmpKismiDurumId;
        _tmpKismiDurumId = (int) _cursor.getInt(_cursorIndexOfKismiDurumId);
        _item.setKismiDurumId(_tmpKismiDurumId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<KapasiteDTO> GetKapasiteDtoListesiByTesisId(int tesisId) {
    final String _sql = "SELECT tk.TesisKapasiteId as KapasiteId, tk.TesisId as TesisId, t.DosyaTurId as DosyaTurId, k5.KodAlanlariAd as KapasiteBirimi, k1.KodAlanlariAd as Birim1, tk.Deger1 as Deger1, k2.KodAlanlariAd as Birim2, tk.Deger2 as Deger2, k3.KodAlanlariAd as Birim3, tk.Deger3 as Deger3, k4.KodAlanlariId as DurumId, k4.KodAlanlariAd as Durum FROM TesisKapasite tk JOIN Tesis t ON tk.TesisId == t.TesisId LEFT JOIN KodAlanlari k1 ON tk.Birim1 == k1.KodAlanlariId LEFT JOIN KodAlanlari k2 ON tk.Birim2 == k2.KodAlanlariId LEFT JOIN KodAlanlari k3 ON tk.Birim3 == k3.KodAlanlariId LEFT JOIN KodAlanlari k4 ON tk.KismiDurumId == k4.KodAlanlariId LEFT JOIN KodAlanlari k5 ON tk.KapasiteBirimId == k5.KodAlanlariId WHERE tk.TesisId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tesisId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfKapasiteId = _cursor.getColumnIndexOrThrow("KapasiteId");
      final int _cursorIndexOfTesisId = _cursor.getColumnIndexOrThrow("TesisId");
      final int _cursorIndexOfDosyaTurId = _cursor.getColumnIndexOrThrow("DosyaTurId");
      final int _cursorIndexOfKapasiteBirimi = _cursor.getColumnIndexOrThrow("KapasiteBirimi");
      final int _cursorIndexOfBirim1 = _cursor.getColumnIndexOrThrow("Birim1");
      final int _cursorIndexOfDeger1 = _cursor.getColumnIndexOrThrow("Deger1");
      final int _cursorIndexOfBirim2 = _cursor.getColumnIndexOrThrow("Birim2");
      final int _cursorIndexOfDeger2 = _cursor.getColumnIndexOrThrow("Deger2");
      final int _cursorIndexOfBirim3 = _cursor.getColumnIndexOrThrow("Birim3");
      final int _cursorIndexOfDeger3 = _cursor.getColumnIndexOrThrow("Deger3");
      final int _cursorIndexOfDurumId = _cursor.getColumnIndexOrThrow("DurumId");
      final int _cursorIndexOfDurum = _cursor.getColumnIndexOrThrow("Durum");
      final List<KapasiteDTO> _result = new ArrayList<KapasiteDTO>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final KapasiteDTO _item;
        _item = new KapasiteDTO();
        _item.KapasiteId = (int) _cursor.getInt(_cursorIndexOfKapasiteId);
        _item.TesisId = (int) _cursor.getInt(_cursorIndexOfTesisId);
        _item.DosyaTurId = (int) _cursor.getInt(_cursorIndexOfDosyaTurId);
        _item.KapasiteBirimi = _cursor.getString(_cursorIndexOfKapasiteBirimi);
        _item.Birim1 = _cursor.getString(_cursorIndexOfBirim1);
        _item.Deger1 = (int) _cursor.getInt(_cursorIndexOfDeger1);
        _item.Birim2 = _cursor.getString(_cursorIndexOfBirim2);
        _item.Deger2 = (int) _cursor.getInt(_cursorIndexOfDeger2);
        _item.Birim3 = _cursor.getString(_cursorIndexOfBirim3);
        _item.Deger3 = (int) _cursor.getInt(_cursorIndexOfDeger3);
        _item.DurumId = (int) _cursor.getInt(_cursorIndexOfDurumId);
        _item.Durum = _cursor.getString(_cursorIndexOfDurum);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<TesisMalSahibi> SelectTesisMalSahibi(int tesisId) {
    final String _sql = "SELECT * FROM TesisMalSahibi WHERE TesisId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tesisId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfTesisMalSahibiId = _cursor.getColumnIndexOrThrow("TesisMalSahibiId");
      final int _cursorIndexOfTesisId = _cursor.getColumnIndexOrThrow("TesisId");
      final int _cursorIndexOfMalSahibiAdi = _cursor.getColumnIndexOrThrow("MalSahibiAdi");
      final List<TesisMalSahibi> _result = new ArrayList<TesisMalSahibi>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final TesisMalSahibi _item;
        _item = new TesisMalSahibi();
        final int _tmpTesisMalSahibiId;
        _tmpTesisMalSahibiId = (int) _cursor.getInt(_cursorIndexOfTesisMalSahibiId);
        _item.setTesisMalSahibiId(_tmpTesisMalSahibiId);
        final int _tmpTesisId;
        _tmpTesisId = (int) _cursor.getInt(_cursorIndexOfTesisId);
        _item.setTesisId(_tmpTesisId);
        final String _tmpMalSahibiAdi;
        _tmpMalSahibiAdi = _cursor.getString(_cursorIndexOfMalSahibiAdi);
        _item.setMalSahibiAdi(_tmpMalSahibiAdi);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<TesisRuhsatBilgileri> SelectTesisRuhsatBilgileri(int tesisId) {
    final String _sql = "SELECT * FROM TesisRuhsatBilgileri WHERE TesisId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tesisId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfTesisRuhsatBilgileriId = _cursor.getColumnIndexOrThrow("TesisRuhsatBilgileriId");
      final int _cursorIndexOfTesisId = _cursor.getColumnIndexOrThrow("TesisId");
      final int _cursorIndexOfAda = _cursor.getColumnIndexOrThrow("Ada");
      final int _cursorIndexOfPafta = _cursor.getColumnIndexOrThrow("Pafta");
      final int _cursorIndexOfParsel = _cursor.getColumnIndexOrThrow("Parsel");
      final List<TesisRuhsatBilgileri> _result = new ArrayList<TesisRuhsatBilgileri>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final TesisRuhsatBilgileri _item;
        _item = new TesisRuhsatBilgileri();
        final int _tmpTesisRuhsatBilgileriId;
        _tmpTesisRuhsatBilgileriId = (int) _cursor.getInt(_cursorIndexOfTesisRuhsatBilgileriId);
        _item.setTesisRuhsatBilgileriId(_tmpTesisRuhsatBilgileriId);
        final int _tmpTesisId;
        _tmpTesisId = (int) _cursor.getInt(_cursorIndexOfTesisId);
        _item.setTesisId(_tmpTesisId);
        final String _tmpAda;
        _tmpAda = _cursor.getString(_cursorIndexOfAda);
        _item.setAda(_tmpAda);
        final String _tmpPafta;
        _tmpPafta = _cursor.getString(_cursorIndexOfPafta);
        _item.setPafta(_tmpPafta);
        final String _tmpParsel;
        _tmpParsel = _cursor.getString(_cursorIndexOfParsel);
        _item.setParsel(_tmpParsel);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<TesisAltIsletici> SelectTesisAltIsletici(int tesisId) {
    final String _sql = "SELECT * FROM TesisAltIsletici WHERE TesisId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tesisId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfTesisAltIsleticiId = _cursor.getColumnIndexOrThrow("TesisAltIsleticiId");
      final int _cursorIndexOfTesisId = _cursor.getColumnIndexOrThrow("TesisId");
      final int _cursorIndexOfKapasiteBirimId = _cursor.getColumnIndexOrThrow("KapasiteBirimId");
      final int _cursorIndexOfUnite = _cursor.getColumnIndexOrThrow("Unite");
      final int _cursorIndexOfUnvan = _cursor.getColumnIndexOrThrow("Unvan");
      final int _cursorIndexOfSerhEdilsinMi = _cursor.getColumnIndexOrThrow("SerhEdilsinMi");
      final List<TesisAltIsletici> _result = new ArrayList<TesisAltIsletici>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final TesisAltIsletici _item;
        _item = new TesisAltIsletici();
        final int _tmpTesisAltIsleticiId;
        _tmpTesisAltIsleticiId = (int) _cursor.getInt(_cursorIndexOfTesisAltIsleticiId);
        _item.setTesisAltIsleticiId(_tmpTesisAltIsleticiId);
        final int _tmpTesisId;
        _tmpTesisId = (int) _cursor.getInt(_cursorIndexOfTesisId);
        _item.setTesisId(_tmpTesisId);
        final int _tmpKapasiteBirimId;
        _tmpKapasiteBirimId = (int) _cursor.getInt(_cursorIndexOfKapasiteBirimId);
        _item.setKapasiteBirimId(_tmpKapasiteBirimId);
        final String _tmpUnite;
        _tmpUnite = _cursor.getString(_cursorIndexOfUnite);
        _item.setUnite(_tmpUnite);
        final String _tmpUnvan;
        _tmpUnvan = _cursor.getString(_cursorIndexOfUnvan);
        _item.setUnvan(_tmpUnvan);
        final boolean _tmpSerhEdilsinMi;
        final int _tmp;
        _tmp = (int) _cursor.getInt(_cursorIndexOfSerhEdilsinMi);
        _tmpSerhEdilsinMi = _tmp != 0;
        _item.setSerhEdilsinMi(_tmpSerhEdilsinMi);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<TesisEkOzellik> SelectTesisEkOzellik(int tesisId) {
    final String _sql = "SELECT * FROM TesisEkOzellik WHERE TesisId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tesisId);
    final Cursor _cursor = __db.query(_statement);
    try {
      final int _cursorIndexOfTesisEkOzellikId = _cursor.getColumnIndexOrThrow("TesisEkOzellikId");
      final int _cursorIndexOfTesisId = _cursor.getColumnIndexOrThrow("TesisId");
      final int _cursorIndexOfTesisOzellikId = _cursor.getColumnIndexOrThrow("TesisOzellikId");
      final int _cursorIndexOfEkOzellikKodAlanlariId = _cursor.getColumnIndexOrThrow("EkOzellikKodAlanlariId");
      final List<TesisEkOzellik> _result = new ArrayList<TesisEkOzellik>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final TesisEkOzellik _item;
        _item = new TesisEkOzellik();
        final int _tmpTesisEkOzellikId;
        _tmpTesisEkOzellikId = (int) _cursor.getInt(_cursorIndexOfTesisEkOzellikId);
        _item.setTesisEkOzellikId(_tmpTesisEkOzellikId);
        final int _tmpTesisId;
        _tmpTesisId = (int) _cursor.getInt(_cursorIndexOfTesisId);
        _item.setTesisId(_tmpTesisId);
        final int _tmpTesisOzellikId;
        _tmpTesisOzellikId = (int) _cursor.getInt(_cursorIndexOfTesisOzellikId);
        _item.setTesisOzellikId(_tmpTesisOzellikId);
        final int _tmpEkOzellikKodAlanlariId;
        _tmpEkOzellikKodAlanlariId = (int) _cursor.getInt(_cursorIndexOfEkOzellikKodAlanlariId);
        _item.setEkOzellikKodAlanlariId(_tmpEkOzellikKodAlanlariId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public long SelectMaxTesisOzellikId() {
    final String _sql = "SELECT MAX(TesisOzellikId) FROM TesisOzellik";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final long _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getLong(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public long SelectMaxTesisRuhsatBilgileriId() {
    final String _sql = "SELECT MAX(TesisRuhsatBilgileriId) FROM TesisRuhsatBilgileri";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final long _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getLong(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public long SelectMaxTesisMalSahibiId() {
    final String _sql = "SELECT MAX(TesisMalSahibiId) FROM TesisMalSahibi";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final long _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getLong(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public long SelectMaxTesisBelgeSahibiId() {
    final String _sql = "SELECT MAX(TesisBelgeSahibiId) FROM TesisBelgeSahibi";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final Cursor _cursor = __db.query(_statement);
    try {
      final long _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getLong(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }
}
