package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.engine.cache.DiskCache;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class DiskLruCacheFactory implements DiskCache.Factory {
    private final CacheDirectoryGetter ColorUtils;
    private final long IsEnabledMessage = 262144000;

    public interface CacheDirectoryGetter {
        File ColorUtilsCompanion();
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.DiskLruCacheFactory$1, reason: invalid class name */
    class AnonymousClass1 implements CacheDirectoryGetter {
        final /* synthetic */ String ColorUtilsCompanion;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        public final File ColorUtilsCompanion() {
            return new File(this.ColorUtilsCompanion);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.DiskLruCacheFactory$2, reason: invalid class name */
    class AnonymousClass2 implements CacheDirectoryGetter {
        final /* synthetic */ String ColorUtils;
        final /* synthetic */ String IsEnabledMessage;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        public final File ColorUtilsCompanion() {
            return new File(this.IsEnabledMessage, this.ColorUtils);
        }
    }

    public DiskLruCacheFactory(CacheDirectoryGetter cacheDirectoryGetter, long j) {
        this.ColorUtils = cacheDirectoryGetter;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache.Factory
    public final DiskCache ColorUtils() {
        File fileColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        if (fileColorUtilsCompanion == null) {
            return null;
        }
        if (fileColorUtilsCompanion.mkdirs() || (fileColorUtilsCompanion.exists() && fileColorUtilsCompanion.isDirectory())) {
            return DiskLruCacheWrapper.ColorUtils(fileColorUtilsCompanion, this.IsEnabledMessage);
        }
        return null;
    }
}
