package androidx.media3.datasource;

import android.net.Uri;
import android.net.http.HttpEngine;
import android.net.http.HttpException;
import android.net.http.UrlRequest;
import android.net.http.UrlRequest$Callback;
import android.net.http.UrlRequest$StatusListener;
import android.net.http.UrlResponseInfo;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline5;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.HttpDataSource;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Predicate;
import com.google.common.net.HttpHeaders;
import com.google.common.primitives.Longs;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class HttpEngineDataSource extends BaseDataSource implements HttpDataSource {
    private boolean ArtificialStackFrames;
    private long ColorUtilsCompanion;
    private ByteBuffer CoroutineDebuggingKt;
    private final Clock FlutterError;
    private final ConditionVariable ICustomTabsCallback;
    private final int ICustomTabsCallbackDefault;
    private final HttpDataSource.RequestProperties ICustomTabsCallbackStub;
    private final boolean ICustomTabsCallbackStubProxy;
    private final String ICustomTabsCallback_Parcel;
    private UrlResponseInfo ICustomTabsServiceDefault;
    private final int IsEnabledMessage;
    private Predicate<String> IsEnabledMessageCompanion;
    private final HttpDataSource.RequestProperties Messages_gKt;
    private IOException ToggleMessage;
    private UrlRequestWrapper ToggleMessageCompanion;
    private DataSpec WakelockPlusApi;
    private final boolean WakelockPlusApiCodec;
    private volatile long WakelockPlusApiCompanion;
    private final Executor WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final HttpEngine WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final boolean WakelockPlusApiCompanioncodec2;
    private boolean _BOUNDARY;
    private final int _CREATION;

    static /* synthetic */ boolean ColorUtils(HttpEngineDataSource httpEngineDataSource) {
        httpEngineDataSource.ArtificialStackFrames = true;
        return true;
    }

    static /* synthetic */ void Messages_gKt(HttpEngineDataSource httpEngineDataSource) {
        httpEngineDataSource.WakelockPlusApiCompanion = httpEngineDataSource.FlutterError.FlutterError() + ((long) httpEngineDataSource.IsEnabledMessage);
    }

    public static final class OpenException extends HttpDataSource.HttpDataSourceException {
        public final int FlutterError;

        public OpenException(IOException iOException, DataSpec dataSpec, int i, int i2) {
            super(iOException, dataSpec, i, 1);
            this.FlutterError = i2;
        }

        public OpenException(String str, DataSpec dataSpec) {
            super(str, dataSpec, 1004);
            this.FlutterError = 0;
        }

        public OpenException(DataSpec dataSpec) {
            super(dataSpec, 2008);
            this.FlutterError = 14;
        }
    }

    HttpEngineDataSource(HttpEngine httpEngine, Executor executor, int i, int i2, int i3, boolean z, boolean z2, String str, HttpDataSource.RequestProperties requestProperties, Predicate<String> predicate, boolean z3) {
        super(true);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Util$$ExternalSyntheticApiModelOutline5.lW_(Assertions.FlutterError(httpEngine));
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (Executor) Assertions.FlutterError(executor);
        this.ICustomTabsCallbackDefault = i;
        this.IsEnabledMessage = i2;
        this._CREATION = i3;
        this.ICustomTabsCallbackStubProxy = z;
        this.WakelockPlusApiCodec = z2;
        this.ICustomTabsCallback_Parcel = str;
        this.Messages_gKt = requestProperties;
        this.IsEnabledMessageCompanion = predicate;
        this.WakelockPlusApiCompanioncodec2 = z3;
        this.FlutterError = Clock.ColorUtilsCompanion;
        this.ICustomTabsCallbackStub = new HttpDataSource.RequestProperties();
        this.ICustomTabsCallback = new ConditionVariable();
    }

    @Override // androidx.media3.datasource.BaseDataSource, androidx.media3.datasource.DataSource
    public final Map<String, List<String>> ColorUtils() {
        UrlResponseInfo urlResponseInfo = this.ICustomTabsServiceDefault;
        if (urlResponseInfo == null) {
            return Collections.emptyMap();
        }
        return urlResponseInfo.getHeaders().getAsMap();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        UrlResponseInfo urlResponseInfo = this.ICustomTabsServiceDefault;
        if (urlResponseInfo == null) {
            return null;
        }
        return Uri.parse(urlResponseInfo.getUrl());
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x010c, code lost:
    
        if (r17.ToggleMessageCompanion != (-1)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
    
        r8 = androidx.media3.datasource.HttpUtil.FlutterError(IsEnabledMessageCompanion(r8, com.google.common.net.HttpHeaders.CONTENT_LENGTH), IsEnabledMessageCompanion(r8, com.google.common.net.HttpHeaders.CONTENT_RANGE));
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011e, code lost:
    
        if (r8 == (-1)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0120, code lost:
    
        r11 = r8 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0122, code lost:
    
        r16.ColorUtilsCompanion = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0134  */
    @Override // androidx.media3.datasource.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long ColorUtilsCompanion(androidx.media3.datasource.DataSpec r17) throws androidx.media3.datasource.HttpDataSource.HttpDataSourceException {
        /*
            Method dump skipped, instruction units count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.datasource.HttpEngineDataSource.ColorUtilsCompanion(androidx.media3.datasource.DataSpec):long");
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        Assertions.FlutterError(this._BOUNDARY);
        if (i2 == 0) {
            return 0;
        }
        if (this.ColorUtilsCompanion == 0) {
            return -1;
        }
        if (this.CoroutineDebuggingKt == null) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32768);
            this.CoroutineDebuggingKt = byteBufferAllocateDirect;
            byteBufferAllocateDirect.limit(0);
        }
        ByteBuffer byteBuffer = this.CoroutineDebuggingKt;
        if (!byteBuffer.hasRemaining()) {
            this.ICustomTabsCallback.IsEnabledMessage();
            byteBuffer.clear();
            FlutterError(byteBuffer, (DataSpec) Util.ColorUtilsCompanion(this.WakelockPlusApi));
            if (this.ArtificialStackFrames) {
                this.ColorUtilsCompanion = 0L;
                return -1;
            }
            byteBuffer.flip();
            Assertions.FlutterError(byteBuffer.hasRemaining());
        }
        long[] jArr = new long[3];
        long j = this.ColorUtilsCompanion;
        if (j == -1) {
            j = Long.MAX_VALUE;
        }
        jArr[0] = j;
        jArr[1] = byteBuffer.remaining();
        jArr[2] = i2;
        int iMin = (int) Longs.min(jArr);
        byteBuffer.get(bArr, i, iMin);
        long j2 = this.ColorUtilsCompanion;
        if (j2 != -1) {
            this.ColorUtilsCompanion = j2 - ((long) iMin);
        }
        ColorUtilsCompanion(iMin);
        return iMin;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() {
        synchronized (this) {
            UrlRequestWrapper urlRequestWrapper = this.ToggleMessageCompanion;
            if (urlRequestWrapper != null) {
                urlRequestWrapper.FlutterError.ColorUtilsCompanion = true;
                urlRequestWrapper.IsEnabledMessageCompanion.cancel();
                this.ToggleMessageCompanion = null;
            }
            ByteBuffer byteBuffer = this.CoroutineDebuggingKt;
            if (byteBuffer != null) {
                byteBuffer.limit(0);
            }
            this.WakelockPlusApi = null;
            this.ICustomTabsServiceDefault = null;
            this.ToggleMessage = null;
            this.ArtificialStackFrames = false;
            if (this._BOUNDARY) {
                this._BOUNDARY = false;
                B_();
            }
        }
    }

    private UrlRequest.Builder mW_(DataSpec dataSpec, UrlRequest$Callback urlRequest$Callback) throws IOException {
        UrlRequest.Builder directExecutorAllowed = this.WakelockPlusApiCompanionExternalSyntheticLambda1.newUrlRequestBuilder(dataSpec.WakelockPlusApi.toString(), this.WakelockPlusApiCompanionExternalSyntheticLambda0, urlRequest$Callback).setPriority(this.ICustomTabsCallbackDefault).setDirectExecutorAllowed(true);
        HashMap map = new HashMap();
        HttpDataSource.RequestProperties requestProperties = this.Messages_gKt;
        if (requestProperties != null) {
            map.putAll(requestProperties.IsEnabledMessageCompanion());
        }
        map.putAll(this.ICustomTabsCallbackStub.IsEnabledMessageCompanion());
        map.putAll(dataSpec.WakelockPlusApiCompanion);
        for (Map.Entry entry : map.entrySet()) {
            directExecutorAllowed.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        if (dataSpec.FlutterError != null && !map.containsKey("Content-Type")) {
            throw new OpenException("HTTP request with non-empty body must set Content-Type", dataSpec);
        }
        String strFlutterError = HttpUtil.FlutterError(dataSpec.ToggleMessage, dataSpec.ToggleMessageCompanion);
        if (strFlutterError != null) {
            directExecutorAllowed.addHeader(HttpHeaders.RANGE, strFlutterError);
        }
        String str = this.ICustomTabsCallback_Parcel;
        if (str != null) {
            directExecutorAllowed.addHeader(HttpHeaders.USER_AGENT, str);
        }
        directExecutorAllowed.setHttpMethod(dataSpec.ColorUtilsCompanion());
        if (dataSpec.FlutterError != null) {
            directExecutorAllowed.setUploadDataProvider(new ByteArrayUploadDataProvider(dataSpec.FlutterError), this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        return directExecutorAllowed;
    }

    private byte[] FlutterError() throws IOException {
        byte[] bArrCopyOf = Util.ColorUtilsCompanion;
        if (this.CoroutineDebuggingKt == null) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32768);
            this.CoroutineDebuggingKt = byteBufferAllocateDirect;
            byteBufferAllocateDirect.limit(0);
        }
        ByteBuffer byteBuffer = this.CoroutineDebuggingKt;
        while (!this.ArtificialStackFrames) {
            this.ICustomTabsCallback.IsEnabledMessage();
            byteBuffer.clear();
            FlutterError(byteBuffer, (DataSpec) Util.ColorUtilsCompanion(this.WakelockPlusApi));
            byteBuffer.flip();
            if (byteBuffer.remaining() > 0) {
                int length = bArrCopyOf.length;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + byteBuffer.remaining());
                byteBuffer.get(bArrCopyOf, length, byteBuffer.remaining());
            }
        }
        return bArrCopyOf;
    }

    private void FlutterError(ByteBuffer byteBuffer, DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        ((UrlRequestWrapper) Util.ColorUtilsCompanion(this.ToggleMessageCompanion)).IsEnabledMessageCompanion.read(byteBuffer);
        try {
            if (!this.ICustomTabsCallback.IsEnabledMessage(this._CREATION)) {
                throw new SocketTimeoutException();
            }
        } catch (InterruptedException unused) {
            if (byteBuffer == this.CoroutineDebuggingKt) {
                this.CoroutineDebuggingKt = null;
            }
            Thread.currentThread().interrupt();
            this.ToggleMessage = new InterruptedIOException();
        } catch (SocketTimeoutException e) {
            if (byteBuffer == this.CoroutineDebuggingKt) {
                this.CoroutineDebuggingKt = null;
            }
            this.ToggleMessage = new HttpDataSource.HttpDataSourceException(e, dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 2);
        }
        IOException iOException = this.ToggleMessage;
        if (iOException != null) {
            if (iOException instanceof HttpDataSource.HttpDataSourceException) {
                throw ((HttpDataSource.HttpDataSourceException) iOException);
            }
            throw HttpDataSource.HttpDataSourceException.ColorUtilsCompanion(iOException, dataSpec, 2);
        }
    }

    private static String IsEnabledMessageCompanion(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    static final class UrlRequestWrapper {
        final UrlRequestCallback FlutterError;
        final UrlRequest IsEnabledMessageCompanion;

        UrlRequestWrapper(UrlRequest urlRequest, UrlRequestCallback urlRequestCallback) {
            this.IsEnabledMessageCompanion = urlRequest;
            this.FlutterError = urlRequestCallback;
        }

        public final int ColorUtils() throws InterruptedException {
            final ConditionVariable conditionVariable = new ConditionVariable();
            final int[] iArr = new int[1];
            this.IsEnabledMessageCompanion.getStatus(new UrlRequest$StatusListener() { // from class: androidx.media3.datasource.HttpEngineDataSource.UrlRequestWrapper.1
                public void onStatus(int i) {
                    iArr[0] = i;
                    conditionVariable.IsEnabledMessageCompanion();
                }
            });
            synchronized (conditionVariable) {
                while (!conditionVariable.ColorUtilsCompanion) {
                    conditionVariable.wait();
                }
            }
            return iArr[0];
        }
    }

    final class UrlRequestCallback implements UrlRequest$Callback {
        volatile boolean ColorUtilsCompanion;

        private UrlRequestCallback() {
            this.ColorUtilsCompanion = false;
        }

        /* synthetic */ UrlRequestCallback(HttpEngineDataSource httpEngineDataSource, byte b) {
            this();
        }

        public final void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
            DataSpec dataSpec;
            String str2;
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    return;
                }
                DataSpec dataSpec2 = (DataSpec) Assertions.FlutterError(HttpEngineDataSource.this.WakelockPlusApi);
                int httpStatusCode = urlResponseInfo.getHttpStatusCode();
                if (dataSpec2.IsEnabledMessageCompanion != 2 || (httpStatusCode != 307 && httpStatusCode != 308)) {
                    if (HttpEngineDataSource.this.ICustomTabsCallbackStubProxy) {
                        HttpEngineDataSource.Messages_gKt(HttpEngineDataSource.this);
                    }
                    boolean z = HttpEngineDataSource.this.WakelockPlusApiCompanioncodec2 && dataSpec2.IsEnabledMessageCompanion == 2 && httpStatusCode == 302;
                    if (!z && !HttpEngineDataSource.this.WakelockPlusApiCodec) {
                        urlRequest.followRedirect();
                        return;
                    }
                    String strFlutterError = HttpEngineDataSource.FlutterError((List) urlResponseInfo.getHeaders().getAsMap().get(HttpHeaders.SET_COOKIE));
                    if (z || !TextUtils.isEmpty(strFlutterError)) {
                        urlRequest.cancel();
                        if (!z && dataSpec2.IsEnabledMessageCompanion == 2) {
                            DataSpec.Builder builder = new DataSpec.Builder(dataSpec2, (byte) 0);
                            builder.ToggleMessage = Uri.parse(str);
                            builder.IsEnabledMessageCompanion = 1;
                            builder.ColorUtilsCompanion = null;
                            dataSpec = builder.ColorUtils();
                            str2 = strFlutterError;
                        } else {
                            str2 = strFlutterError;
                            dataSpec = new DataSpec(Uri.parse(str), dataSpec2.WakelockPlusApiCompanionExternalSyntheticLambda0, dataSpec2.IsEnabledMessageCompanion, dataSpec2.FlutterError, dataSpec2.WakelockPlusApiCompanion, dataSpec2.ToggleMessage, dataSpec2.ToggleMessageCompanion, dataSpec2.Messages_gKt, dataSpec2.IsEnabledMessage, dataSpec2.ColorUtils);
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            HashMap map = new HashMap();
                            map.putAll(dataSpec2.WakelockPlusApiCompanion);
                            map.put(HttpHeaders.COOKIE, str2);
                            DataSpec.Builder builder2 = new DataSpec.Builder(dataSpec, (byte) 0);
                            builder2.IsEnabledMessage = map;
                            dataSpec = builder2.ColorUtils();
                        }
                        try {
                            UrlRequestWrapper urlRequestWrapperFlutterError = HttpEngineDataSource.FlutterError(HttpEngineDataSource.this, dataSpec);
                            if (HttpEngineDataSource.this.ToggleMessageCompanion != null) {
                                UrlRequestWrapper urlRequestWrapper = HttpEngineDataSource.this.ToggleMessageCompanion;
                                urlRequestWrapper.FlutterError.ColorUtilsCompanion = true;
                                urlRequestWrapper.IsEnabledMessageCompanion.cancel();
                            }
                            HttpEngineDataSource.this.ToggleMessageCompanion = urlRequestWrapperFlutterError;
                            HttpEngineDataSource.this.ToggleMessageCompanion.IsEnabledMessageCompanion.start();
                            return;
                        } catch (IOException e) {
                            HttpEngineDataSource.this.ToggleMessage = e;
                            return;
                        }
                    }
                    urlRequest.followRedirect();
                    return;
                }
                HttpEngineDataSource.this.ToggleMessage = new HttpDataSource.InvalidResponseCodeException(httpStatusCode, urlResponseInfo.getHttpStatusText(), null, urlResponseInfo.getHeaders().getAsMap(), dataSpec2, Util.ColorUtilsCompanion);
                HttpEngineDataSource.this.ICustomTabsCallback.IsEnabledMessageCompanion();
            }
        }

        public final void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    return;
                }
                HttpEngineDataSource.this.ICustomTabsServiceDefault = urlResponseInfo;
                HttpEngineDataSource.this.ICustomTabsCallback.IsEnabledMessageCompanion();
            }
        }

        public final void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    return;
                }
                HttpEngineDataSource.this.ICustomTabsCallback.IsEnabledMessageCompanion();
            }
        }

        public final void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    return;
                }
                HttpEngineDataSource.ColorUtils(HttpEngineDataSource.this);
                HttpEngineDataSource.this.ICustomTabsCallback.IsEnabledMessageCompanion();
            }
        }

        public final void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, HttpException httpException) {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    return;
                }
                if (!Util$$ExternalSyntheticApiModelOutline5.WakelockPlusApiCompanion(httpException) || Util$$ExternalSyntheticApiModelOutline5.lX_(httpException).getErrorCode() != 1) {
                    HttpEngineDataSource.this.ToggleMessage = httpException;
                } else {
                    HttpEngineDataSource.this.ToggleMessage = new UnknownHostException();
                }
                HttpEngineDataSource.this.ICustomTabsCallback.IsEnabledMessageCompanion();
            }
        }

        public final void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            synchronized (this) {
            }
        }
    }

    public static final class Factory implements HttpDataSource.Factory {
        private Predicate<String> ColorUtils;
        private int ColorUtilsCompanion;
        private final HttpDataSource.RequestProperties FlutterError;
        private final Executor IsEnabledMessage;
        private boolean IsEnabledMessageCompanion;
        private final HttpEngine Messages_gKt;
        private int ToggleMessage;
        private int ToggleMessageCompanion;
        private boolean WakelockPlusApi;
        private boolean WakelockPlusApiCompanion;
        private String WakelockPlusApiCompanionExternalSyntheticLambda1;
        private TransferListener WakelockPlusApiCompanioncodec2;

        @Override // androidx.media3.datasource.DataSource.Factory
        public final /* synthetic */ DataSource IsEnabledMessage() {
            HttpEngineDataSource httpEngineDataSource = new HttpEngineDataSource(this.Messages_gKt, this.IsEnabledMessage, this.ToggleMessage, this.ColorUtilsCompanion, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.FlutterError, this.ColorUtils, this.WakelockPlusApi);
            TransferListener transferListener = this.WakelockPlusApiCompanioncodec2;
            if (transferListener != null) {
                httpEngineDataSource.ColorUtils(transferListener);
            }
            return httpEngineDataSource;
        }
    }

    static /* synthetic */ String FlutterError(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return TextUtils.join(Global.SEMICOLON, list);
    }

    static /* synthetic */ UrlRequestWrapper FlutterError(HttpEngineDataSource httpEngineDataSource, DataSpec dataSpec) throws IOException {
        UrlRequestCallback urlRequestCallback = new UrlRequestCallback(httpEngineDataSource, (byte) 0);
        return new UrlRequestWrapper(httpEngineDataSource.mW_(dataSpec, urlRequestCallback).build(), urlRequestCallback);
    }
}
