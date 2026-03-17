package androidx.camera.core.internal.utils;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import androidx.camera.core.Logger;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoUtil {
    private VideoUtil() {
    }

    public static String ColorUtils(ContentResolver contentResolver, Uri uri) throws Throwable {
        Throwable th;
        Cursor cursor;
        RuntimeException e;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uri, new String[]{"_data"}, null, null, null);
                cursor = (Cursor) Preconditions.IsEnabledMessage(cursorQuery);
                try {
                    int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_data");
                    cursor.moveToFirst();
                    String string = cursor.getString(columnIndexOrThrow);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return string;
                } catch (RuntimeException e2) {
                    e = e2;
                    cursorQuery = cursor;
                    uri.toString();
                    e.toString();
                    Logger.FlutterError();
                    if (cursorQuery == null) {
                        return "";
                    }
                    cursorQuery.close();
                    return "";
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = cursorQuery;
            }
        } catch (RuntimeException e3) {
            e = e3;
        }
    }
}
