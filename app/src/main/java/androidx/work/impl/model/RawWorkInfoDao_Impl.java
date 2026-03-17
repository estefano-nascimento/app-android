package androidx.work.impl.model;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.view.LiveData;
import androidx.work.Data;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    private final RoomDatabase __db;

    public RawWorkInfoDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public final List<WorkSpec.WorkInfoPojo> getWorkInfoPojos(SupportSQLiteQuery supportSQLiteQuery) {
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, supportSQLiteQuery, true);
        try {
            int iFlutterError = CursorUtil.FlutterError(cursorIsEnabledMessage, "id");
            int iFlutterError2 = CursorUtil.FlutterError(cursorIsEnabledMessage, "state");
            int iFlutterError3 = CursorUtil.FlutterError(cursorIsEnabledMessage, "output");
            int iFlutterError4 = CursorUtil.FlutterError(cursorIsEnabledMessage, "run_attempt_count");
            ArrayMap<String, ArrayList<String>> arrayMap = new ArrayMap<>();
            ArrayMap<String, ArrayList<Data>> arrayMap2 = new ArrayMap<>();
            while (cursorIsEnabledMessage.moveToNext()) {
                if (!cursorIsEnabledMessage.isNull(iFlutterError)) {
                    String string = cursorIsEnabledMessage.getString(iFlutterError);
                    if (arrayMap.get(string) == null) {
                        arrayMap.put(string, new ArrayList<>());
                    }
                }
                if (!cursorIsEnabledMessage.isNull(iFlutterError)) {
                    String string2 = cursorIsEnabledMessage.getString(iFlutterError);
                    if (arrayMap2.get(string2) == null) {
                        arrayMap2.put(string2, new ArrayList<>());
                    }
                }
            }
            cursorIsEnabledMessage.moveToPosition(-1);
            __fetchRelationshipWorkTagAsjavaLangString(arrayMap);
            __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                ArrayList<String> arrayList2 = !cursorIsEnabledMessage.isNull(iFlutterError) ? arrayMap.get(cursorIsEnabledMessage.getString(iFlutterError)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<Data> arrayList3 = cursorIsEnabledMessage.isNull(iFlutterError) ? null : arrayMap2.get(cursorIsEnabledMessage.getString(iFlutterError));
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                if (iFlutterError != -1) {
                    workInfoPojo.id = cursorIsEnabledMessage.getString(iFlutterError);
                }
                if (iFlutterError2 != -1) {
                    workInfoPojo.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iFlutterError2));
                }
                if (iFlutterError3 != -1) {
                    workInfoPojo.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iFlutterError3));
                }
                if (iFlutterError4 != -1) {
                    workInfoPojo.runAttemptCount = cursorIsEnabledMessage.getInt(iFlutterError4);
                }
                workInfoPojo.tags = arrayList2;
                workInfoPojo.progress = arrayList3;
                arrayList.add(workInfoPojo);
            }
            return arrayList;
        } finally {
            cursorIsEnabledMessage.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(ArrayMap<String, ArrayList<String>> arrayMap) {
        ArrayList<String> arrayList;
        while (true) {
            Set<String> setKeySet = arrayMap.keySet();
            if (setKeySet.isEmpty()) {
                return;
            }
            if (arrayMap.getSize() > 999) {
                ArrayMap<String, ArrayList<String>> arrayMap2 = new ArrayMap<>(999);
                int size = arrayMap.getSize();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    arrayMap2.put(arrayMap.keyAt(i), arrayMap.valueAt(i));
                    i++;
                    i2++;
                    if (i2 == 999) {
                        __fetchRelationshipWorkTagAsjavaLangString(arrayMap2);
                        arrayMap2 = new ArrayMap<>(999);
                        i2 = 0;
                    }
                }
                if (i2 <= 0) {
                    return;
                } else {
                    arrayMap = arrayMap2;
                }
            } else {
                StringBuilder sbColorUtilsCompanion = StringUtil.ColorUtilsCompanion();
                sbColorUtilsCompanion.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
                int size2 = setKeySet.size();
                StringUtil.ColorUtils(sbColorUtilsCompanion, size2);
                sbColorUtilsCompanion.append(")");
                RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion(sbColorUtilsCompanion.toString(), size2);
                int i3 = 1;
                for (String str : setKeySet) {
                    if (str == null) {
                        roomSQLiteQueryColorUtilsCompanion.FlutterError[i3] = 1;
                    } else {
                        roomSQLiteQueryColorUtilsCompanion.FlutterError[i3] = 4;
                        roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[i3] = str;
                    }
                    i3++;
                }
                Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
                try {
                    int iFlutterError = CursorUtil.FlutterError(cursorIsEnabledMessage, "work_spec_id");
                    if (iFlutterError == -1) {
                        return;
                    }
                    while (cursorIsEnabledMessage.moveToNext()) {
                        if (!cursorIsEnabledMessage.isNull(iFlutterError) && (arrayList = arrayMap.get(cursorIsEnabledMessage.getString(iFlutterError))) != null) {
                            arrayList.add(cursorIsEnabledMessage.getString(0));
                        }
                    }
                    return;
                } finally {
                    cursorIsEnabledMessage.close();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(ArrayMap<String, ArrayList<Data>> arrayMap) {
        ArrayList<Data> arrayList;
        while (true) {
            Set<String> setKeySet = arrayMap.keySet();
            if (setKeySet.isEmpty()) {
                return;
            }
            if (arrayMap.getSize() > 999) {
                ArrayMap<String, ArrayList<Data>> arrayMap2 = new ArrayMap<>(999);
                int size = arrayMap.getSize();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    arrayMap2.put(arrayMap.keyAt(i), arrayMap.valueAt(i));
                    i++;
                    i2++;
                    if (i2 == 999) {
                        __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                        arrayMap2 = new ArrayMap<>(999);
                        i2 = 0;
                    }
                }
                if (i2 <= 0) {
                    return;
                } else {
                    arrayMap = arrayMap2;
                }
            } else {
                StringBuilder sbColorUtilsCompanion = StringUtil.ColorUtilsCompanion();
                sbColorUtilsCompanion.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
                int size2 = setKeySet.size();
                StringUtil.ColorUtils(sbColorUtilsCompanion, size2);
                sbColorUtilsCompanion.append(")");
                RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion(sbColorUtilsCompanion.toString(), size2);
                int i3 = 1;
                for (String str : setKeySet) {
                    if (str == null) {
                        roomSQLiteQueryColorUtilsCompanion.FlutterError[i3] = 1;
                    } else {
                        roomSQLiteQueryColorUtilsCompanion.FlutterError[i3] = 4;
                        roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[i3] = str;
                    }
                    i3++;
                }
                Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
                try {
                    int iFlutterError = CursorUtil.FlutterError(cursorIsEnabledMessage, "work_spec_id");
                    if (iFlutterError == -1) {
                        return;
                    }
                    while (cursorIsEnabledMessage.moveToNext()) {
                        if (!cursorIsEnabledMessage.isNull(iFlutterError) && (arrayList = arrayMap.get(cursorIsEnabledMessage.getString(iFlutterError))) != null) {
                            arrayList.add(Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(0)));
                        }
                    }
                    return;
                } finally {
                    cursorIsEnabledMessage.close();
                }
            }
        }
    }

    public final LiveData<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosLiveData(final SupportSQLiteQuery supportSQLiteQuery) {
        return this.__db.ColorUtilsCompanion.ColorUtils(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(RawWorkInfoDao_Impl.this.__db, supportSQLiteQuery, true);
                try {
                    int iFlutterError = CursorUtil.FlutterError(cursorIsEnabledMessage, "id");
                    int iFlutterError2 = CursorUtil.FlutterError(cursorIsEnabledMessage, "state");
                    int iFlutterError3 = CursorUtil.FlutterError(cursorIsEnabledMessage, "output");
                    int iFlutterError4 = CursorUtil.FlutterError(cursorIsEnabledMessage, "run_attempt_count");
                    ArrayMap arrayMap = new ArrayMap();
                    ArrayMap arrayMap2 = new ArrayMap();
                    while (cursorIsEnabledMessage.moveToNext()) {
                        if (!cursorIsEnabledMessage.isNull(iFlutterError)) {
                            String string = cursorIsEnabledMessage.getString(iFlutterError);
                            if (((ArrayList) arrayMap.get(string)) == null) {
                                arrayMap.put(string, new ArrayList());
                            }
                        }
                        if (!cursorIsEnabledMessage.isNull(iFlutterError)) {
                            String string2 = cursorIsEnabledMessage.getString(iFlutterError);
                            if (((ArrayList) arrayMap2.get(string2)) == null) {
                                arrayMap2.put(string2, new ArrayList());
                            }
                        }
                    }
                    cursorIsEnabledMessage.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                    ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
                    while (cursorIsEnabledMessage.moveToNext()) {
                        ArrayList arrayList2 = !cursorIsEnabledMessage.isNull(iFlutterError) ? (ArrayList) arrayMap.get(cursorIsEnabledMessage.getString(iFlutterError)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = cursorIsEnabledMessage.isNull(iFlutterError) ? null : (ArrayList) arrayMap2.get(cursorIsEnabledMessage.getString(iFlutterError));
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                        if (iFlutterError != -1) {
                            workInfoPojo.id = cursorIsEnabledMessage.getString(iFlutterError);
                        }
                        if (iFlutterError2 != -1) {
                            workInfoPojo.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iFlutterError2));
                        }
                        if (iFlutterError3 != -1) {
                            workInfoPojo.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iFlutterError3));
                        }
                        if (iFlutterError4 != -1) {
                            workInfoPojo.runAttemptCount = cursorIsEnabledMessage.getInt(iFlutterError4);
                        }
                        workInfoPojo.tags = arrayList2;
                        workInfoPojo.progress = arrayList3;
                        arrayList.add(workInfoPojo);
                    }
                    return arrayList;
                } finally {
                    cursorIsEnabledMessage.close();
                }
            }
        });
    }
}
