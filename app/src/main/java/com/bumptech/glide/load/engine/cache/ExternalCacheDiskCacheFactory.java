package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.DiskLruCacheFactory;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class ExternalCacheDiskCacheFactory extends DiskLruCacheFactory {

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.ExternalCacheDiskCacheFactory$1, reason: invalid class name */
    class AnonymousClass1 implements DiskLruCacheFactory.CacheDirectoryGetter {
        final /* synthetic */ String FlutterError;
        final /* synthetic */ Context IsEnabledMessageCompanion;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        public final File ColorUtilsCompanion() {
            File externalCacheDir = this.IsEnabledMessageCompanion.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            return this.FlutterError != null ? new File(externalCacheDir, this.FlutterError) : externalCacheDir;
        }
    }
}
