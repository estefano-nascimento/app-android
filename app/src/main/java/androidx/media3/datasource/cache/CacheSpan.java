package androidx.media3.datasource.cache;

import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class CacheSpan implements Comparable<CacheSpan> {
    public final File ColorUtils;
    public final String ColorUtilsCompanion;
    public final long FlutterError;
    public final long IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;
    public final long ToggleMessageCompanion;

    public CacheSpan(String str, long j, long j2, long j3, File file) {
        this.ColorUtilsCompanion = str;
        this.ToggleMessageCompanion = j;
        this.IsEnabledMessage = j2;
        this.IsEnabledMessageCompanion = file != null;
        this.ColorUtils = file;
        this.FlutterError = j3;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final int compareTo(CacheSpan cacheSpan) {
        if (!this.ColorUtilsCompanion.equals(cacheSpan.ColorUtilsCompanion)) {
            return this.ColorUtilsCompanion.compareTo(cacheSpan.ColorUtilsCompanion);
        }
        long j = this.ToggleMessageCompanion - cacheSpan.ToggleMessageCompanion;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", ");
        sb.append(this.IsEnabledMessage);
        sb.append("]");
        return sb.toString();
    }
}
