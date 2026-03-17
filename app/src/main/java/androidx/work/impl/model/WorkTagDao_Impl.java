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
public final class WorkTagDao_Impl implements WorkTagDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<WorkTag> __insertionAdapterOfWorkTag;

    public WorkTagDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfWorkTag = new EntityInsertionAdapter<WorkTag>(roomDatabase) { // from class: androidx.work.impl.model.WorkTagDao_Impl.1
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkTag workTag) {
                if (workTag.tag == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(1);
                } else {
                    supportSQLiteStatement.ColorUtils(1, workTag.tag);
                }
                if (workTag.workSpecId == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(2);
                } else {
                    supportSQLiteStatement.ColorUtils(2, workTag.workSpecId);
                }
            }

            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            }
        };
    }

    @Override // androidx.work.impl.model.WorkTagDao
    public final void insert(WorkTag workTag) {
        this.__db.FlutterError();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            this.__insertionAdapterOfWorkTag.insert(workTag);
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    public final List<String> getWorkSpecIdsWithTag(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT work_spec_id FROM worktag WHERE tag=?", 1);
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

    @Override // androidx.work.impl.model.WorkTagDao
    public final List<String> getTagsForWorkSpecId(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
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
