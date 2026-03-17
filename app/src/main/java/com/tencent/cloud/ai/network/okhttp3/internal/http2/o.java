package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import com.tencent.cloud.ai.network.okhttp3.Interceptor;
import com.tencent.cloud.ai.network.okhttp3.OkHttpClient;
import com.tencent.cloud.ai.network.okhttp3.Request;
import com.tencent.cloud.ai.network.okhttp3.Response;
import com.tencent.cloud.ai.network.okhttp3.internal.http2.q;
import com.tencent.cloud.ai.network.okhttp3.o;
import com.tencent.cloud.ai.network.okio.w;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Header;

/* JADX INFO: loaded from: classes10.dex */
public final class o implements com.tencent.cloud.ai.network.okhttp3.internal.http.a {
    public static final List<String> ColorUtils = com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion("connection", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", Header.TARGET_METHOD_UTF8, Header.TARGET_PATH_UTF8, Header.TARGET_SCHEME_UTF8, Header.TARGET_AUTHORITY_UTF8);
    public static final List<String> ColorUtilsCompanion = Collections.unmodifiableList(Arrays.asList((Object[]) new String[]{"connection", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"}.clone()));
    public final Interceptor.Chain FlutterError;
    public final com.tencent.cloud.ai.network.okhttp3.internal.connection.e IsEnabledMessage;
    public final f IsEnabledMessageCompanion;
    public final com.tencent.cloud.ai.network.okhttp3.q Messages_gKt;
    public volatile boolean ToggleMessageCompanion;
    public volatile q WakelockPlusApiCompanion;

    public o(OkHttpClient okHttpClient, com.tencent.cloud.ai.network.okhttp3.internal.connection.e eVar, Interceptor.Chain chain, f fVar) {
        this.IsEnabledMessage = eVar;
        this.FlutterError = chain;
        this.IsEnabledMessageCompanion = fVar;
        this.Messages_gKt = okHttpClient.WakelockPlusApiCompanion.contains(com.tencent.cloud.ai.network.okhttp3.q.H2_PRIOR_KNOWLEDGE) ? com.tencent.cloud.ai.network.okhttp3.q.H2_PRIOR_KNOWLEDGE : com.tencent.cloud.ai.network.okhttp3.q.HTTP_2;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final void ColorUtils() {
        this.IsEnabledMessageCompanion.ColorUtils();
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final void IsEnabledMessage() throws SocketTimeoutException {
        ((q.a) this.WakelockPlusApiCompanion.FlutterError()).close();
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final com.tencent.cloud.ai.network.okio.v IsEnabledMessageCompanion(Request request, long j) {
        return this.WakelockPlusApiCompanion.FlutterError();
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final void IsEnabledMessageCompanion() {
        this.ToggleMessageCompanion = true;
        if (this.WakelockPlusApiCompanion != null) {
            q qVar = this.WakelockPlusApiCompanion;
            b bVar = b.CANCEL;
            if (qVar.IsEnabledMessageCompanion(bVar, null)) {
                qVar.IsEnabledMessage.IsEnabledMessage(qVar.FlutterError, bVar);
            }
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final w ColorUtilsCompanion(Response response) {
        return this.WakelockPlusApiCompanion.ToggleMessageCompanion;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final Response.Builder ColorUtilsCompanion(boolean z) throws IOException {
        com.tencent.cloud.ai.network.okhttp3.o oVarRemoveFirst;
        q qVar = this.WakelockPlusApiCompanion;
        synchronized (qVar) {
            qVar.ToggleMessage.ColorUtilsCompanion();
            while (qVar.WakelockPlusApiCompanion.isEmpty() && qVar.WakelockPlusApiCompanioncodec2 == null) {
                try {
                    try {
                        qVar.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    if (!qVar.ToggleMessage.IsEnabledMessageCompanion()) {
                        throw th;
                    }
                    throw new SocketTimeoutException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
                }
            }
            if (!qVar.ToggleMessage.IsEnabledMessageCompanion()) {
                if (!qVar.WakelockPlusApiCompanion.isEmpty()) {
                    oVarRemoveFirst = qVar.WakelockPlusApiCompanion.removeFirst();
                } else {
                    IOException iOException = qVar.WakelockPlusApiCodec;
                    if (iOException == null) {
                        throw new v(qVar.WakelockPlusApiCompanioncodec2);
                    }
                    throw iOException;
                }
            } else {
                throw new SocketTimeoutException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
            }
        }
        com.tencent.cloud.ai.network.okhttp3.q qVar2 = this.Messages_gKt;
        o.a aVar = new o.a();
        int length = oVarRemoveFirst.IsEnabledMessage.length / 2;
        com.tencent.cloud.ai.network.okhttp3.internal.http.e eVarColorUtilsCompanion = null;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String str = oVarRemoveFirst.IsEnabledMessage[i2];
            String str2 = oVarRemoveFirst.IsEnabledMessage[i2 + 1];
            if (str.equals(Header.RESPONSE_STATUS_UTF8)) {
                StringBuilder sb = new StringBuilder("HTTP/1.1 ");
                sb.append(str2);
                eVarColorUtilsCompanion = com.tencent.cloud.ai.network.okhttp3.internal.http.e.ColorUtilsCompanion(sb.toString());
            } else if (!ColorUtilsCompanion.contains(str)) {
                aVar.ColorUtils.add(str);
                aVar.ColorUtils.add(str2.trim());
            }
        }
        if (eVarColorUtilsCompanion != null) {
            Response.Builder builder = new Response.Builder();
            builder.Messages_gKt = qVar2;
            builder.ColorUtils = eVarColorUtilsCompanion.ColorUtils;
            builder.ToggleMessage = eVarColorUtilsCompanion.IsEnabledMessage;
            com.tencent.cloud.ai.network.okhttp3.o oVar = new com.tencent.cloud.ai.network.okhttp3.o(aVar);
            o.a aVar2 = new o.a();
            Collections.addAll(aVar2.ColorUtils, oVar.IsEnabledMessage);
            builder.WakelockPlusApi = aVar2;
            if (z) {
                if (builder.ColorUtils == 100) {
                    return null;
                }
            }
            return builder;
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final long ColorUtils(Response response) {
        return com.tencent.cloud.ai.network.okhttp3.internal.http.c.IsEnabledMessageCompanion(response);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(com.tencent.cloud.ai.network.okhttp3.Request r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.http2.o.FlutterError(com.tencent.cloud.ai.network.okhttp3.Request):void");
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http.a
    public final com.tencent.cloud.ai.network.okhttp3.internal.connection.e FlutterError() {
        return this.IsEnabledMessage;
    }
}
