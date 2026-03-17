package androidx.media3.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Util;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class VersionTable {
    static {
        MediaLibraryInfo.FlutterError("media3.database");
    }

    private VersionTable() {
    }

    public static void ColorUtils(SQLiteDatabase sQLiteDatabase, int i, String str, int i2) throws DatabaseIOException {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i));
            contentValues.put("instance_uid", str);
            contentValues.put(EventHubConstants.EventDataKeys.VERSION, Integer.valueOf(i2));
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public static void ColorUtils(SQLiteDatabase sQLiteDatabase, String str) throws DatabaseIOException {
        try {
            if (Util.IsEnabledMessageCompanion(sQLiteDatabase, "ExoPlayerVersions")) {
                sQLiteDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public static int FlutterError(SQLiteDatabase sQLiteDatabase, int i, String str) throws DatabaseIOException {
        try {
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
        if (!Util.IsEnabledMessageCompanion(sQLiteDatabase, "ExoPlayerVersions")) {
            return -1;
        }
        Cursor cursorQuery = sQLiteDatabase.query("ExoPlayerVersions", new String[]{EventHubConstants.EventDataKeys.VERSION}, "feature = ? AND instance_uid = ?", new String[]{Integer.toString(i), str}, null, null, null);
        try {
            if (cursorQuery.getCount() == 0) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return -1;
            }
            cursorQuery.moveToNext();
            int i2 = cursorQuery.getInt(0);
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return i2;
        } finally {
        }
        throw new DatabaseIOException(e);
    }
}
