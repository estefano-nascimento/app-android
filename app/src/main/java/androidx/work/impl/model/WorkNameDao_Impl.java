package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkNameDao_Impl implements WorkNameDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<WorkName> __insertionAdapterOfWorkName;

    public WorkNameDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfWorkName = new EntityInsertionAdapter<WorkName>(roomDatabase) { // from class: androidx.work.impl.model.WorkNameDao_Impl.1
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkName workName) {
                if (workName.name == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(1);
                } else {
                    supportSQLiteStatement.ColorUtils(1, workName.name);
                }
                if (workName.workSpecId == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(2);
                } else {
                    supportSQLiteStatement.ColorUtils(2, workName.workSpecId);
                }
            }

            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            }
        };
    }

    @Override // androidx.work.impl.model.WorkNameDao
    public final void insert(WorkName workName) {
        this.__db.FlutterError();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            this.__insertionAdapterOfWorkName.insert(workName);
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    public final List<String> getWorkSpecIdsWithName(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT work_spec_id FROM workname WHERE name=?", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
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

    @Override // androidx.work.impl.model.WorkNameDao
    public final List<String> getNamesForWorkSpecId(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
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
