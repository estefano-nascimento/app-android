package com.appsamurai.storyly.exoplayer2.datasource.upstream.cache;

import com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSpec;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheKeyFactory;

/* JADX INFO: loaded from: classes4.dex */
public interface CacheKeyFactory {
    public static final CacheKeyFactory DEFAULT = new CacheKeyFactory() { // from class: com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheKeyFactory$$ExternalSyntheticLambda0
        @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheKeyFactory
        public final String buildCacheKey(DataSpec dataSpec) {
            return CacheKeyFactory.CC.lambda$static$0(dataSpec);
        }
    };

    String buildCacheKey(DataSpec dataSpec);

    /* JADX INFO: renamed from: com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheKeyFactory$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ String lambda$static$0(DataSpec dataSpec) {
            return dataSpec.key != null ? dataSpec.key : dataSpec.uri.toString();
        }

        static {
            CacheKeyFactory cacheKeyFactory = CacheKeyFactory.DEFAULT;
        }
    }
}
