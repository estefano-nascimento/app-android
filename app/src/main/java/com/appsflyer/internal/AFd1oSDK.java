package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.dynatrace.android.callback.Callback;
import com.google.common.net.HttpHeaders;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u0005*\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00028\u0007X\u0086\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\f\u001a\u00020\u00168'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0007X\u0087\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u001a\u0010\u0017\u001a\u00020\u000b8\u0017X\u0097D¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0014\u0010\rR\u0014\u0010\u0014\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00058'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u001c"}, d2 = {"Lcom/appsflyer/internal/AFd1oSDK;", "", "", "p0", "", "", "p1", "", "p2", "<init>", "([BLjava/util/Map;I)V", "", "values", "()Z", "AFKeystoreWrapper", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/net/HttpURLConnection;", "", "valueOf", "(Ljava/net/HttpURLConnection;J)Z", "AFInAppEventParameterName", "[B", "Lcom/appsflyer/internal/AFe1uSDK;", "AFInAppEventType", "()Lcom/appsflyer/internal/AFe1uSDK;", "Ljava/util/Map;", "Z", "I", "()Ljava/lang/String;", "e"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AFd1oSDK {

    /* JADX INFO: renamed from: AFInAppEventParameterName, reason: from kotlin metadata */
    public byte[] valueOf;
    private final boolean AFInAppEventType;

    /* JADX INFO: renamed from: valueOf, reason: from kotlin metadata */
    public Map<String, String> AFKeystoreWrapper;

    /* JADX INFO: renamed from: values, reason: from kotlin metadata */
    public int AFInAppEventParameterName;

    /* JADX INFO: renamed from: AFInAppEventType */
    public abstract AFe1uSDK getAFKeystoreWrapper();

    public abstract String AFKeystoreWrapper();

    public abstract String AFKeystoreWrapper(String str);

    public AFd1oSDK(byte[] bArr, Map<String, String> map, int i) {
        Intrinsics.checkNotNullParameter(bArr, "");
        this.valueOf = bArr;
        this.AFKeystoreWrapper = map;
        this.AFInAppEventParameterName = i;
        this.AFInAppEventType = true;
    }

    public final boolean values() {
        Throwable th;
        HttpURLConnection httpURLConnection;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String strAFKeystoreWrapper = AFKeystoreWrapper();
            Intrinsics.checkNotNullParameter(strAFKeystoreWrapper, "");
            URLConnection uRLConnectionOpenConnection = new URL(strAFKeystoreWrapper).openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            if (uRLConnectionOpenConnection != null) {
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    boolean zValueOf = valueOf(httpURLConnection, jCurrentTimeMillis);
                    if (httpURLConnection == null) {
                        return zValueOf;
                    }
                    httpURLConnection.disconnect();
                    return zValueOf;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        StringBuilder sb = new StringBuilder("error: ");
                        sb.append(th);
                        sb.append("\n\ttook ");
                        sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                        sb.append("ms\n\t");
                        sb.append(th.getMessage());
                        String string = sb.toString();
                        StringBuilder sb2 = new StringBuilder("HTTP: [");
                        sb2.append(httpURLConnection != null ? httpURLConnection.hashCode() : 0);
                        sb2.append("] ");
                        sb2.append(string);
                        String strAFKeystoreWrapper2 = AFKeystoreWrapper(sb2.toString());
                        if (getValueOf()) {
                            AFLogger.afRDLog(strAFKeystoreWrapper2);
                        } else {
                            AFLogger.afVerboseLog(strAFKeystoreWrapper2);
                        }
                        return false;
                    } finally {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    }
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
    }

    private final boolean valueOf(HttpURLConnection httpURLConnection, long j) throws Exception {
        InputStream errorStream;
        httpURLConnection.setRequestMethod("POST");
        StringBuilder sb = new StringBuilder();
        sb.append(httpURLConnection.getRequestMethod());
        sb.append(':');
        sb.append(httpURLConnection.getURL());
        StringBuilder sb2 = new StringBuilder(sb.toString());
        sb2.append("\n length: ");
        sb2.append(new String(this.valueOf, Charsets.UTF_8).length());
        Map<String, String> map = this.AFKeystoreWrapper;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb2.append("\n ");
                sb2.append(entry.getKey());
                sb2.append(": ");
                sb2.append(entry.getValue());
            }
        }
        StringBuilder sb3 = new StringBuilder("HTTP: [");
        sb3.append(httpURLConnection.hashCode());
        sb3.append("] ");
        sb3.append((Object) sb2);
        String strAFKeystoreWrapper = AFKeystoreWrapper(sb3.toString());
        if (getValueOf()) {
            AFLogger.afRDLog(strAFKeystoreWrapper);
        } else {
            AFLogger.afVerboseLog(strAFKeystoreWrapper);
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setReadTimeout(this.AFInAppEventParameterName);
        httpURLConnection.setConnectTimeout(this.AFInAppEventParameterName);
        httpURLConnection.addRequestProperty("Content-Type", getAFKeystoreWrapper().valueOf);
        Map<String, String> map2 = this.AFKeystoreWrapper;
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                httpURLConnection.addRequestProperty(entry2.getKey(), entry2.getValue());
            }
        }
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_LENGTH, String.valueOf(this.valueOf.length));
        OutputStream outputStream = Callback.getOutputStream((URLConnection) httpURLConnection);
        String str = "";
        Intrinsics.checkNotNullExpressionValue(outputStream, "");
        BufferedOutputStream bufferedOutputStream = outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, 8192);
        bufferedOutputStream.write(this.valueOf);
        bufferedOutputStream.close();
        if (AFd1cSDK.values(httpURLConnection)) {
            errorStream = Callback.getInputStream((URLConnection) httpURLConnection);
        } else {
            errorStream = httpURLConnection.getErrorStream();
        }
        if (errorStream != null) {
            Intrinsics.checkNotNullExpressionValue(errorStream, "");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, Charsets.UTF_8), 8192);
            String strJoinToString$default = CollectionsKt.joinToString$default(TextStreamsKt.readLines(bufferedReader), null, null, null, 0, null, null, 63, null);
            bufferedReader.close();
            if (strJoinToString$default != null) {
                str = strJoinToString$default;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb4 = new StringBuilder("response code:");
        sb4.append(Callback.getResponseCode(httpURLConnection));
        sb4.append(' ');
        sb4.append(httpURLConnection.getResponseMessage());
        sb4.append("\n\tbody:");
        sb4.append(str);
        sb4.append("\n\ttook ");
        sb4.append(jCurrentTimeMillis - j);
        sb4.append("ms");
        String string = sb4.toString();
        StringBuilder sb5 = new StringBuilder("HTTP: [");
        sb5.append(httpURLConnection.hashCode());
        sb5.append("] ");
        sb5.append(string);
        String strAFKeystoreWrapper2 = AFKeystoreWrapper(sb5.toString());
        if (getValueOf()) {
            AFLogger.afRDLog(strAFKeystoreWrapper2);
        } else {
            AFLogger.afVerboseLog(strAFKeystoreWrapper2);
        }
        return AFd1cSDK.values(httpURLConnection);
    }

    /* JADX INFO: renamed from: AFInAppEventParameterName, reason: from getter */
    public boolean getValueOf() {
        return this.AFInAppEventType;
    }
}
