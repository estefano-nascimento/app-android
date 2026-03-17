package com.microsoft.appcenter.utils.storage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQueryBuilder;
import com.microsoft.appcenter.utils.AppCenterLog;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public class DatabaseManager implements Closeable {
    private long ColorUtils;
    final ErrorListener ColorUtilsCompanion;
    Map<Long, ContentValues> FlutterError;
    private final Context IsEnabledMessage;
    private final String IsEnabledMessageCompanion;
    private final String Messages_gKt;
    private final int ToggleMessage;
    private final ContentValues WakelockPlusApi;
    private SQLiteOpenHelper WakelockPlusApiCompanion;

    interface ErrorListener {
        void IsEnabledMessage(String str, RuntimeException runtimeException);
    }

    DatabaseManager(Context context, String str, String str2, int i, ContentValues contentValues, int i2, ErrorListener errorListener) {
        this.IsEnabledMessage = context;
        this.IsEnabledMessageCompanion = str;
        this.Messages_gKt = str2;
        this.WakelockPlusApi = contentValues;
        this.ToggleMessage = i2;
        this.ColorUtilsCompanion = errorListener;
        this.WakelockPlusApiCompanion = new SQLiteOpenHelper(context, str, i) { // from class: com.microsoft.appcenter.utils.storage.DatabaseManager.1
            @Override // android.database.sqlite.SQLiteOpenHelper
            public void onCreate(SQLiteDatabase sQLiteDatabase) {
                StringBuilder sb = new StringBuilder("CREATE TABLE `");
                sb.append(DatabaseManager.this.Messages_gKt);
                sb.append("` (oid INTEGER PRIMARY KEY AUTOINCREMENT");
                for (Map.Entry<String, Object> entry : DatabaseManager.this.WakelockPlusApi.valueSet()) {
                    sb.append(", `");
                    sb.append(entry.getKey());
                    sb.append("` ");
                    Object value = entry.getValue();
                    if ((value instanceof Double) || (value instanceof Float)) {
                        sb.append("REAL");
                    } else if ((value instanceof Number) || (value instanceof Boolean)) {
                        sb.append("INTEGER");
                    } else if (value instanceof byte[]) {
                        sb.append("BLOB");
                    } else {
                        sb.append("TEXT");
                    }
                }
                sb.append(");");
                sQLiteDatabase.execSQL(sb.toString());
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
                StringBuilder sb = new StringBuilder("DROP TABLE `");
                sb.append(DatabaseManager.this.Messages_gKt);
                sb.append("`");
                sQLiteDatabase.execSQL(sb.toString());
                onCreate(sQLiteDatabase);
            }
        };
    }

    public final long IsEnabledMessageCompanion(ContentValues contentValues) {
        if (this.FlutterError == null) {
            try {
                long jInsertOrThrow = ColorUtils().insertOrThrow(this.Messages_gKt, null, contentValues);
                if (this.ToggleMessage < FlutterError() && this.ToggleMessage > 0) {
                    Cursor cursorIsEnabledMessageCompanion = IsEnabledMessageCompanion(null, null, true);
                    cursorIsEnabledMessageCompanion.moveToNext();
                    IsEnabledMessage("oid", Long.valueOf(cursorIsEnabledMessageCompanion.getLong(0)));
                    cursorIsEnabledMessageCompanion.close();
                }
                return jInsertOrThrow;
            } catch (RuntimeException e) {
                this.FlutterError = new AnonymousClass2();
                ErrorListener errorListener = this.ColorUtilsCompanion;
                if (errorListener != null) {
                    errorListener.IsEnabledMessage("put", e);
                }
            }
        }
        contentValues.put("oid", Long.valueOf(this.ColorUtils));
        this.FlutterError.put(Long.valueOf(this.ColorUtils), contentValues);
        long j = this.ColorUtils;
        this.ColorUtils = 1 + j;
        return j;
    }

    public final void IsEnabledMessage(String str, Object obj) {
        if (this.FlutterError == null) {
            try {
                SQLiteDatabase sQLiteDatabaseColorUtils = ColorUtils();
                String str2 = this.Messages_gKt;
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(" = ?");
                sQLiteDatabaseColorUtils.delete(str2, sb.toString(), new String[]{String.valueOf(obj)});
                return;
            } catch (RuntimeException e) {
                this.FlutterError = new AnonymousClass2();
                ErrorListener errorListener = this.ColorUtilsCompanion;
                if (errorListener != null) {
                    errorListener.IsEnabledMessage("delete", e);
                    return;
                }
                return;
            }
        }
        if ("oid".equals(str)) {
            if (obj == null || !(obj instanceof Number)) {
                throw new IllegalArgumentException("Primary key should be a number type and cannot be null");
            }
            this.FlutterError.remove(Long.valueOf(((Number) obj).longValue()));
            return;
        }
        Iterator<Map.Entry<Long, ContentValues>> it = this.FlutterError.entrySet().iterator();
        while (it.hasNext()) {
            Object obj2 = it.next().getValue().get(str);
            if (obj2 != null && obj2.equals(obj)) {
                it.remove();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Map<Long, ContentValues> map = this.FlutterError;
        if (map == null) {
            try {
                ColorUtils().close();
                return;
            } catch (RuntimeException e) {
                this.FlutterError = new AnonymousClass2();
                ErrorListener errorListener = this.ColorUtilsCompanion;
                if (errorListener != null) {
                    errorListener.IsEnabledMessage("close", e);
                    return;
                }
                return;
            }
        }
        map.clear();
        this.FlutterError = null;
    }

    private long FlutterError() {
        if (this.FlutterError == null) {
            try {
                return DatabaseUtils.queryNumEntries(ColorUtils(), this.Messages_gKt);
            } catch (RuntimeException e) {
                this.FlutterError = new AnonymousClass2();
                ErrorListener errorListener = this.ColorUtilsCompanion;
                if (errorListener != null) {
                    errorListener.IsEnabledMessage("count", e);
                }
            }
        }
        return this.FlutterError.size();
    }

    final Cursor IsEnabledMessageCompanion(String str, Object obj, boolean z) throws RuntimeException {
        String[] strArr;
        SQLiteQueryBuilder sQLiteQueryBuilderIsEnabledMessage = SQLiteUtils.IsEnabledMessage();
        sQLiteQueryBuilderIsEnabledMessage.setTables(this.Messages_gKt);
        if (str == null) {
            strArr = null;
        } else if (obj == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" IS NULL");
            sQLiteQueryBuilderIsEnabledMessage.appendWhere(sb.toString());
            strArr = null;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(" = ?");
            sQLiteQueryBuilderIsEnabledMessage.appendWhere(sb2.toString());
            strArr = new String[]{String.valueOf(obj.toString())};
        }
        return sQLiteQueryBuilderIsEnabledMessage.query(ColorUtils(), z ? new String[]{"oid"} : null, null, strArr, null, null, "oid");
    }

    private SQLiteDatabase ColorUtils() throws RuntimeException {
        try {
            return this.WakelockPlusApiCompanion.getWritableDatabase();
        } catch (RuntimeException unused) {
            this.IsEnabledMessage.deleteDatabase(this.IsEnabledMessageCompanion);
            return this.WakelockPlusApiCompanion.getWritableDatabase();
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.utils.storage.DatabaseManager$2, reason: invalid class name */
    class AnonymousClass2 extends LinkedHashMap<Long, ContentValues> {
        AnonymousClass2() {
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Long, ContentValues> entry) {
            return DatabaseManager.this.ToggleMessage < size() && DatabaseManager.this.ToggleMessage > 0;
        }
    }

    public class Scanner implements Iterable<ContentValues>, Closeable {
        private final String ColorUtils;
        private final boolean ColorUtilsCompanion;
        private Cursor IsEnabledMessage;
        private final Object IsEnabledMessageCompanion;

        public /* synthetic */ Scanner(DatabaseManager databaseManager, String str, Object obj, boolean z, byte b) {
            this(str, obj, z);
        }

        static /* synthetic */ Cursor ColorUtilsCompanion(Scanner scanner) {
            scanner.IsEnabledMessage = null;
            return null;
        }

        private Scanner(String str, Object obj, boolean z) {
            this.ColorUtils = str;
            this.IsEnabledMessageCompanion = obj;
            this.ColorUtilsCompanion = z;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Cursor cursor = this.IsEnabledMessage;
            if (cursor != null) {
                try {
                    cursor.close();
                    this.IsEnabledMessage = null;
                } catch (RuntimeException e) {
                    DatabaseManager databaseManager = DatabaseManager.this;
                    databaseManager.FlutterError = databaseManager.new AnonymousClass2();
                    ErrorListener errorListener = databaseManager.ColorUtilsCompanion;
                    if (errorListener != null) {
                        errorListener.IsEnabledMessage("scan.close", e);
                    }
                }
            }
        }

        @Override // java.lang.Iterable
        public Iterator<ContentValues> iterator() {
            if (DatabaseManager.this.FlutterError == null) {
                try {
                    close();
                    this.IsEnabledMessage = DatabaseManager.this.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
                    return new Iterator<ContentValues>() { // from class: com.microsoft.appcenter.utils.storage.DatabaseManager.Scanner.1
                        Boolean IsEnabledMessageCompanion;

                        @Override // java.util.Iterator
                        public boolean hasNext() {
                            if (this.IsEnabledMessageCompanion == null) {
                                try {
                                    this.IsEnabledMessageCompanion = Boolean.valueOf(Scanner.this.IsEnabledMessage.moveToNext());
                                } catch (RuntimeException e) {
                                    this.IsEnabledMessageCompanion = Boolean.FALSE;
                                    try {
                                        Scanner.this.IsEnabledMessage.close();
                                    } catch (RuntimeException unused) {
                                        AppCenterLog.WakelockPlusApi();
                                    }
                                    Scanner.ColorUtilsCompanion(Scanner.this);
                                    DatabaseManager databaseManager = DatabaseManager.this;
                                    databaseManager.FlutterError = databaseManager.new AnonymousClass2();
                                    ErrorListener errorListener = databaseManager.ColorUtilsCompanion;
                                    if (errorListener != null) {
                                        errorListener.IsEnabledMessage("scan.hasNext", e);
                                    }
                                }
                            }
                            return this.IsEnabledMessageCompanion.booleanValue();
                        }

                        @Override // java.util.Iterator
                        public void remove() {
                            throw new UnsupportedOperationException();
                        }

                        @Override // java.util.Iterator
                        public /* synthetic */ ContentValues next() {
                            if (hasNext()) {
                                this.IsEnabledMessageCompanion = null;
                                return DatabaseManager.ColorUtilsCompanion(Scanner.this.IsEnabledMessage, DatabaseManager.this.WakelockPlusApi);
                            }
                            throw new NoSuchElementException();
                        }
                    };
                } catch (RuntimeException e) {
                    DatabaseManager databaseManager = DatabaseManager.this;
                    databaseManager.FlutterError = databaseManager.new AnonymousClass2();
                    ErrorListener errorListener = databaseManager.ColorUtilsCompanion;
                    if (errorListener != null) {
                        errorListener.IsEnabledMessage("scan.iterator", e);
                    }
                }
            }
            return new Iterator<ContentValues>() { // from class: com.microsoft.appcenter.utils.storage.DatabaseManager.Scanner.2
                final Iterator<ContentValues> ColorUtils;
                boolean FlutterError;
                ContentValues IsEnabledMessageCompanion;

                {
                    this.ColorUtils = DatabaseManager.this.FlutterError.values().iterator();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (!this.FlutterError) {
                        this.IsEnabledMessageCompanion = null;
                        while (this.ColorUtils.hasNext()) {
                            ContentValues next = this.ColorUtils.next();
                            Object obj = next.get(Scanner.this.ColorUtils);
                            if (Scanner.this.ColorUtils == null || ((Scanner.this.IsEnabledMessageCompanion != null && Scanner.this.IsEnabledMessageCompanion.equals(obj)) || (Scanner.this.IsEnabledMessageCompanion == null && obj == null))) {
                                this.IsEnabledMessageCompanion = next;
                                break;
                            }
                        }
                        this.FlutterError = true;
                    }
                    return this.IsEnabledMessageCompanion != null;
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Iterator
                public /* synthetic */ ContentValues next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    this.FlutterError = false;
                    return this.IsEnabledMessageCompanion;
                }
            };
        }

        public final int IsEnabledMessageCompanion() {
            if (DatabaseManager.this.FlutterError == null) {
                try {
                    if (this.IsEnabledMessage == null) {
                        this.IsEnabledMessage = DatabaseManager.this.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
                    }
                    return this.IsEnabledMessage.getCount();
                } catch (RuntimeException e) {
                    DatabaseManager databaseManager = DatabaseManager.this;
                    databaseManager.FlutterError = databaseManager.new AnonymousClass2();
                    ErrorListener errorListener = databaseManager.ColorUtilsCompanion;
                    if (errorListener != null) {
                        errorListener.IsEnabledMessage("scan.count", e);
                    }
                }
            }
            Iterator<ContentValues> it = iterator();
            int i = 0;
            while (it.hasNext()) {
                i++;
                it.next();
            }
            return i;
        }
    }

    static /* synthetic */ ContentValues ColorUtilsCompanion(Cursor cursor, ContentValues contentValues) {
        ContentValues contentValues2 = new ContentValues();
        for (int i = 0; i < cursor.getColumnCount(); i++) {
            if (!cursor.isNull(i)) {
                String columnName = cursor.getColumnName(i);
                if (columnName.equals("oid")) {
                    contentValues2.put(columnName, Long.valueOf(cursor.getLong(i)));
                } else {
                    Object obj = contentValues.get(columnName);
                    if (obj instanceof byte[]) {
                        contentValues2.put(columnName, cursor.getBlob(i));
                    } else if (obj instanceof Double) {
                        contentValues2.put(columnName, Double.valueOf(cursor.getDouble(i)));
                    } else if (obj instanceof Float) {
                        contentValues2.put(columnName, Float.valueOf(cursor.getFloat(i)));
                    } else if (obj instanceof Integer) {
                        contentValues2.put(columnName, Integer.valueOf(cursor.getInt(i)));
                    } else if (obj instanceof Long) {
                        contentValues2.put(columnName, Long.valueOf(cursor.getLong(i)));
                    } else if (obj instanceof Short) {
                        contentValues2.put(columnName, Short.valueOf(cursor.getShort(i)));
                    } else if (obj instanceof Boolean) {
                        contentValues2.put(columnName, Boolean.valueOf(cursor.getInt(i) == 1));
                    } else {
                        contentValues2.put(columnName, cursor.getString(i));
                    }
                }
            }
        }
        return contentValues2;
    }
}
