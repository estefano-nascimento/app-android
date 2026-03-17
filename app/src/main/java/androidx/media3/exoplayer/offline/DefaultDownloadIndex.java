package androidx.media3.exoplayer.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.DatabaseProvider;
import androidx.media3.database.VersionTable;
import androidx.media3.exoplayer.offline.DownloadCursor;
import androidx.media3.exoplayer.offline.DownloadRequest;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultDownloadIndex implements WritableDownloadIndex {
    private static final String IsEnabledMessage = ColorUtils(3, 4);
    private static final String[] IsEnabledMessageCompanion = {"id", "mime_type", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", com.appsamurai.storyly.exoplayer2.core.offline.DownloadService.KEY_STOP_REASON, "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};
    private boolean ColorUtils;
    private final DatabaseProvider ColorUtilsCompanion;
    private final Object FlutterError;
    private final String Messages_gKt;
    private final String ToggleMessageCompanion;

    @Override // androidx.media3.exoplayer.offline.DownloadIndex
    public final Download ColorUtils(String str) throws DatabaseIOException {
        ColorUtilsCompanion();
        try {
            Cursor cursorIsEnabledMessage = IsEnabledMessage("id = ?", new String[]{str});
            try {
                if (cursorIsEnabledMessage.getCount() == 0) {
                    if (cursorIsEnabledMessage == null) {
                        return null;
                    }
                    cursorIsEnabledMessage.close();
                    return null;
                }
                cursorIsEnabledMessage.moveToNext();
                Download downloadColorUtilsCompanion = ColorUtilsCompanion(cursorIsEnabledMessage);
                if (cursorIsEnabledMessage != null) {
                    cursorIsEnabledMessage.close();
                }
                return downloadColorUtilsCompanion;
            } finally {
            }
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
        throw new DatabaseIOException(e);
    }

    @Override // androidx.media3.exoplayer.offline.DownloadIndex
    public final DownloadCursor IsEnabledMessageCompanion(int... iArr) throws DatabaseIOException {
        ColorUtilsCompanion();
        return new DownloadCursorImpl(IsEnabledMessage(ColorUtils(iArr), (String[]) null), (byte) 0);
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    public final void IsEnabledMessageCompanion(Download download) throws DatabaseIOException {
        ColorUtilsCompanion();
        try {
            ColorUtils(download, this.ColorUtilsCompanion.getWritableDatabase());
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    public final void FlutterError(String str) throws DatabaseIOException {
        ColorUtilsCompanion();
        try {
            this.ColorUtilsCompanion.getWritableDatabase().delete(this.Messages_gKt, "id = ?", new String[]{str});
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    public final void IsEnabledMessage() throws DatabaseIOException {
        ColorUtilsCompanion();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.ColorUtilsCompanion.getWritableDatabase().update(this.Messages_gKt, contentValues, "state = 2", null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    public final void ColorUtils() throws DatabaseIOException {
        ColorUtilsCompanion();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.ColorUtilsCompanion.getWritableDatabase().update(this.Messages_gKt, contentValues, null, null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    public final void ColorUtilsCompanion(int i) throws DatabaseIOException {
        ColorUtilsCompanion();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(com.appsamurai.storyly.exoplayer2.core.offline.DownloadService.KEY_STOP_REASON, Integer.valueOf(i));
            this.ColorUtilsCompanion.getWritableDatabase().update(this.Messages_gKt, contentValues, IsEnabledMessage, null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    public final void IsEnabledMessage(String str, int i) throws DatabaseIOException {
        ColorUtilsCompanion();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(com.appsamurai.storyly.exoplayer2.core.offline.DownloadService.KEY_STOP_REASON, Integer.valueOf(i));
            SQLiteDatabase writableDatabase = this.ColorUtilsCompanion.getWritableDatabase();
            String str2 = this.Messages_gKt;
            StringBuilder sb = new StringBuilder();
            sb.append(IsEnabledMessage);
            sb.append(" AND id = ?");
            writableDatabase.update(str2, contentValues, sb.toString(), new String[]{str});
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    private void ColorUtilsCompanion() throws DatabaseIOException {
        synchronized (this.FlutterError) {
            if (this.ColorUtils) {
                return;
            }
            try {
                int iFlutterError = VersionTable.FlutterError(this.ColorUtilsCompanion.getReadableDatabase(), 0, this.ToggleMessageCompanion);
                if (iFlutterError != 3) {
                    SQLiteDatabase writableDatabase = this.ColorUtilsCompanion.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        VersionTable.ColorUtils(writableDatabase, 0, this.ToggleMessageCompanion, 3);
                        List<Download> listIsEnabledMessage = iFlutterError == 2 ? IsEnabledMessage(writableDatabase) : new ArrayList<>();
                        StringBuilder sb = new StringBuilder("DROP TABLE IF EXISTS ");
                        sb.append(this.Messages_gKt);
                        writableDatabase.execSQL(sb.toString());
                        StringBuilder sb2 = new StringBuilder("CREATE TABLE ");
                        sb2.append(this.Messages_gKt);
                        sb2.append(" (id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                        writableDatabase.execSQL(sb2.toString());
                        Iterator<Download> it = listIsEnabledMessage.iterator();
                        while (it.hasNext()) {
                            ColorUtils(it.next(), writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                this.ColorUtils = true;
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }
    }

    private void ColorUtils(Download download, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = download.FlutterError.keySetId == null ? Util.ColorUtilsCompanion : download.FlutterError.keySetId;
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", download.FlutterError.id);
        contentValues.put("mime_type", download.FlutterError.mimeType);
        contentValues.put("uri", download.FlutterError.uri.toString());
        contentValues.put("stream_keys", IsEnabledMessageCompanion(download.FlutterError.streamKeys));
        contentValues.put("custom_cache_key", download.FlutterError.customCacheKey);
        contentValues.put("data", download.FlutterError.data);
        contentValues.put("state", Integer.valueOf(download.ToggleMessageCompanion));
        contentValues.put("start_time_ms", Long.valueOf(download.IsEnabledMessage));
        contentValues.put("update_time_ms", Long.valueOf(download.Messages_gKt));
        contentValues.put("content_length", Long.valueOf(download.IsEnabledMessageCompanion));
        contentValues.put(com.appsamurai.storyly.exoplayer2.core.offline.DownloadService.KEY_STOP_REASON, Integer.valueOf(download.WakelockPlusApiCompanion));
        contentValues.put("failure_reason", Integer.valueOf(download.ColorUtilsCompanion));
        contentValues.put("percent_downloaded", Float.valueOf(download.ColorUtils.ColorUtilsCompanion));
        contentValues.put("bytes_downloaded", Long.valueOf(download.ColorUtils.IsEnabledMessageCompanion));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow(this.Messages_gKt, null, contentValues);
    }

    private List<Download> IsEnabledMessage(SQLiteDatabase sQLiteDatabase) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (!Util.IsEnabledMessageCompanion(sQLiteDatabase, this.Messages_gKt)) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabase.query(this.Messages_gKt, new String[]{"id", "title", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", com.appsamurai.storyly.exoplayer2.core.offline.DownloadService.KEY_STOP_REASON, "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                int i = 0;
                DownloadRequest.Builder builder = new DownloadRequest.Builder((String) Assertions.FlutterError(cursorQuery.getString(0)), Uri.parse((String) Assertions.FlutterError(cursorQuery.getString(2))));
                String string = cursorQuery.getString(1);
                if ("dash".equals(string)) {
                    str = MimeTypes.APPLICATION_MPD;
                } else if ("hls".equals(string)) {
                    str = MimeTypes.APPLICATION_M3U8;
                } else {
                    str = "ss".equals(string) ? MimeTypes.APPLICATION_SS : MimeTypes.VIDEO_UNKNOWN;
                }
                builder.ColorUtils = androidx.media3.common.MimeTypes.ArtificialStackFrames(str);
                builder.IsEnabledMessage = ColorUtilsCompanion(cursorQuery.getString(3));
                builder.FlutterError = cursorQuery.getString(4);
                builder.ColorUtilsCompanion = cursorQuery.getBlob(5);
                DownloadRequest downloadRequestIsEnabledMessage = builder.IsEnabledMessage();
                DownloadProgress downloadProgress = new DownloadProgress();
                downloadProgress.IsEnabledMessageCompanion = cursorQuery.getLong(13);
                downloadProgress.ColorUtilsCompanion = cursorQuery.getFloat(12);
                int i2 = cursorQuery.getInt(6);
                if (i2 == 4) {
                    i = cursorQuery.getInt(11);
                }
                arrayList.add(new Download(downloadRequestIsEnabledMessage, i2, cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9), cursorQuery.getInt(10), i, downloadProgress));
            } finally {
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    private Cursor IsEnabledMessage(String str, String[] strArr) throws DatabaseIOException {
        try {
            return this.ColorUtilsCompanion.getReadableDatabase().query(this.Messages_gKt, IsEnabledMessageCompanion, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    private static String IsEnabledMessageCompanion(List<StreamKey> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            StreamKey streamKey = list.get(i);
            sb.append(streamKey.periodIndex);
            sb.append('.');
            sb.append(streamKey.groupIndex);
            sb.append('.');
            sb.append(streamKey.streamIndex);
            sb.append(',');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    private static String ColorUtils(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb = new StringBuilder("state IN (");
        for (int i = 0; i < iArr.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(iArr[i]);
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Download ColorUtilsCompanion(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        DownloadRequest.Builder builder = new DownloadRequest.Builder((String) Assertions.FlutterError(cursor.getString(0)), Uri.parse((String) Assertions.FlutterError(cursor.getString(2))));
        builder.ColorUtils = androidx.media3.common.MimeTypes.ArtificialStackFrames(cursor.getString(1));
        builder.IsEnabledMessage = ColorUtilsCompanion(cursor.getString(3));
        if (blob.length <= 0) {
            blob = null;
        }
        builder.IsEnabledMessageCompanion = blob;
        builder.FlutterError = cursor.getString(4);
        builder.ColorUtilsCompanion = cursor.getBlob(5);
        DownloadRequest downloadRequestIsEnabledMessage = builder.IsEnabledMessage();
        DownloadProgress downloadProgress = new DownloadProgress();
        downloadProgress.IsEnabledMessageCompanion = cursor.getLong(13);
        downloadProgress.ColorUtilsCompanion = cursor.getFloat(12);
        int i = cursor.getInt(6);
        return new Download(downloadRequestIsEnabledMessage, i, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i == 4 ? cursor.getInt(11) : 0, downloadProgress);
    }

    private static List<StreamKey> ColorUtilsCompanion(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : Util.ColorUtilsCompanion(str, ",")) {
            String[] strArrColorUtilsCompanion = Util.ColorUtilsCompanion(str2, "\\.");
            Assertions.FlutterError(strArrColorUtilsCompanion.length == 3);
            arrayList.add(new StreamKey(Integer.parseInt(strArrColorUtilsCompanion[0]), Integer.parseInt(strArrColorUtilsCompanion[1]), Integer.parseInt(strArrColorUtilsCompanion[2])));
        }
        return arrayList;
    }

    static final class DownloadCursorImpl implements DownloadCursor {
        private final Cursor IsEnabledMessageCompanion;

        /* synthetic */ DownloadCursorImpl(Cursor cursor, byte b) {
            this(cursor);
        }

        private DownloadCursorImpl(Cursor cursor) {
            this.IsEnabledMessageCompanion = cursor;
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        public final Download FlutterError() {
            return DefaultDownloadIndex.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        public final int ColorUtils() {
            return this.IsEnabledMessageCompanion.getPosition();
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        public final boolean FlutterError(int i) {
            return this.IsEnabledMessageCompanion.moveToPosition(i);
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.IsEnabledMessageCompanion.close();
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        public final /* synthetic */ boolean ColorUtilsCompanion() {
            return DownloadCursor.CC.IsEnabledMessageCompanion(this);
        }
    }
}
