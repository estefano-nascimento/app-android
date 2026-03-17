package com.tencent.cloud.ai.network.okhttp3.internal.platform;

import com.tencent.cloud.ai.network.okhttp3.internal.tls.e;
import com.tencent.cloud.ai.network.okhttp3.q;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    public static final Logger Messages_gKt;
    public static final c ToggleMessage;

    @Nullable
    public String ColorUtilsCompanion(SSLSocket sSLSocket) {
        return null;
    }

    public boolean ColorUtilsCompanion(String str) {
        return true;
    }

    public SSLContext FlutterError() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    public void IsEnabledMessage(SSLSocket sSLSocket, @Nullable String str, List<q> list) {
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public e IsEnabledMessage(X509TrustManager x509TrustManager) {
        return new com.tencent.cloud.ai.network.okhttp3.internal.tls.b(x509TrustManager.getAcceptedIssuers());
    }

    public void ColorUtilsCompanion(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public void IsEnabledMessage(int i, String str, @Nullable Throwable th) {
        Messages_gKt.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    @Nullable
    public Object FlutterError(String str) {
        if (Messages_gKt.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public void ColorUtils(String str, Object obj) {
        if (obj == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
            str = sb.toString();
        }
        IsEnabledMessage(5, str, (Throwable) obj);
    }

    public com.tencent.cloud.ai.network.okhttp3.internal.tls.c ColorUtilsCompanion(X509TrustManager x509TrustManager) {
        return new com.tencent.cloud.ai.network.okhttp3.internal.tls.a(IsEnabledMessage(x509TrustManager));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    static {
        /*
            java.lang.String r0 = "java.vm.name"
            java.lang.String r1 = java.lang.System.getProperty(r0)
            java.lang.String r2 = "Dalvik"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L86
            com.tencent.cloud.ai.network.okhttp3.internal.platform.c r1 = com.tencent.cloud.ai.network.okhttp3.internal.platform.a.IsEnabledMessage()
            if (r1 != 0) goto L8b
            java.lang.String r0 = java.lang.System.getProperty(r0)
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L79
            java.lang.String r0 = "com.android.org.conscrypt.SSLParametersImpl"
            java.lang.Class r2 = java.lang.Class.forName(r0)     // Catch: java.lang.ClassNotFoundException -> L79
            java.lang.String r0 = "com.android.org.conscrypt.OpenSSLSocketImpl"
            java.lang.Class r3 = java.lang.Class.forName(r0)     // Catch: java.lang.ClassNotFoundException -> L79
            r0 = 1
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L63
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch: java.lang.NoSuchMethodException -> L63
            r5 = 0
            r1[r5] = r4     // Catch: java.lang.NoSuchMethodException -> L63
            java.lang.String r4 = "setUseSessionTickets"
            java.lang.reflect.Method r4 = r3.getDeclaredMethod(r4, r1)     // Catch: java.lang.NoSuchMethodException -> L63
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L63
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r1[r5] = r6     // Catch: java.lang.NoSuchMethodException -> L63
            java.lang.String r6 = "setHostname"
            java.lang.reflect.Method r6 = r3.getMethod(r6, r1)     // Catch: java.lang.NoSuchMethodException -> L63
            java.lang.Class[] r1 = new java.lang.Class[r5]     // Catch: java.lang.NoSuchMethodException -> L63
            java.lang.String r7 = "getAlpnSelectedProtocol"
            java.lang.reflect.Method r7 = r3.getMethod(r7, r1)     // Catch: java.lang.NoSuchMethodException -> L63
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L63
            java.lang.Class<byte[]> r1 = byte[].class
            r0[r5] = r1     // Catch: java.lang.NoSuchMethodException -> L63
            java.lang.String r1 = "setAlpnProtocols"
            java.lang.reflect.Method r0 = r3.getMethod(r1, r0)     // Catch: java.lang.NoSuchMethodException -> L63
            com.tencent.cloud.ai.network.okhttp3.internal.platform.b r8 = new com.tencent.cloud.ai.network.okhttp3.internal.platform.b     // Catch: java.lang.NoSuchMethodException -> L63
            r1 = r8
            r5 = r6
            r6 = r7
            r7 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.NoSuchMethodException -> L63
            r1 = r8
            goto L7b
        L63:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected Android API level 21+ but was "
            r0.<init>(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0.append(r1)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L79:
            r0 = 0
            r1 = r0
        L7b:
            if (r1 == 0) goto L7e
            goto L8b
        L7e:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "No platform found on Android"
            r0.<init>(r1)
            throw r0
        L86:
            com.tencent.cloud.ai.network.okhttp3.internal.platform.c r1 = new com.tencent.cloud.ai.network.okhttp3.internal.platform.c
            r1.<init>()
        L8b:
            com.tencent.cloud.ai.network.okhttp3.internal.platform.c.ToggleMessage = r1
            java.lang.Class<com.tencent.cloud.ai.network.okhttp3.OkHttpClient> r0 = com.tencent.cloud.ai.network.okhttp3.OkHttpClient.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            com.tencent.cloud.ai.network.okhttp3.internal.platform.c.Messages_gKt = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.platform.c.<clinit>():void");
    }

    public static c ColorUtilsCompanion() {
        return ToggleMessage;
    }
}
