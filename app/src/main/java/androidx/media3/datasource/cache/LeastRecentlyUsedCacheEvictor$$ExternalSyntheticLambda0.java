package androidx.media3.datasource.cache;

import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class LeastRecentlyUsedCacheEvictor$$ExternalSyntheticLambda0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return LeastRecentlyUsedCacheEvictor.IsEnabledMessageCompanion((CacheSpan) obj, (CacheSpan) obj2);
    }
}
