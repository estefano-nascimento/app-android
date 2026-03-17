package com.tekartik.sqflite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.Build;
import com.tekartik.sqflite.operation.Operation;
import com.tekartik.sqflite.operation.QueuedOperation;
import com.tekartik.sqflite.operation.SqlErrorInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class Database {
    static Boolean FlutterError;
    final boolean ArtificialStackFrames;
    Integer ColorUtils;
    public DatabaseWorkerPool ColorUtilsCompanion;
    final Context IsEnabledMessage;
    final String ToggleMessageCompanion;
    final int WakelockPlusApi;
    final int WakelockPlusApiCompanion;
    SQLiteDatabase WakelockPlusApiCompanionExternalSyntheticLambda1;
    final List<QueuedOperation> Messages_gKt = new ArrayList();
    final Map<Integer, SqfliteCursor> IsEnabledMessageCompanion = new HashMap();
    private int WakelockPlusApiCodec = 0;
    int ToggleMessage = 0;
    private int WakelockPlusApiCompanioncodec2 = 0;

    Database(Context context, String str, int i, boolean z, int i2) {
        this.IsEnabledMessage = context;
        this.ToggleMessageCompanion = str;
        this.ArtificialStackFrames = z;
        this.WakelockPlusApi = i;
        this.WakelockPlusApiCompanion = i2;
    }

    static boolean ColorUtils(Context context, String str) {
        ApplicationInfo applicationInfo;
        try {
            String packageName = context.getPackageName();
            if (Build.VERSION.SDK_INT >= 33) {
                applicationInfo = context.getPackageManager().getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(128L));
            } else {
                applicationInfo = context.getPackageManager().getApplicationInfo(packageName, 128);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return applicationInfo.metaData.getBoolean(str, false);
    }

    static void IsEnabledMessageCompanion(String str) {
        SQLiteDatabase.deleteDatabase(new File(str));
    }

    public static boolean FlutterError(String str) {
        try {
            return new File(str).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    private String ColorUtilsCompanion() {
        Thread threadCurrentThread = Thread.currentThread();
        StringBuilder sb = new StringBuilder();
        sb.append(this.WakelockPlusApi);
        sb.append(",");
        sb.append(threadCurrentThread.getName());
        sb.append("(");
        sb.append(threadCurrentThread.getId());
        sb.append(")");
        return sb.toString();
    }

    final String IsEnabledMessage() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(ColorUtilsCompanion());
        sb.append("] ");
        return sb.toString();
    }

    private static Map<String, Object> ColorUtils(Cursor cursor, Integer num) {
        HashMap map = null;
        int columnCount = 0;
        ArrayList arrayList = null;
        while (cursor.moveToNext()) {
            if (map == null) {
                ArrayList arrayList2 = new ArrayList();
                HashMap map2 = new HashMap();
                columnCount = cursor.getColumnCount();
                map2.put("columns", Arrays.asList(cursor.getColumnNames()));
                map2.put("rows", arrayList2);
                arrayList = arrayList2;
                map = map2;
            }
            arrayList.add(Utils.ColorUtils(cursor, columnCount));
            if (num != null && arrayList.size() >= num.intValue()) {
                break;
            }
        }
        return map == null ? new HashMap() : map;
    }

    final void IsEnabledMessageCompanion(Operation operation, Runnable runnable) {
        Integer numIsEnabledMessage = operation.IsEnabledMessage();
        Integer num = this.ColorUtils;
        if (num == null) {
            runnable.run();
            return;
        }
        if (numIsEnabledMessage != null && (numIsEnabledMessage.equals(num) || numIsEnabledMessage.intValue() == -1)) {
            runnable.run();
            if (this.ColorUtils != null || this.Messages_gKt.isEmpty()) {
                return;
            }
            this.ColorUtilsCompanion.ColorUtilsCompanion(this, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    Database.IsEnabledMessage(this.IsEnabledMessageCompanion);
                }
            });
            return;
        }
        this.Messages_gKt.add(new QueuedOperation(operation, runnable));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008e A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean IsEnabledMessage(com.tekartik.sqflite.operation.Operation r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "cursorPageSize"
            java.lang.Object r0 = r9.IsEnabledMessage(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            com.tekartik.sqflite.SqlCommand r1 = r9.IsEnabledMessageCompanion()
            int r2 = r8.WakelockPlusApiCompanion
            boolean r2 = com.tekartik.sqflite.LogLevel.IsEnabledMessageCompanion(r2)
            if (r2 == 0) goto L17
            r8.IsEnabledMessage()
        L17:
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r8.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L76
            com.tekartik.sqflite.Database$$ExternalSyntheticLambda5 r4 = new com.tekartik.sqflite.Database$$ExternalSyntheticLambda5     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L76
            r4.<init>()     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L76
            java.lang.String r1 = r1.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L76
            java.lang.String[] r5 = com.tekartik.sqflite.Constant.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L76
            android.database.Cursor r1 = r3.rawQueryWithFactory(r4, r1, r5, r2)     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L76
            java.util.Map r3 = ColorUtils(r1, r0)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            r4 = 1
            if (r0 == 0) goto L60
            boolean r5 = r1.isLast()     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            if (r5 != 0) goto L60
            boolean r5 = r1.isAfterLast()     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            if (r5 != 0) goto L60
            int r5 = r8.WakelockPlusApiCompanioncodec2     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            int r5 = r5 + r4
            r8.WakelockPlusApiCompanioncodec2 = r5     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            java.lang.String r6 = "cursorId"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            r3.put(r6, r7)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            com.tekartik.sqflite.SqfliteCursor r6 = new com.tekartik.sqflite.SqfliteCursor     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            r6.<init>(r5, r0, r1)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            java.util.Map<java.lang.Integer, com.tekartik.sqflite.SqfliteCursor> r0 = r8.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            r0.put(r2, r6)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            r2 = r6
            goto L60
        L5c:
            r9 = move-exception
            goto L8b
        L5e:
            r0 = move-exception
            goto L71
        L60:
            r9.FlutterError(r3)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L6f
            if (r2 != 0) goto L6a
            if (r1 == 0) goto L6a
            r1.close()
        L6a:
            return r4
        L6b:
            r9 = move-exception
            r6 = r2
            r2 = r1
            goto L8a
        L6f:
            r0 = move-exception
            r6 = r2
        L71:
            r2 = r1
            goto L78
        L73:
            r9 = move-exception
            r1 = r2
            goto L8c
        L76:
            r0 = move-exception
            r6 = r2
        L78:
            r8.FlutterError(r0, r9)     // Catch: java.lang.Throwable -> L89
            if (r6 == 0) goto L80
            r8.ColorUtils(r6)     // Catch: java.lang.Throwable -> L89
        L80:
            if (r6 != 0) goto L87
            if (r2 == 0) goto L87
            r2.close()
        L87:
            r9 = 0
            return r9
        L89:
            r9 = move-exception
        L8a:
            r1 = r2
        L8b:
            r2 = r6
        L8c:
            if (r2 != 0) goto L93
            if (r1 == 0) goto L93
            r1.close()
        L93:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tekartik.sqflite.Database.IsEnabledMessage(com.tekartik.sqflite.operation.Operation):boolean");
    }

    static /* synthetic */ Cursor ColorUtilsCompanion(SqlCommand sqlCommand, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        List<Object> list = sqlCommand.IsEnabledMessage;
        if (list != null) {
            int size = list.size();
            int i = 0;
            while (i < size) {
                Object objIsEnabledMessageCompanion = SqlCommand.IsEnabledMessageCompanion(sqlCommand.IsEnabledMessage.get(i));
                int i2 = i + 1;
                if (objIsEnabledMessageCompanion == null) {
                    sQLiteQuery.bindNull(i2);
                } else if (objIsEnabledMessageCompanion instanceof byte[]) {
                    sQLiteQuery.bindBlob(i2, (byte[]) objIsEnabledMessageCompanion);
                } else if (objIsEnabledMessageCompanion instanceof Double) {
                    sQLiteQuery.bindDouble(i2, ((Double) objIsEnabledMessageCompanion).doubleValue());
                } else if (objIsEnabledMessageCompanion instanceof Integer) {
                    sQLiteQuery.bindLong(i2, ((Integer) objIsEnabledMessageCompanion).intValue());
                } else if (objIsEnabledMessageCompanion instanceof Long) {
                    sQLiteQuery.bindLong(i2, ((Long) objIsEnabledMessageCompanion).longValue());
                } else if (objIsEnabledMessageCompanion instanceof String) {
                    sQLiteQuery.bindString(i2, (String) objIsEnabledMessageCompanion);
                } else if (objIsEnabledMessageCompanion instanceof Boolean) {
                    sQLiteQuery.bindLong(i2, ((Boolean) objIsEnabledMessageCompanion).booleanValue() ? 1L : 0L);
                } else {
                    StringBuilder sb = new StringBuilder("Could not bind ");
                    sb.append(objIsEnabledMessageCompanion);
                    sb.append(" from index ");
                    sb.append(i);
                    sb.append(": Supported types are null, byte[], double, long, boolean and String");
                    throw new IllegalArgumentException(sb.toString());
                }
                i = i2;
            }
        }
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    final boolean ColorUtilsCompanion(Operation operation) throws Throwable {
        boolean z;
        int iIntValue = ((Integer) operation.IsEnabledMessage("cursorId")).intValue();
        boolean zEquals = Boolean.TRUE.equals(operation.IsEnabledMessage("cancel"));
        if (LogLevel.ColorUtilsCompanion(this.WakelockPlusApiCompanion)) {
            IsEnabledMessage();
        }
        SqfliteCursor sqfliteCursor = null;
        if (!zEquals) {
            SqfliteCursor sqfliteCursor2 = this.IsEnabledMessageCompanion.get(Integer.valueOf(iIntValue));
            boolean z2 = false;
            try {
                if (sqfliteCursor2 == null) {
                    StringBuilder sb = new StringBuilder("Cursor ");
                    sb.append(iIntValue);
                    sb.append(" not found");
                    throw new IllegalStateException(sb.toString());
                }
                Cursor cursor = sqfliteCursor2.ColorUtilsCompanion;
                Map<String, Object> mapColorUtils = ColorUtils(cursor, Integer.valueOf(sqfliteCursor2.IsEnabledMessageCompanion));
                z = (cursor.isLast() || cursor.isAfterLast()) ? false : true;
                if (z) {
                    try {
                        try {
                            mapColorUtils.put("cursorId", Integer.valueOf(iIntValue));
                        } catch (Throwable th) {
                            th = th;
                            z2 = z;
                            if (!z2 && sqfliteCursor2 != null) {
                                ColorUtils(sqfliteCursor2);
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                        FlutterError(e, operation);
                        if (sqfliteCursor2 != null) {
                            ColorUtils(sqfliteCursor2);
                        } else {
                            sqfliteCursor = sqfliteCursor2;
                        }
                        if (!z && sqfliteCursor != null) {
                            ColorUtils(sqfliteCursor);
                        }
                        return false;
                    }
                }
                operation.FlutterError(mapColorUtils);
                if (!z && sqfliteCursor2 != null) {
                    ColorUtils(sqfliteCursor2);
                }
                return true;
            } catch (Exception e2) {
                e = e2;
                z = false;
            } catch (Throwable th2) {
                th = th2;
                if (!z2) {
                    ColorUtils(sqfliteCursor2);
                }
                throw th;
            }
        } else {
            SqfliteCursor sqfliteCursor3 = this.IsEnabledMessageCompanion.get(Integer.valueOf(iIntValue));
            if (sqfliteCursor3 != null) {
                ColorUtils(sqfliteCursor3);
            }
            operation.FlutterError(null);
            return true;
        }
    }

    private void ColorUtils(SqfliteCursor sqfliteCursor) {
        try {
            int i = sqfliteCursor.ColorUtils;
            if (LogLevel.ColorUtilsCompanion(this.WakelockPlusApiCompanion)) {
                IsEnabledMessage();
            }
            this.IsEnabledMessageCompanion.remove(Integer.valueOf(i));
            sqfliteCursor.ColorUtilsCompanion.close();
        } catch (Exception unused) {
        }
    }

    final void FlutterError(Exception exc, Operation operation) {
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            StringBuilder sb = new StringBuilder("open_failed ");
            sb.append(this.ToggleMessageCompanion);
            operation.IsEnabledMessageCompanion("sqlite_error", sb.toString(), null);
        } else if (exc instanceof SQLException) {
            operation.IsEnabledMessageCompanion("sqlite_error", exc.getMessage(), SqlErrorInfo.ColorUtils(operation));
        } else {
            operation.IsEnabledMessageCompanion("sqlite_error", exc.getMessage(), SqlErrorInfo.ColorUtils(operation));
        }
    }

    final boolean IsEnabledMessageCompanion(Operation operation) {
        SqlCommand sqlCommandIsEnabledMessageCompanion = operation.IsEnabledMessageCompanion();
        if (LogLevel.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion)) {
            IsEnabledMessage();
        }
        Boolean boolColorUtils = operation.ColorUtils();
        try {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.execSQL(sqlCommandIsEnabledMessageCompanion.IsEnabledMessageCompanion, SqlCommand.ColorUtils(sqlCommandIsEnabledMessageCompanion.IsEnabledMessage));
            FlutterError(boolColorUtils);
            return true;
        } catch (Exception e) {
            FlutterError(e, operation);
            return false;
        }
    }

    final boolean FlutterError(Operation operation) throws Throwable {
        Exception e;
        if (!IsEnabledMessageCompanion(operation)) {
            return false;
        }
        Cursor cursor = null;
        try {
            if (operation.ColorUtilsCompanion()) {
                operation.FlutterError(null);
                return true;
            }
            try {
                Cursor cursorRawQuery = this.WakelockPlusApiCompanionExternalSyntheticLambda1.rawQuery("SELECT changes(), last_insert_rowid()", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                            if (cursorRawQuery.getInt(0) == 0) {
                                if (LogLevel.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion)) {
                                    IsEnabledMessage();
                                    cursorRawQuery.getLong(1);
                                }
                                operation.FlutterError(null);
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                return true;
                            }
                            long j = cursorRawQuery.getLong(1);
                            if (LogLevel.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion)) {
                                IsEnabledMessage();
                            }
                            operation.FlutterError(Long.valueOf(j));
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            return true;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor = cursorRawQuery;
                        FlutterError(e, operation);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorRawQuery;
                    }
                }
                IsEnabledMessage();
                operation.FlutterError(null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return true;
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    final boolean ColorUtils(Operation operation) throws Throwable {
        Cursor cursorRawQuery;
        Exception e;
        if (!IsEnabledMessageCompanion(operation)) {
            return false;
        }
        Cursor cursor = null;
        if (operation.ColorUtilsCompanion()) {
            operation.FlutterError(null);
            return true;
        }
        try {
            try {
                cursorRawQuery = this.WakelockPlusApiCompanionExternalSyntheticLambda1.rawQuery("SELECT changes()", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                            int i = cursorRawQuery.getInt(0);
                            if (LogLevel.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion)) {
                                IsEnabledMessage();
                            }
                            operation.FlutterError(Integer.valueOf(i));
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            return true;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor = cursorRawQuery;
                        FlutterError(e, operation);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                }
                IsEnabledMessage();
                operation.FlutterError(null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                cursorRawQuery = cursor;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    final boolean IsEnabledMessageCompanion() {
        boolean z;
        synchronized (this) {
            z = this.WakelockPlusApiCodec > 0;
        }
        return z;
    }

    private void FlutterError(Boolean bool) {
        synchronized (this) {
            if (Boolean.TRUE.equals(bool)) {
                this.WakelockPlusApiCodec++;
            } else if (Boolean.FALSE.equals(bool)) {
                this.WakelockPlusApiCodec--;
            }
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Database database) {
        while (!database.Messages_gKt.isEmpty() && database.ColorUtils == null) {
            database.Messages_gKt.get(0).ColorUtils.run();
            database.Messages_gKt.remove(0);
        }
    }
}
