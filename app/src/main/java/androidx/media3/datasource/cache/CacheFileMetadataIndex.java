package androidx.media3.datasource.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.util.Assertions;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.DatabaseProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class CacheFileMetadataIndex {
    private static final String[] IsEnabledMessageCompanion = {"name", "length", "last_touch_timestamp"};
    String FlutterError;
    final DatabaseProvider IsEnabledMessage;

    public final Map<String, CacheFileMetadata> IsEnabledMessage() throws DatabaseIOException {
        try {
            Assertions.FlutterError(this.FlutterError);
            Cursor cursorQuery = this.IsEnabledMessage.getReadableDatabase().query(this.FlutterError, IsEnabledMessageCompanion, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    map.put((String) Assertions.FlutterError(cursorQuery.getString(0)), new CacheFileMetadata(cursorQuery.getLong(1), cursorQuery.getLong(2)));
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return map;
            } finally {
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public final void IsEnabledMessageCompanion(String str, long j, long j2) throws DatabaseIOException {
        Assertions.FlutterError(this.FlutterError);
        try {
            SQLiteDatabase writableDatabase = this.IsEnabledMessage.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow(this.FlutterError, null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }
}
