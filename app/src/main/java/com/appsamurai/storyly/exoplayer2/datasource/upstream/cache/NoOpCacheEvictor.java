package com.appsamurai.storyly.exoplayer2.datasource.upstream.cache;

/* JADX INFO: loaded from: classes9.dex */
public final class NoOpCacheEvictor implements CacheEvictor {
    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheEvictor
    public final void onCacheInitialized() {
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache.Listener
    public final void onSpanAdded(Cache cache, CacheSpan cacheSpan) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache.Listener
    public final void onSpanRemoved(Cache cache, CacheSpan cacheSpan) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache.Listener
    public final void onSpanTouched(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheEvictor
    public final void onStartFile(Cache cache, String str, long j, long j2) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheEvictor
    public final boolean requiresCacheSpanTouches() {
        return false;
    }
}
