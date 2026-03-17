package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class SystemIdInfoDao_Impl implements SystemIdInfoDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<SystemIdInfo> __insertionAdapterOfSystemIdInfo;
    private final SharedSQLiteStatement __preparedStmtOfRemoveSystemIdInfo;

    public SystemIdInfoDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfSystemIdInfo = new EntityInsertionAdapter<SystemIdInfo>(roomDatabase) { // from class: androidx.work.impl.model.SystemIdInfoDao_Impl.1
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SystemIdInfo systemIdInfo) {
                if (systemIdInfo.workSpecId == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(1);
                } else {
                    supportSQLiteStatement.ColorUtils(1, systemIdInfo.workSpecId);
                }
                supportSQLiteStatement.ColorUtils(2, systemIdInfo.systemId);
            }

            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
            }
        };
        this.__preparedStmtOfRemoveSystemIdInfo = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.SystemIdInfoDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            }
        };
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public final void insertSystemIdInfo(SystemIdInfo systemIdInfo) {
        this.__db.FlutterError();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            this.__insertionAdapterOfSystemIdInfo.insert(systemIdInfo);
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public final void removeSystemIdInfo(String str) {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfRemoveSystemIdInfo.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.ColorUtilsCompanion(1);
        } else {
            supportSQLiteStatementAcquire.ColorUtils(1, str);
        }
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            supportSQLiteStatementAcquire.FlutterError();
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
            this.__preparedStmtOfRemoveSystemIdInfo.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public final SystemIdInfo getSystemIdInfo(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            return cursorIsEnabledMessage.moveToFirst() ? new SystemIdInfo(cursorIsEnabledMessage.getString(CursorUtil.ColorUtils(cursorIsEnabledMessage, "work_spec_id")), cursorIsEnabledMessage.getInt(CursorUtil.ColorUtils(cursorIsEnabledMessage, "system_id"))) : null;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public final List<String> getWorkSpecIds() {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                arrayList.add(cursorIsEnabledMessage.getString(0));
            }
            return arrayList;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }
}
