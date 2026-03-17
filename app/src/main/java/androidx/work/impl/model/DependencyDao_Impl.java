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
public final class DependencyDao_Impl implements DependencyDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<Dependency> __insertionAdapterOfDependency;

    public DependencyDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfDependency = new EntityInsertionAdapter<Dependency>(roomDatabase) { // from class: androidx.work.impl.model.DependencyDao_Impl.1
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Dependency dependency) {
                if (dependency.workSpecId == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(1);
                } else {
                    supportSQLiteStatement.ColorUtils(1, dependency.workSpecId);
                }
                if (dependency.prerequisiteId == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(2);
                } else {
                    supportSQLiteStatement.ColorUtils(2, dependency.prerequisiteId);
                }
            }

            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            }
        };
    }

    @Override // androidx.work.impl.model.DependencyDao
    public final void insertDependency(Dependency dependency) {
        this.__db.FlutterError();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            this.__insertionAdapterOfDependency.insert(dependency);
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    @Override // androidx.work.impl.model.DependencyDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean hasCompletedAllPrerequisites(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)"
            r1 = 1
            androidx.room.RoomSQLiteQuery r0 = androidx.room.RoomSQLiteQuery.ColorUtilsCompanion(r0, r1)
            if (r5 != 0) goto Le
            int[] r5 = r0.FlutterError
            r5[r1] = r1
            goto L17
        Le:
            int[] r2 = r0.FlutterError
            r3 = 4
            r2[r1] = r3
            java.lang.String[] r2 = r0.WakelockPlusApi
            r2[r1] = r5
        L17:
            androidx.room.RoomDatabase r5 = r4.__db
            r5.FlutterError()
            androidx.room.RoomDatabase r5 = r4.__db
            r2 = 0
            android.database.Cursor r5 = androidx.room.util.DBUtil.IsEnabledMessage(r5, r0, r2)
            boolean r3 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L30
            int r3 = r5.getInt(r2)     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L30
            goto L31
        L30:
            r1 = r2
        L31:
            r5.close()
            r0.IsEnabledMessageCompanion()
            return r1
        L38:
            r1 = move-exception
            r5.close()
            r0.IsEnabledMessageCompanion()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.DependencyDao_Impl.hasCompletedAllPrerequisites(java.lang.String):boolean");
    }

    public final List<String> getPrerequisites(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT prerequisite_id FROM dependency WHERE work_spec_id=?", 1);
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

    @Override // androidx.work.impl.model.DependencyDao
    public final List<String> getDependentWorkIds(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    @Override // androidx.work.impl.model.DependencyDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean hasDependents(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?"
            r1 = 1
            androidx.room.RoomSQLiteQuery r0 = androidx.room.RoomSQLiteQuery.ColorUtilsCompanion(r0, r1)
            if (r5 != 0) goto Le
            int[] r5 = r0.FlutterError
            r5[r1] = r1
            goto L17
        Le:
            int[] r2 = r0.FlutterError
            r3 = 4
            r2[r1] = r3
            java.lang.String[] r2 = r0.WakelockPlusApi
            r2[r1] = r5
        L17:
            androidx.room.RoomDatabase r5 = r4.__db
            r5.FlutterError()
            androidx.room.RoomDatabase r5 = r4.__db
            r2 = 0
            android.database.Cursor r5 = androidx.room.util.DBUtil.IsEnabledMessage(r5, r0, r2)
            boolean r3 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L30
            int r3 = r5.getInt(r2)     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L30
            goto L31
        L30:
            r1 = r2
        L31:
            r5.close()
            r0.IsEnabledMessageCompanion()
            return r1
        L38:
            r1 = move-exception
            r5.close()
            r0.IsEnabledMessageCompanion()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.DependencyDao_Impl.hasDependents(java.lang.String):boolean");
    }
}
