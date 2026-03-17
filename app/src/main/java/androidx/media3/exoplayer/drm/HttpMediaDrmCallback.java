package androidx.media3.exoplayer.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class HttpMediaDrmCallback implements MediaDrmCallback {
    private final String ColorUtils;
    private final DataSource.Factory ColorUtilsCompanion;
    final Map<String, String> IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;

    public HttpMediaDrmCallback(String str, boolean z, DataSource.Factory factory) {
        Assertions.ColorUtilsCompanion((z && TextUtils.isEmpty(str)) ? false : true);
        this.ColorUtilsCompanion = factory;
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = z;
        this.IsEnabledMessage = new HashMap();
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    public final byte[] FlutterError(ExoMediaDrm.ProvisionRequest provisionRequest) throws MediaDrmCallbackException {
        StringBuilder sb = new StringBuilder();
        sb.append(provisionRequest.FlutterError);
        sb.append("&signedRequest=");
        sb.append(Util.IsEnabledMessage(provisionRequest.IsEnabledMessageCompanion));
        return IsEnabledMessageCompanion(this.ColorUtilsCompanion, sb.toString(), null, Collections.emptyMap());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:9|34|10|(1:22)(1:23)|(2:25|26)(2:39|28)) */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        if (r1.WakelockPlusApiCompanion == 307) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        r3 = r3.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (r3 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        r10 = r10 + 1;
        r1 = new androidx.media3.datasource.DataSpec.Builder(r9, r8);
        r1.ToggleMessage = android.net.Uri.parse(r3);
        r9 = r1.ColorUtils();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        androidx.media3.common.util.Util.FlutterError(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007b, code lost:
    
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0032, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        r1 = move-exception;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] IsEnabledMessageCompanion(androidx.media3.datasource.DataSource.Factory r8, java.lang.String r9, byte[] r10, java.util.Map<java.lang.String, java.lang.String> r11) throws androidx.media3.exoplayer.drm.MediaDrmCallbackException {
        /*
            androidx.media3.datasource.StatsDataSource r0 = new androidx.media3.datasource.StatsDataSource
            androidx.media3.datasource.DataSource r8 = r8.IsEnabledMessage()
            r0.<init>(r8)
            androidx.media3.datasource.DataSpec$Builder r8 = new androidx.media3.datasource.DataSpec$Builder
            r8.<init>()
            android.net.Uri r9 = android.net.Uri.parse(r9)
            r8.ToggleMessage = r9
            r8.IsEnabledMessage = r11
            r9 = 2
            r8.IsEnabledMessageCompanion = r9
            r8.ColorUtilsCompanion = r10
            r9 = 1
            r8.FlutterError = r9
            androidx.media3.datasource.DataSpec r2 = r8.ColorUtils()
            r8 = 0
            r10 = r8
            r9 = r2
        L25:
            androidx.media3.datasource.DataSourceInputStream r11 = new androidx.media3.datasource.DataSourceInputStream     // Catch: java.lang.Exception -> L7c
            r11.<init>(r0, r9)     // Catch: java.lang.Exception -> L7c
            byte[] r8 = com.google.common.io.ByteStreams.toByteArray(r11)     // Catch: java.lang.Throwable -> L32 androidx.media3.datasource.HttpDataSource.InvalidResponseCodeException -> L34
            androidx.media3.common.util.Util.FlutterError(r11)     // Catch: java.lang.Exception -> L7c
            return r8
        L32:
            r8 = move-exception
            goto L78
        L34:
            r1 = move-exception
            int r3 = r1.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L32
            r4 = 307(0x133, float:4.3E-43)
            if (r3 == r4) goto L41
            int r3 = r1.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L32
            r4 = 308(0x134, float:4.32E-43)
            if (r3 != r4) goto L5f
        L41:
            r3 = 5
            if (r10 >= r3) goto L5f
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r3 = r1.FlutterError     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L5f
            java.lang.String r4 = "Location"
            java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L32
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L5f
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Throwable -> L32
            if (r4 != 0) goto L5f
            java.lang.Object r3 = r3.get(r8)     // Catch: java.lang.Throwable -> L32
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L32
            goto L60
        L5f:
            r3 = 0
        L60:
            if (r3 == 0) goto L77
            int r10 = r10 + 1
            androidx.media3.datasource.DataSpec$Builder r1 = new androidx.media3.datasource.DataSpec$Builder     // Catch: java.lang.Throwable -> L32
            r1.<init>(r9, r8)     // Catch: java.lang.Throwable -> L32
            android.net.Uri r9 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L32
            r1.ToggleMessage = r9     // Catch: java.lang.Throwable -> L32
            androidx.media3.datasource.DataSpec r9 = r1.ColorUtils()     // Catch: java.lang.Throwable -> L32
            androidx.media3.common.util.Util.FlutterError(r11)     // Catch: java.lang.Exception -> L7c
            goto L25
        L77:
            throw r1     // Catch: java.lang.Throwable -> L32
        L78:
            androidx.media3.common.util.Util.FlutterError(r11)     // Catch: java.lang.Exception -> L7c
            throw r8     // Catch: java.lang.Exception -> L7c
        L7c:
            r8 = move-exception
            r7 = r8
            android.net.Uri r8 = r0.IsEnabledMessageCompanion
            java.lang.Object r8 = androidx.media3.common.util.Assertions.FlutterError(r8)
            r3 = r8
            android.net.Uri r3 = (android.net.Uri) r3
            androidx.media3.datasource.DataSource r8 = r0.ColorUtils
            java.util.Map r4 = r8.ColorUtils()
            androidx.media3.exoplayer.drm.MediaDrmCallbackException r8 = new androidx.media3.exoplayer.drm.MediaDrmCallbackException
            long r5 = r0.ColorUtilsCompanion
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.drm.HttpMediaDrmCallback.IsEnabledMessageCompanion(androidx.media3.datasource.DataSource$Factory, java.lang.String, byte[], java.util.Map):byte[]");
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    public final byte[] ColorUtilsCompanion(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) throws MediaDrmCallbackException {
        String str;
        String str2 = keyRequest.IsEnabledMessage;
        if (this.IsEnabledMessageCompanion || TextUtils.isEmpty(str2)) {
            str2 = this.ColorUtils;
        }
        if (TextUtils.isEmpty(str2)) {
            DataSpec.Builder builder = new DataSpec.Builder();
            builder.ToggleMessage = Uri.EMPTY;
            throw new MediaDrmCallbackException(builder.ColorUtils(), Uri.EMPTY, ImmutableMap.of(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        if (C.IsEnabledMessageCompanion.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C.ColorUtilsCompanion.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (C.IsEnabledMessageCompanion.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.IsEnabledMessage) {
            map.putAll(this.IsEnabledMessage);
        }
        return IsEnabledMessageCompanion(this.ColorUtilsCompanion, str2, keyRequest.ColorUtilsCompanion, map);
    }
}
