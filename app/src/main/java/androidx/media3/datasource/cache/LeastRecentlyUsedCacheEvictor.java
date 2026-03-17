package androidx.media3.datasource.cache;

import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor {
    private long ColorUtilsCompanion;
    private final long FlutterError;
    private final TreeSet<CacheSpan> IsEnabledMessageCompanion;

    @Override // androidx.media3.datasource.cache.CacheEvictor
    public final void ColorUtils(Cache cache, long j) {
        if (j != -1) {
            IsEnabledMessage(cache, j);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    public final void IsEnabledMessage(Cache cache, CacheSpan cacheSpan) {
        this.IsEnabledMessageCompanion.add(cacheSpan);
        this.ColorUtilsCompanion += cacheSpan.IsEnabledMessage;
        IsEnabledMessage(cache, 0L);
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    public final void ColorUtils(CacheSpan cacheSpan) {
        this.IsEnabledMessageCompanion.remove(cacheSpan);
        this.ColorUtilsCompanion -= cacheSpan.IsEnabledMessage;
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    public final void ColorUtils(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
        this.IsEnabledMessageCompanion.remove(cacheSpan);
        this.ColorUtilsCompanion -= cacheSpan.IsEnabledMessage;
        this.IsEnabledMessageCompanion.add(cacheSpan2);
        this.ColorUtilsCompanion += cacheSpan2.IsEnabledMessage;
        IsEnabledMessage(cache, 0L);
    }

    private void IsEnabledMessage(Cache cache, long j) {
        while (this.ColorUtilsCompanion + j > this.FlutterError && !this.IsEnabledMessageCompanion.isEmpty()) {
            cache.IsEnabledMessage(this.IsEnabledMessageCompanion.first());
        }
    }

    public static /* synthetic */ int IsEnabledMessageCompanion(CacheSpan cacheSpan, CacheSpan cacheSpan2) {
        if (cacheSpan.FlutterError - cacheSpan2.FlutterError == 0) {
            return cacheSpan.compareTo(cacheSpan2);
        }
        return cacheSpan.FlutterError < cacheSpan2.FlutterError ? -1 : 1;
    }
}
