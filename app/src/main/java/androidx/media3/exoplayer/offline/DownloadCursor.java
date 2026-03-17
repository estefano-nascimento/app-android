package androidx.media3.exoplayer.offline;

import java.io.Closeable;

/* JADX INFO: loaded from: classes6.dex */
public interface DownloadCursor extends Closeable {
    int ColorUtils();

    boolean ColorUtilsCompanion();

    Download FlutterError();

    boolean FlutterError(int i);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.DownloadCursor$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean IsEnabledMessageCompanion(DownloadCursor downloadCursor) {
            return downloadCursor.FlutterError(downloadCursor.ColorUtils() + 1);
        }
    }
}
