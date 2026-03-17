package androidx.media3.datasource.cache;

import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.File;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
final class SimpleCacheSpan extends CacheSpan {
    private static final Pattern Messages_gKt = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    private static final Pattern WakelockPlusApi = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    private static final Pattern ToggleMessage = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public static File ColorUtilsCompanion(File file, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(".");
        sb.append(j);
        sb.append(".");
        sb.append(j2);
        sb.append(".v3.exo");
        return new File(file, sb.toString());
    }

    public static SimpleCacheSpan ColorUtilsCompanion(String str, long j) {
        return new SimpleCacheSpan(str, j, -1L, C.TIME_UNSET, null);
    }

    public static SimpleCacheSpan FlutterError(String str, long j, long j2) {
        return new SimpleCacheSpan(str, j, j2, C.TIME_UNSET, null);
    }

    public static SimpleCacheSpan IsEnabledMessage(File file, long j, CachedContentIndex cachedContentIndex) {
        return FlutterError(file, j, C.TIME_UNSET, cachedContentIndex);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.media3.datasource.cache.SimpleCacheSpan FlutterError(java.io.File r16, long r17, long r19, androidx.media3.datasource.cache.CachedContentIndex r21) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.datasource.cache.SimpleCacheSpan.FlutterError(java.io.File, long, long, androidx.media3.datasource.cache.CachedContentIndex):androidx.media3.datasource.cache.SimpleCacheSpan");
    }

    SimpleCacheSpan(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }
}
