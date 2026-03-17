package com.adobe.marketing.mobile.internal.eventhub.history;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.util.FileUtils;
import com.adobe.marketing.mobile.internal.util.SQLiteDatabaseHelper;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.google.android.gms.actions.SearchIntents;
import com.google.firebase.messaging.Constants;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistoryDatabase;", "Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistoryDatabase;", "<init>", "()V", "", "closeDatabase", "", "hash", Constants.MessagePayloadKeys.FROM, "to", "", "delete", "(JJJ)I", "timestampMS", "", "insert", "(JJ)Z", "openDatabase", "Ljava/io/File;", "openOrMigrateEventHistoryDatabaseFile", "()Ljava/io/File;", "Lcom/adobe/marketing/mobile/EventHistoryResult;", SearchIntents.EXTRA_QUERY, "(JJJ)Lcom/adobe/marketing/mobile/EventHistoryResult;", "Landroid/database/sqlite/SQLiteDatabase;", "database", "Landroid/database/sqlite/SQLiteDatabase;", "databaseFile", "Ljava/io/File;", "", "dbMutex", "Ljava/lang/Object;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AndroidEventHistoryDatabase implements EventHistoryDatabase {
    private static final String COLUMN_HASH = "eventHash";
    private static final String COLUMN_TIMESTAMP = "timestamp";
    private static final String DATABASE_NAME = "com.adobe.module.core.eventhistory";
    private static final String DATABASE_NAME_1X = "EventHistory";
    private static final String LOG_TAG = "AndroidEventHistoryDatabase";
    private static final String QUERY_COUNT = "count";
    private static final int QUERY_COUNT_INDEX = 0;
    private static final String QUERY_NEWEST = "newest";
    private static final int QUERY_NEWEST_INDEX = 2;
    private static final String QUERY_OLDEST = "oldest";
    private static final int QUERY_OLDEST_INDEX = 1;
    private static final String TABLE_NAME = "Events";
    private SQLiteDatabase database;
    private final File databaseFile;
    private final Object dbMutex;

    public AndroidEventHistoryDatabase() throws EventHistoryDatabaseCreationException {
        Object obj = new Object();
        this.dbMutex = obj;
        File fileOpenOrMigrateEventHistoryDatabaseFile = openOrMigrateEventHistoryDatabaseFile();
        this.databaseFile = fileOpenOrMigrateEventHistoryDatabaseFile;
        synchronized (obj) {
            if (!SQLiteDatabaseHelper.createTableIfNotExist(fileOpenOrMigrateEventHistoryDatabaseFile.getPath(), "CREATE TABLE IF NOT EXISTS Events (eventHash INTEGER, timestamp INTEGER);")) {
                throw new EventHistoryDatabaseCreationException("An error occurred while creating the Events table in the Android Event History database.");
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final File openOrMigrateEventHistoryDatabaseFile() throws EventHistoryDatabaseCreationException {
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            throw new EventHistoryDatabaseCreationException("Failed to create/open database com.adobe.module.core.eventhistory, error message: ApplicationContext is null");
        }
        File databasePath = applicationContext.getDatabasePath(DATABASE_NAME);
        if (databasePath.exists()) {
            Intrinsics.checkNotNullExpressionValue(databasePath, "");
            return databasePath;
        }
        File applicationCacheDir = ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir();
        if (applicationCacheDir == null) {
            Intrinsics.checkNotNullExpressionValue(databasePath, "");
            return databasePath;
        }
        try {
            File file = new File(applicationCacheDir, DATABASE_NAME_1X);
            if (file.exists()) {
                Intrinsics.checkNotNullExpressionValue(databasePath, "");
                FileUtils.moveFile(file, databasePath);
                Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Successfully moved database EventHistory from cache directory to database directory", new Object[0]);
            }
        } catch (Exception unused) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Failed to move database EventHistory from cache directory to database directory", new Object[0]);
        }
        Intrinsics.checkNotNullExpressionValue(databasePath, "");
        return databasePath;
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistoryDatabase
    public final boolean insert(long hash, long timestampMS) {
        boolean z;
        synchronized (this.dbMutex) {
            try {
                try {
                    openDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(COLUMN_HASH, Long.valueOf(hash));
                    contentValues.put("timestamp", Long.valueOf(timestampMS));
                    SQLiteDatabase sQLiteDatabase = this.database;
                    z = (sQLiteDatabase != null ? sQLiteDatabase.insert(TABLE_NAME, null, contentValues) : -1L) > 0;
                } finally {
                    closeDatabase();
                }
            } catch (Exception e) {
                Object[] objArr = new Object[1];
                objArr[0] = e.getLocalizedMessage() != null ? e.getLocalizedMessage() : e.getMessage();
                Log.warning(CoreConstants.LOG_TAG, LOG_TAG, "Failed to insert rows into the table (%s)", objArr);
                return false;
            }
        }
        return z;
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistoryDatabase
    public final EventHistoryResult query(long hash, long from, long to) {
        synchronized (this.dbMutex) {
            try {
                openDatabase();
                String[] strArr = {String.valueOf(hash), String.valueOf(from), String.valueOf(to)};
                SQLiteDatabase sQLiteDatabase = this.database;
                Cursor cursorRawQuery = sQLiteDatabase != null ? sQLiteDatabase.rawQuery("SELECT COUNT(*) as count, min(timestamp) as oldest, max(timestamp) as newest FROM Events WHERE eventHash = ? AND timestamp >= ? AND timestamp <= ?", strArr) : null;
                if (cursorRawQuery == null) {
                    return new EventHistoryResult(-1, null, null, 6, null);
                }
                Intrinsics.checkNotNullExpressionValue(cursorRawQuery, "");
                Cursor cursor = cursorRawQuery;
                try {
                    cursorRawQuery.moveToFirst();
                    int i = cursorRawQuery.getInt(0);
                    if (i == 0) {
                        EventHistoryResult eventHistoryResult = new EventHistoryResult(0, null, null, 6, null);
                        CloseableKt.closeFinally(cursor, null);
                        return eventHistoryResult;
                    }
                    EventHistoryResult eventHistoryResult2 = new EventHistoryResult(i, Long.valueOf(cursorRawQuery.getLong(1)), Long.valueOf(cursorRawQuery.getLong(2)));
                    CloseableKt.closeFinally(cursor, null);
                    return eventHistoryResult2;
                } finally {
                }
            } catch (Exception e) {
                Object[] objArr = new Object[1];
                objArr[0] = e.getLocalizedMessage() != null ? e.getLocalizedMessage() : e.getMessage();
                Log.warning(CoreConstants.LOG_TAG, LOG_TAG, "Failed to execute query (%s)", objArr);
                return new EventHistoryResult(-1, null, null, 6, null);
            } finally {
                closeDatabase();
            }
        }
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistoryDatabase
    public final int delete(long hash, long from, long to) {
        int iDelete;
        synchronized (this.dbMutex) {
            try {
                try {
                    openDatabase();
                    String[] strArr = {String.valueOf(hash), String.valueOf(from), String.valueOf(to)};
                    SQLiteDatabase sQLiteDatabase = this.database;
                    iDelete = sQLiteDatabase != null ? sQLiteDatabase.delete(TABLE_NAME, "eventHash = ? AND timestamp >= ? AND timestamp <= ?", strArr) : -1;
                    StringBuilder sb = new StringBuilder("Count of rows deleted in table Events are ");
                    sb.append(iDelete);
                    Log.trace(CoreConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
                } finally {
                    closeDatabase();
                }
            } catch (Exception e) {
                Object[] objArr = new Object[1];
                objArr[0] = e.getLocalizedMessage() != null ? e.getLocalizedMessage() : e.getMessage();
                Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Failed to delete table rows (%s)", objArr);
                return -1;
            }
        }
        return iDelete;
    }

    private final void openDatabase() {
        this.database = SQLiteDatabaseHelper.openDatabase(this.databaseFile.getPath(), SQLiteDatabaseHelper.DatabaseOpenMode.READ_WRITE);
    }

    private final void closeDatabase() {
        SQLiteDatabaseHelper.closeDatabase(this.database);
        this.database = null;
    }
}
