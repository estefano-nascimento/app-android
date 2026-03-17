package androidx.media3.datasource.cache;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface Cache {

    public interface Listener {
        void ColorUtils(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2);

        void ColorUtils(CacheSpan cacheSpan);

        void IsEnabledMessage(Cache cache, CacheSpan cacheSpan);
    }

    File ColorUtils(String str, long j, long j2) throws CacheException;

    void ColorUtils(File file, long j) throws CacheException;

    long ColorUtilsCompanion(String str, long j, long j2);

    void ColorUtilsCompanion(CacheSpan cacheSpan);

    long FlutterError();

    CacheSpan FlutterError(String str, long j, long j2) throws CacheException;

    CacheSpan IsEnabledMessage(String str, long j, long j2) throws InterruptedException, CacheException;

    ContentMetadata IsEnabledMessage(String str);

    void IsEnabledMessage(CacheSpan cacheSpan);

    void IsEnabledMessage(String str, ContentMetadataMutations contentMetadataMutations) throws CacheException;

    long IsEnabledMessageCompanion(String str, long j, long j2);

    void IsEnabledMessageCompanion(String str);

    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th) {
            super(th);
        }

        public CacheException(String str, Throwable th) {
            super(str, th);
        }
    }
}
