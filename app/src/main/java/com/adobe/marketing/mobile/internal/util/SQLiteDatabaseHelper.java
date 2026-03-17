package com.adobe.marketing.mobile.internal.util;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class SQLiteDatabaseHelper {
    private static final String LOG_PREFIX = "SQLiteDatabaseHelper";

    private SQLiteDatabaseHelper() {
    }

    public static boolean createTableIfNotExist(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        try {
            sQLiteDatabaseOpenDatabase = openDatabase(str, DatabaseOpenMode.READ_WRITE);
            sQLiteDatabaseOpenDatabase.execSQL(str2);
            return true;
        } catch (SQLiteException e) {
            Log.warning(CoreConstants.LOG_TAG, LOG_PREFIX, String.format("createTableIfNotExists - Error in creating/accessing database (%s).Error: (%s)", str, e.getMessage()), new Object[0]);
            return false;
        } finally {
            closeDatabase(sQLiteDatabaseOpenDatabase);
        }
    }

    public static int getTableSize(String str, String str2) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        try {
            sQLiteDatabaseOpenDatabase = openDatabase(str, DatabaseOpenMode.READ_ONLY);
            StringBuilder sb = new StringBuilder("Select Count (*) from ");
            sb.append(str2);
            return (int) sQLiteDatabaseOpenDatabase.compileStatement(sb.toString()).simpleQueryForLong();
        } catch (SQLiteException e) {
            Log.warning(CoreConstants.LOG_TAG, LOG_PREFIX, String.format("getTableSize - Error in querying table(%s) size from database(%s).Returning 0. Error: (%s)", str2, str, e.getMessage()), new Object[0]);
            return 0;
        } finally {
            closeDatabase(sQLiteDatabaseOpenDatabase);
        }
    }

    public static boolean clearTable(String str, String str2) throws Throwable {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseOpenDatabase = openDatabase(str, DatabaseOpenMode.READ_WRITE);
                try {
                    sQLiteDatabaseOpenDatabase.delete(str2, "1", null);
                    closeDatabase(sQLiteDatabaseOpenDatabase);
                    return true;
                } catch (SQLiteException e) {
                    e = e;
                    sQLiteDatabase = sQLiteDatabaseOpenDatabase;
                    Log.warning(CoreConstants.LOG_TAG, LOG_PREFIX, String.format("clearTable - Error in clearing table(%s) from database(%s).Returning false. Error: (%s)", str2, str, e.getMessage()), new Object[0]);
                    closeDatabase(sQLiteDatabase);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    sQLiteDatabase = sQLiteDatabaseOpenDatabase;
                    closeDatabase(sQLiteDatabase);
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static SQLiteDatabase openDatabase(String str, DatabaseOpenMode databaseOpenMode) throws SQLiteException {
        if (str == null || str.isEmpty()) {
            Log.debug(CoreConstants.LOG_TAG, LOG_PREFIX, "openDatabase - Failed to open database - filepath is null or empty", new Object[0]);
            throw new SQLiteException("Invalid database path. Database path is null or empty.");
        }
        try {
            File parentFile = new File(str).getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                Log.debug(CoreConstants.LOG_TAG, LOG_PREFIX, "openDatabase - Creating parent directory (%s)", parentFile.getPath());
                parentFile.mkdirs();
            }
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(str, null, databaseOpenMode.mode | 268435472);
            Log.trace(CoreConstants.LOG_TAG, LOG_PREFIX, String.format("openDatabase - Successfully opened the database at path (%s)", str), new Object[0]);
            return sQLiteDatabaseOpenDatabase;
        } catch (Exception unused) {
            Log.debug(CoreConstants.LOG_TAG, LOG_PREFIX, "openDatabase - Failed to create parent directory for path (%s)", str);
            throw new SQLiteException("Invalid database path. Unable to create parent directory for database.");
        }
    }

    public static void closeDatabase(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            Log.debug(CoreConstants.LOG_TAG, LOG_PREFIX, "closeDatabase - Unable to close database, database passed is null.", new Object[0]);
        } else {
            sQLiteDatabase.close();
            Log.trace(CoreConstants.LOG_TAG, LOG_PREFIX, "closeDatabase - Successfully closed the database.", new Object[0]);
        }
    }

    public static boolean process(String str, DatabaseOpenMode databaseOpenMode, DatabaseProcessing databaseProcessing) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        try {
            try {
                sQLiteDatabaseOpenDatabase = openDatabase(str, databaseOpenMode);
                boolean zExecute = databaseProcessing.execute(sQLiteDatabaseOpenDatabase);
                if (sQLiteDatabaseOpenDatabase != null) {
                    closeDatabase(sQLiteDatabaseOpenDatabase);
                }
                return zExecute;
            } catch (Exception e) {
                Log.warning(CoreConstants.LOG_TAG, LOG_PREFIX, "Failed to open database (%s). Error: %s", str, e.getLocalizedMessage());
                if (sQLiteDatabaseOpenDatabase != null) {
                    closeDatabase(sQLiteDatabaseOpenDatabase);
                }
                return false;
            }
        } catch (Throwable th) {
            if (sQLiteDatabaseOpenDatabase != null) {
                closeDatabase(sQLiteDatabaseOpenDatabase);
            }
            throw th;
        }
    }

    public enum DatabaseOpenMode {
        READ_ONLY(1),
        READ_WRITE(0);

        final int mode;

        DatabaseOpenMode(int i) {
            this.mode = i;
        }
    }
}
