package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.datasource.HttpDataSource;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Predicate;
import com.google.common.collect.ForwardingMap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.google.common.net.HttpHeaders;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultHttpDataSource extends BaseDataSource implements HttpDataSource {
    private final int ArtificialStackFrames;
    private long ColorUtilsCompanion;
    private long FlutterError;
    private int ICustomTabsCallbackDefault;
    private final int IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;
    private HttpURLConnection Messages_gKt;
    private DataSpec ToggleMessage;
    private final Predicate<String> ToggleMessageCompanion;
    private final HttpDataSource.RequestProperties WakelockPlusApi;
    private boolean WakelockPlusApiCodec;
    private final boolean WakelockPlusApiCompanion;
    private InputStream WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final HttpDataSource.RequestProperties WakelockPlusApiCompanioncodec2;
    private final String _BOUNDARY;

    /* synthetic */ DefaultHttpDataSource(String str, int i, int i2, boolean z, boolean z2, HttpDataSource.RequestProperties requestProperties, Predicate predicate, boolean z3, byte b) {
        this(str, i, i2, z, z2, requestProperties, predicate, z3);
    }

    public static final class Factory implements HttpDataSource.Factory {
        public String ColorUtils;
        private Predicate<String> ColorUtilsCompanion;
        public boolean FlutterError;
        private boolean IsEnabledMessage;
        private boolean Messages_gKt;
        private TransferListener WakelockPlusApi;
        private final HttpDataSource.RequestProperties ToggleMessageCompanion = new HttpDataSource.RequestProperties();
        private int IsEnabledMessageCompanion = 8000;
        private int ToggleMessage = 8000;

        public final Factory ColorUtilsCompanion(Map<String, String> map) {
            HttpDataSource.RequestProperties requestProperties = this.ToggleMessageCompanion;
            synchronized (requestProperties) {
                requestProperties.IsEnabledMessage = null;
                requestProperties.IsEnabledMessageCompanion.clear();
                requestProperties.IsEnabledMessageCompanion.putAll(map);
            }
            return this;
        }

        @Override // androidx.media3.datasource.DataSource.Factory
        public final /* synthetic */ DataSource IsEnabledMessage() {
            DefaultHttpDataSource defaultHttpDataSource = new DefaultHttpDataSource(this.ColorUtils, this.IsEnabledMessageCompanion, this.ToggleMessage, this.FlutterError, this.IsEnabledMessage, this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.Messages_gKt, (byte) 0);
            TransferListener transferListener = this.WakelockPlusApi;
            if (transferListener != null) {
                defaultHttpDataSource.ColorUtils(transferListener);
            }
            return defaultHttpDataSource;
        }
    }

    private DefaultHttpDataSource(String str, int i, int i2, boolean z, boolean z2, HttpDataSource.RequestProperties requestProperties, Predicate<String> predicate, boolean z3) {
        super(true);
        this._BOUNDARY = str;
        this.IsEnabledMessage = i;
        this.ArtificialStackFrames = i2;
        this.IsEnabledMessageCompanion = z;
        this.WakelockPlusApiCompanion = z2;
        if (z && z2) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.WakelockPlusApi = requestProperties;
        this.ToggleMessageCompanion = predicate;
        this.WakelockPlusApiCompanioncodec2 = new HttpDataSource.RequestProperties();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z3;
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        HttpURLConnection httpURLConnection = this.Messages_gKt;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // androidx.media3.datasource.BaseDataSource, androidx.media3.datasource.DataSource
    public final Map<String, List<String>> ColorUtils() {
        if (this.Messages_gKt == null) {
            return ImmutableMap.of();
        }
        return new NullFilteringHeadersMap(this.Messages_gKt.getHeaderFields());
    }

    /* JADX WARN: Code restructure failed: missing block: B:395:0x028e, code lost:
    
        r9 = r14;
        r8 = true;
        r0 = new java.lang.StringBuilder("Too many redirects: ");
        r0.append(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x02ae, code lost:
    
        throw new androidx.media3.datasource.HttpDataSource.HttpDataSourceException(new java.net.NoRouteToHostException(r0.toString()), r28, com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED, 1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:242:0x005e  */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v6 */
    @Override // androidx.media3.datasource.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long ColorUtilsCompanion(androidx.media3.datasource.DataSpec r28) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 715
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.datasource.DefaultHttpDataSource.ColorUtilsCompanion(androidx.media3.datasource.DataSpec):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x002d A[Catch: IOException -> 0x0037, TRY_LEAVE, TryCatch #0 {IOException -> 0x0037, blocks: (B:26:0x0004, B:28:0x000d, B:31:0x0018, B:32:0x001e, B:35:0x002d), top: B:40:0x0004 }] */
    @Override // androidx.media3.common.DataReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int ColorUtilsCompanion(byte[] r7, int r8, int r9) throws androidx.media3.datasource.HttpDataSource.HttpDataSourceException {
        /*
            r6 = this;
            if (r9 != 0) goto L4
            r7 = 0
            goto L36
        L4:
            long r0 = r6.ColorUtilsCompanion     // Catch: java.io.IOException -> L37
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = -1
            if (r2 == 0) goto L1e
            long r4 = r6.FlutterError     // Catch: java.io.IOException -> L37
            long r0 = r0 - r4
            r4 = 0
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L18
        L16:
            r7 = r3
            goto L36
        L18:
            long r4 = (long) r9     // Catch: java.io.IOException -> L37
            long r0 = java.lang.Math.min(r4, r0)     // Catch: java.io.IOException -> L37
            int r9 = (int) r0     // Catch: java.io.IOException -> L37
        L1e:
            java.io.InputStream r0 = r6.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.io.IOException -> L37
            java.lang.Object r0 = androidx.media3.common.util.Util.ColorUtilsCompanion(r0)     // Catch: java.io.IOException -> L37
            java.io.InputStream r0 = (java.io.InputStream) r0     // Catch: java.io.IOException -> L37
            int r7 = r0.read(r7, r8, r9)     // Catch: java.io.IOException -> L37
            if (r7 != r3) goto L2d
            goto L16
        L2d:
            long r8 = r6.FlutterError     // Catch: java.io.IOException -> L37
            long r0 = (long) r7     // Catch: java.io.IOException -> L37
            long r8 = r8 + r0
            r6.FlutterError = r8     // Catch: java.io.IOException -> L37
            r6.ColorUtilsCompanion(r7)     // Catch: java.io.IOException -> L37
        L36:
            return r7
        L37:
            r7 = move-exception
            androidx.media3.datasource.DataSpec r8 = r6.ToggleMessage
            java.lang.Object r8 = androidx.media3.common.util.Util.ColorUtilsCompanion(r8)
            androidx.media3.datasource.DataSpec r8 = (androidx.media3.datasource.DataSpec) r8
            r9 = 2
            androidx.media3.datasource.HttpDataSource$HttpDataSourceException r7 = androidx.media3.datasource.HttpDataSource.HttpDataSourceException.ColorUtilsCompanion(r7, r8, r9)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.datasource.DefaultHttpDataSource.ColorUtilsCompanion(byte[], int, int):int");
    }

    private URL IsEnabledMessageCompanion(URL url, String str, DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource.HttpDataSourceException("Null location redirect", dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                StringBuilder sb = new StringBuilder("Unsupported protocol redirect: ");
                sb.append(protocol);
                throw new HttpDataSource.HttpDataSourceException(sb.toString(), dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED);
            }
            if (this.IsEnabledMessageCompanion || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (!this.WakelockPlusApiCompanion) {
                StringBuilder sb2 = new StringBuilder("Disallowed cross-protocol redirect (");
                sb2.append(url.getProtocol());
                sb2.append(" to ");
                sb2.append(protocol);
                sb2.append(")");
                throw new HttpDataSource.HttpDataSourceException(sb2.toString(), dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED);
            }
            try {
                return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
            } catch (MalformedURLException e) {
                throw new HttpDataSource.HttpDataSourceException(e, dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED, 1);
            }
        } catch (MalformedURLException e2) {
            throw new HttpDataSource.HttpDataSourceException(e2, dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED, 1);
        }
    }

    static class NullFilteringHeadersMap extends ForwardingMap<String, List<String>> {
        private final Map<String, List<String>> IsEnabledMessageCompanion;

        static /* synthetic */ boolean IsEnabledMessageCompanion(String str) {
            return str != null;
        }

        public NullFilteringHeadersMap(Map<String, List<String>> map) {
            this.IsEnabledMessageCompanion = map;
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set<String> keySet() {
            return Sets.filter(super.keySet(), new Predicate() { // from class: androidx.media3.datasource.DefaultHttpDataSource$NullFilteringHeadersMap$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return DefaultHttpDataSource.NullFilteringHeadersMap.IsEnabledMessageCompanion((String) obj);
                }
            });
        }

        static /* synthetic */ boolean ColorUtilsCompanion(Map.Entry entry) {
            return entry.getKey() != null;
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return Sets.filter(super.entrySet(), new Predicate() { // from class: androidx.media3.datasource.DefaultHttpDataSource$NullFilteringHeadersMap$$ExternalSyntheticLambda0
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return DefaultHttpDataSource.NullFilteringHeadersMap.ColorUtilsCompanion((Map.Entry) obj);
                }
            });
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey(null);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public boolean containsValue(Object obj) {
            return super.standardContainsValue(obj);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.standardEquals(obj);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public int hashCode() {
            return super.standardHashCode();
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        public Map<String, List<String>> delegate() {
            return this.IsEnabledMessageCompanion;
        }
    }

    private HttpURLConnection ColorUtils(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) throws Exception {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        Callback.openConnection(uRLConnectionOpenConnection);
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setConnectTimeout(this.IsEnabledMessage);
        httpURLConnection.setReadTimeout(this.ArtificialStackFrames);
        HashMap map2 = new HashMap();
        HttpDataSource.RequestProperties requestProperties = this.WakelockPlusApi;
        if (requestProperties != null) {
            map2.putAll(requestProperties.IsEnabledMessageCompanion());
        }
        map2.putAll(this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strFlutterError = HttpUtil.FlutterError(j, j2);
        if (strFlutterError != null) {
            httpURLConnection.setRequestProperty(HttpHeaders.RANGE, strFlutterError);
        }
        String str = this._BOUNDARY;
        if (str != null) {
            httpURLConnection.setRequestProperty(HttpHeaders.USER_AGENT, str);
        }
        httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        httpURLConnection.setRequestMethod(DataSpec.ColorUtilsCompanion(i));
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = Callback.getOutputStream(httpURLConnection);
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0037 A[Catch: Exception -> 0x006e, all -> 0x009e, TryCatch #1 {Exception -> 0x006e, blocks: (B:81:0x0021, B:83:0x0029, B:88:0x0037, B:90:0x0047, B:92:0x004f), top: B:124:0x0021 }] */
    @Override // androidx.media3.datasource.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion() throws androidx.media3.datasource.HttpDataSource.HttpDataSourceException {
        /*
            r12 = this;
            java.lang.String r0 = "Unexpected error while disconnecting"
            java.lang.String r1 = "DefaultHttpDataSource"
            r2 = 0
            r3 = 0
            java.io.InputStream r4 = r12.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L9e
            if (r4 == 0) goto L84
            long r5 = r12.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L9e
            r7 = -1
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 == 0) goto L16
            long r9 = r12.FlutterError     // Catch: java.lang.Throwable -> L9e
            long r5 = r5 - r9
            goto L17
        L16:
            r5 = r7
        L17:
            java.net.HttpURLConnection r9 = r12.Messages_gKt     // Catch: java.lang.Throwable -> L9e
            if (r9 == 0) goto L6e
            int r10 = androidx.media3.common.util.Util.ToggleMessage     // Catch: java.lang.Throwable -> L9e
            r11 = 20
            if (r10 > r11) goto L6e
            java.io.InputStream r9 = com.dynatrace.android.callback.Callback.getInputStream(r9)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 != 0) goto L31
            int r5 = r9.read()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            r6 = -1
            if (r5 != r6) goto L37
            goto L6e
        L31:
            r7 = 2048(0x800, double:1.012E-320)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L6e
        L37:
            java.lang.Class r5 = r9.getClass()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            java.lang.String r6 = "com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream"
            boolean r6 = r6.equals(r5)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            if (r6 != 0) goto L4f
            java.lang.String r6 = "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream"
            boolean r5 = r6.equals(r5)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            if (r5 == 0) goto L6e
        L4f:
            java.lang.Class r5 = r9.getClass()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            java.lang.Class r5 = r5.getSuperclass()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            java.lang.Object r5 = androidx.media3.common.util.Assertions.FlutterError(r5)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            java.lang.Class r5 = (java.lang.Class) r5     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            java.lang.String r6 = "unexpectedEndOfInput"
            java.lang.Class[] r7 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r6, r7)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            r6 = 1
            r5.setAccessible(r6)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            r5.invoke(r9, r6)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
        L6e:
            r4.close()     // Catch: java.io.IOException -> L72 java.lang.Throwable -> L9e
            goto L84
        L72:
            r4 = move-exception
            androidx.media3.datasource.HttpDataSource$HttpDataSourceException r5 = new androidx.media3.datasource.HttpDataSource$HttpDataSourceException     // Catch: java.lang.Throwable -> L9e
            androidx.media3.datasource.DataSpec r6 = r12.ToggleMessage     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r6 = androidx.media3.common.util.Util.ColorUtilsCompanion(r6)     // Catch: java.lang.Throwable -> L9e
            androidx.media3.datasource.DataSpec r6 = (androidx.media3.datasource.DataSpec) r6     // Catch: java.lang.Throwable -> L9e
            r7 = 2000(0x7d0, float:2.803E-42)
            r8 = 3
            r5.<init>(r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L9e
            throw r5     // Catch: java.lang.Throwable -> L9e
        L84:
            r12.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3
            java.net.HttpURLConnection r4 = r12.Messages_gKt
            if (r4 == 0) goto L94
            r4.disconnect()     // Catch: java.lang.Exception -> L8e
            goto L92
        L8e:
            r4 = move-exception
            androidx.media3.common.util.Log.ColorUtilsCompanion(r1, r0, r4)
        L92:
            r12.Messages_gKt = r3
        L94:
            boolean r0 = r12.WakelockPlusApiCodec
            if (r0 == 0) goto L9d
            r12.WakelockPlusApiCodec = r2
            r12.B_()
        L9d:
            return
        L9e:
            r4 = move-exception
            r12.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3
            java.net.HttpURLConnection r5 = r12.Messages_gKt
            if (r5 == 0) goto Laf
            r5.disconnect()     // Catch: java.lang.Exception -> La9
            goto Lad
        La9:
            r5 = move-exception
            androidx.media3.common.util.Log.ColorUtilsCompanion(r1, r0, r5)
        Lad:
            r12.Messages_gKt = r3
        Laf:
            boolean r0 = r12.WakelockPlusApiCodec
            if (r0 == 0) goto Lb8
            r12.WakelockPlusApiCodec = r2
            r12.B_()
        Lb8:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.datasource.DefaultHttpDataSource.ColorUtilsCompanion():void");
    }
}
