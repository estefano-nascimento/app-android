package androidx.media3.datasource.cache;

import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
final class CachedContent {
    final TreeSet<SimpleCacheSpan> ColorUtils;
    public final String ColorUtilsCompanion;
    final ArrayList<Range> FlutterError;
    public final int IsEnabledMessage;
    DefaultContentMetadata IsEnabledMessageCompanion;

    public CachedContent(int i, String str) {
        this(i, str, DefaultContentMetadata.IsEnabledMessage);
    }

    public CachedContent(int i, String str, DefaultContentMetadata defaultContentMetadata) {
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = defaultContentMetadata;
        this.ColorUtils = new TreeSet<>();
        this.FlutterError = new ArrayList<>();
    }

    public final boolean IsEnabledMessageCompanion(long j, long j2) {
        for (int i = 0; i < this.FlutterError.size(); i++) {
            Range range = this.FlutterError.get(i);
            long j3 = range.IsEnabledMessage;
            if (j3 == -1) {
                if (j >= range.FlutterError) {
                    return true;
                }
            } else if (j2 == -1) {
                continue;
            } else {
                long j4 = range.FlutterError;
                if (j4 <= j && j + j2 <= j4 + j3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final SimpleCacheSpan ColorUtils(long j, long j2) {
        SimpleCacheSpan simpleCacheSpanColorUtilsCompanion = SimpleCacheSpan.ColorUtilsCompanion(this.ColorUtilsCompanion, j);
        SimpleCacheSpan simpleCacheSpanFloor = this.ColorUtils.floor(simpleCacheSpanColorUtilsCompanion);
        if (simpleCacheSpanFloor != null && simpleCacheSpanFloor.ToggleMessageCompanion + simpleCacheSpanFloor.IsEnabledMessage > j) {
            return simpleCacheSpanFloor;
        }
        SimpleCacheSpan simpleCacheSpanCeiling = this.ColorUtils.ceiling(simpleCacheSpanColorUtilsCompanion);
        if (simpleCacheSpanCeiling != null) {
            long j3 = simpleCacheSpanCeiling.ToggleMessageCompanion - j;
            j2 = j2 != -1 ? Math.min(j3, j2) : j3;
        }
        return SimpleCacheSpan.FlutterError(this.ColorUtilsCompanion, j, j2);
    }

    public final int hashCode() {
        int i = this.IsEnabledMessage;
        return (((i * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CachedContent cachedContent = (CachedContent) obj;
        return this.IsEnabledMessage == cachedContent.IsEnabledMessage && this.ColorUtilsCompanion.equals(cachedContent.ColorUtilsCompanion) && this.ColorUtils.equals(cachedContent.ColorUtils) && this.IsEnabledMessageCompanion.equals(cachedContent.IsEnabledMessageCompanion);
    }

    static final class Range {
        public final long FlutterError;
        public final long IsEnabledMessage;

        public Range(long j, long j2) {
            this.FlutterError = j;
            this.IsEnabledMessage = j2;
        }
    }
}
