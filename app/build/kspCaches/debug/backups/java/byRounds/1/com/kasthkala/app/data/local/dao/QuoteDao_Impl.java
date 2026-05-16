package com.kasthkala.app.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.kasthkala.app.data.local.entities.QuoteEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class QuoteDao_Impl implements QuoteDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<QuoteEntity> __insertionAdapterOfQuoteEntity;

  private final EntityDeletionOrUpdateAdapter<QuoteEntity> __deletionAdapterOfQuoteEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  public QuoteDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfQuoteEntity = new EntityInsertionAdapter<QuoteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `quotes` (`id`,`customerName`,`designName`,`woodType`,`materialCost`,`laborCost`,`polishCost`,`hardwareCost`,`marginPercent`,`totalAmount`,`notes`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final QuoteEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getCustomerName());
        statement.bindString(3, entity.getDesignName());
        statement.bindString(4, entity.getWoodType());
        statement.bindDouble(5, entity.getMaterialCost());
        statement.bindDouble(6, entity.getLaborCost());
        statement.bindDouble(7, entity.getPolishCost());
        statement.bindDouble(8, entity.getHardwareCost());
        statement.bindDouble(9, entity.getMarginPercent());
        statement.bindDouble(10, entity.getTotalAmount());
        statement.bindString(11, entity.getNotes());
        statement.bindLong(12, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfQuoteEntity = new EntityDeletionOrUpdateAdapter<QuoteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `quotes` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final QuoteEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM quotes WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertQuote(final QuoteEntity quote, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfQuoteEntity.insert(quote);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteQuote(final QuoteEntity quote, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfQuoteEntity.handle(quote);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final int id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<QuoteEntity>> getAllQuotes() {
    final String _sql = "SELECT * FROM quotes ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"quotes"}, new Callable<List<QuoteEntity>>() {
      @Override
      @NonNull
      public List<QuoteEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
          final int _cursorIndexOfDesignName = CursorUtil.getColumnIndexOrThrow(_cursor, "designName");
          final int _cursorIndexOfWoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "woodType");
          final int _cursorIndexOfMaterialCost = CursorUtil.getColumnIndexOrThrow(_cursor, "materialCost");
          final int _cursorIndexOfLaborCost = CursorUtil.getColumnIndexOrThrow(_cursor, "laborCost");
          final int _cursorIndexOfPolishCost = CursorUtil.getColumnIndexOrThrow(_cursor, "polishCost");
          final int _cursorIndexOfHardwareCost = CursorUtil.getColumnIndexOrThrow(_cursor, "hardwareCost");
          final int _cursorIndexOfMarginPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "marginPercent");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<QuoteEntity> _result = new ArrayList<QuoteEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final QuoteEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpCustomerName;
            _tmpCustomerName = _cursor.getString(_cursorIndexOfCustomerName);
            final String _tmpDesignName;
            _tmpDesignName = _cursor.getString(_cursorIndexOfDesignName);
            final String _tmpWoodType;
            _tmpWoodType = _cursor.getString(_cursorIndexOfWoodType);
            final float _tmpMaterialCost;
            _tmpMaterialCost = _cursor.getFloat(_cursorIndexOfMaterialCost);
            final float _tmpLaborCost;
            _tmpLaborCost = _cursor.getFloat(_cursorIndexOfLaborCost);
            final float _tmpPolishCost;
            _tmpPolishCost = _cursor.getFloat(_cursorIndexOfPolishCost);
            final float _tmpHardwareCost;
            _tmpHardwareCost = _cursor.getFloat(_cursorIndexOfHardwareCost);
            final float _tmpMarginPercent;
            _tmpMarginPercent = _cursor.getFloat(_cursorIndexOfMarginPercent);
            final float _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getFloat(_cursorIndexOfTotalAmount);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new QuoteEntity(_tmpId,_tmpCustomerName,_tmpDesignName,_tmpWoodType,_tmpMaterialCost,_tmpLaborCost,_tmpPolishCost,_tmpHardwareCost,_tmpMarginPercent,_tmpTotalAmount,_tmpNotes,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
