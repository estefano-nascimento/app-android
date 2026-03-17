package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.disklrucache.DiskLruCache;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class DiskLruCacheWrapper implements DiskCache {
    private final long ColorUtils;
    private DiskLruCache IsEnabledMessage;
    private final File IsEnabledMessageCompanion;
    private final DiskCacheWriteLocker FlutterError = new DiskCacheWriteLocker();
    private final SafeKeyGenerator ColorUtilsCompanion = new SafeKeyGenerator();

    public static DiskCache ColorUtils(File file, long j) {
        return new DiskLruCacheWrapper(file, j);
    }

    @Deprecated
    private DiskLruCacheWrapper(File file, long j) {
        this.IsEnabledMessageCompanion = file;
        this.ColorUtils = j;
    }

    private DiskLruCache FlutterError() throws IOException {
        DiskLruCache diskLruCache;
        synchronized (this) {
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = DiskLruCache.FlutterError(this.IsEnabledMessageCompanion, this.ColorUtils);
            }
            diskLruCache = this.IsEnabledMessage;
        }
        return diskLruCache;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public final File ColorUtils(Key key) {
        try {
            DiskLruCache.Value valueIsEnabledMessage = FlutterError().IsEnabledMessage(this.ColorUtilsCompanion.FlutterError(key));
            if (valueIsEnabledMessage != null) {
                return valueIsEnabledMessage.IsEnabledMessage[0];
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public final void FlutterError(Key key, DiskCache.Writer writer) {
        DiskCacheWriteLocker.WriteLock writeLockFlutterError;
        DiskCacheWriteLocker diskCacheWriteLocker;
        DiskLruCache diskLruCacheFlutterError;
        boolean z;
        String strFlutterError = this.ColorUtilsCompanion.FlutterError(key);
        DiskCacheWriteLocker diskCacheWriteLocker2 = this.FlutterError;
        synchronized (diskCacheWriteLocker2) {
            writeLockFlutterError = diskCacheWriteLocker2.ColorUtilsCompanion.get(strFlutterError);
            if (writeLockFlutterError == null) {
                writeLockFlutterError = diskCacheWriteLocker2.IsEnabledMessage.FlutterError();
                diskCacheWriteLocker2.ColorUtilsCompanion.put(strFlutterError, writeLockFlutterError);
            }
            writeLockFlutterError.FlutterError++;
        }
        writeLockFlutterError.ColorUtils.lock();
        try {
            try {
                diskLruCacheFlutterError = FlutterError();
            } catch (Throwable th) {
                this.FlutterError.ColorUtilsCompanion(strFlutterError);
                throw th;
            }
        } catch (IOException unused) {
        }
        if (diskLruCacheFlutterError.IsEnabledMessage(strFlutterError) != null) {
            diskCacheWriteLocker = this.FlutterError;
            diskCacheWriteLocker.ColorUtilsCompanion(strFlutterError);
        }
        DiskLruCache.Editor editorColorUtilsCompanion = diskLruCacheFlutterError.ColorUtilsCompanion(strFlutterError);
        if (editorColorUtilsCompanion == null) {
            StringBuilder sb = new StringBuilder("Had two simultaneous puts for: ");
            sb.append(strFlutterError);
            throw new IllegalStateException(sb.toString());
        }
        try {
            if (writer.IsEnabledMessage(editorColorUtilsCompanion.IsEnabledMessageCompanion())) {
                DiskLruCache.IsEnabledMessage(DiskLruCache.this, editorColorUtilsCompanion, true);
                editorColorUtilsCompanion.IsEnabledMessage = true;
            }
            if (!z) {
                DiskLruCache.IsEnabledMessage(DiskLruCache.this, editorColorUtilsCompanion, false);
            }
            diskCacheWriteLocker = this.FlutterError;
            diskCacheWriteLocker.ColorUtilsCompanion(strFlutterError);
        } finally {
            if (!editorColorUtilsCompanion.IsEnabledMessage) {
                try {
                    DiskLruCache.IsEnabledMessage(DiskLruCache.this, editorColorUtilsCompanion, false);
                } catch (IOException unused2) {
                }
            }
        }
    }
}
