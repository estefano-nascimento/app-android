package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.DiskLruCacheFactory;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public final class ExternalPreferredCacheDiskCacheFactory extends DiskLruCacheFactory {

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.ExternalPreferredCacheDiskCacheFactory$1, reason: invalid class name */
    class AnonymousClass1 implements DiskLruCacheFactory.CacheDirectoryGetter {
        final /* synthetic */ String ColorUtils;
        final /* synthetic */ Context FlutterError;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        public final File ColorUtilsCompanion() {
            File externalCacheDir;
            File cacheDir = this.FlutterError.getCacheDir();
            if (cacheDir == null) {
                cacheDir = null;
            } else if (this.ColorUtils != null) {
                cacheDir = new File(cacheDir, this.ColorUtils);
            }
            return ((cacheDir == null || !cacheDir.exists()) && (externalCacheDir = this.FlutterError.getExternalCacheDir()) != null && externalCacheDir.canWrite()) ? this.ColorUtils != null ? new File(externalCacheDir, this.ColorUtils) : externalCacheDir : cacheDir;
        }
    }
}
