package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.Data;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkProgressDao_Impl implements WorkProgressDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<WorkProgress> __insertionAdapterOfWorkProgress;
    private final SharedSQLiteStatement __preparedStmtOfDelete;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

    public WorkProgressDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfWorkProgress = new EntityInsertionAdapter<WorkProgress>(roomDatabase) { // from class: androidx.work.impl.model.WorkProgressDao_Impl.1
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkProgress workProgress) throws Throwable {
                if (workProgress.mWorkSpecId == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(1);
                } else {
                    supportSQLiteStatement.ColorUtils(1, workProgress.mWorkSpecId);
                }
                byte[] bArrIsEnabledMessage = Data.IsEnabledMessage(workProgress.mProgress);
                if (bArrIsEnabledMessage == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(2);
                } else {
                    supportSQLiteStatement.IsEnabledMessage(2, bArrIsEnabledMessage);
                }
            }

            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkProgressDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE from WorkProgress where work_spec_id=?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkProgressDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM WorkProgress";
            }
        };
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    public final void insert(WorkProgress workProgress) {
        this.__db.FlutterError();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            this.__insertionAdapterOfWorkProgress.insert(workProgress);
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    public final void delete(String str) {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDelete.acquire();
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
            this.__preparedStmtOfDelete.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    public final void deleteAll() {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteAll.acquire();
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
            this.__preparedStmtOfDeleteAll.release(supportSQLiteStatementAcquire);
        }
    }

    public final Data getProgressForWorkSpecId(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT progress FROM WorkProgress WHERE work_spec_id=?", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            return cursorIsEnabledMessage.moveToFirst() ? Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(0)) : null;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    public final List<Data> getProgressForWorkSpecIds(List<String> list) {
        StringBuilder sbColorUtilsCompanion = StringUtil.ColorUtilsCompanion();
        sbColorUtilsCompanion.append("SELECT progress FROM WorkProgress WHERE work_spec_id IN (");
        int size = list.size();
        StringUtil.ColorUtils(sbColorUtilsCompanion, size);
        sbColorUtilsCompanion.append(")");
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion(sbColorUtilsCompanion.toString(), size);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                roomSQLiteQueryColorUtilsCompanion.FlutterError[i] = 1;
            } else {
                roomSQLiteQueryColorUtilsCompanion.FlutterError[i] = 4;
                roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[i] = str;
            }
            i++;
        }
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                arrayList.add(Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }
}
