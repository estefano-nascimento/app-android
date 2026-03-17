package com.tencent.cloud.ai.network.okhttp3.internal.connection;

import com.dynatrace.android.agent.Global;
import com.tencent.cloud.ai.network.okhttp3.internal.http2.f;
import com.tencent.cloud.ai.network.okhttp3.internal.http2.u;
import com.tencent.cloud.ai.network.okhttp3.n;
import com.tencent.cloud.ai.network.okhttp3.p;
import com.tencent.cloud.ai.network.okhttp3.q;
import com.tencent.cloud.ai.network.okhttp3.s;
import com.tencent.cloud.ai.network.okio.r;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends f.e implements com.tencent.cloud.ai.network.okhttp3.h {
    public static final /* synthetic */ boolean IsEnabledMessage = true;
    public int ArtificialStackFrames;
    public Socket ColorUtils;
    public Socket ColorUtilsCompanion;
    public final s FlutterError;
    public final f IsEnabledMessageCompanion;
    public com.tencent.cloud.ai.network.okio.g Messages_gKt;
    public q ToggleMessage;
    public com.tencent.cloud.ai.network.okio.f ToggleMessageCompanion;
    public n WakelockPlusApi;
    public boolean WakelockPlusApiCodec;
    public com.tencent.cloud.ai.network.okhttp3.internal.http2.f WakelockPlusApiCompanion;
    public int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public int WakelockPlusApiCompanioncodec2 = 1;
    public final List<Reference<j>> CoroutineDebuggingKt = new ArrayList();
    public long _CREATION = Long.MAX_VALUE;

    public e(f fVar, s sVar) {
        this.IsEnabledMessageCompanion = fVar;
        this.FlutterError = sVar;
    }

    public final void ColorUtils() {
        if (!IsEnabledMessage && Thread.holdsLock(this.IsEnabledMessageCompanion)) {
            throw new AssertionError();
        }
        synchronized (this.IsEnabledMessageCompanion) {
            this.WakelockPlusApiCodec = true;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.FlutterError.FlutterError.ColorUtilsCompanion.ColorUtilsCompanion);
        sb.append(Global.COLON);
        sb.append(this.FlutterError.FlutterError.ColorUtilsCompanion.WakelockPlusApiCompanion);
        sb.append(", proxy=");
        sb.append(this.FlutterError.IsEnabledMessageCompanion);
        sb.append(" hostAddress=");
        sb.append(this.FlutterError.ColorUtilsCompanion);
        sb.append(" cipherSuite=");
        n nVar = this.WakelockPlusApi;
        sb.append(nVar != null ? nVar.IsEnabledMessageCompanion : "none");
        sb.append(" protocol=");
        sb.append(this.ToggleMessage);
        sb.append('}');
        return sb.toString();
    }

    public final void ColorUtilsCompanion(int i, int i2) throws IOException {
        Socket socketCreateSocket;
        s sVar = this.FlutterError;
        Proxy proxy = sVar.IsEnabledMessageCompanion;
        com.tencent.cloud.ai.network.okhttp3.a aVar = sVar.FlutterError;
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.HTTP) {
            socketCreateSocket = new Socket(proxy);
        } else {
            socketCreateSocket = aVar.IsEnabledMessage.createSocket();
        }
        this.ColorUtils = socketCreateSocket;
        InetSocketAddress inetSocketAddress = this.FlutterError.ColorUtilsCompanion;
        socketCreateSocket.setSoTimeout(i2);
        try {
            com.tencent.cloud.ai.network.okhttp3.internal.platform.c.ToggleMessage.ColorUtilsCompanion(this.ColorUtils, this.FlutterError.ColorUtilsCompanion, i);
            try {
                this.Messages_gKt = new r(com.tencent.cloud.ai.network.okio.n.ColorUtilsCompanion(this.ColorUtils));
                this.ToggleMessageCompanion = new com.tencent.cloud.ai.network.okio.q(com.tencent.cloud.ai.network.okio.n.IsEnabledMessage(this.ColorUtils));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            StringBuilder sb = new StringBuilder("Failed to connect to ");
            sb.append(this.FlutterError.ColorUtilsCompanion);
            ConnectException connectException = new ConnectException(sb.toString());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    void FlutterError(int i) throws SocketException {
        this.ColorUtilsCompanion.setSoTimeout(0);
        f.c cVar = new f.c();
        Socket socket = this.ColorUtilsCompanion;
        String str = this.FlutterError.FlutterError.ColorUtilsCompanion.ColorUtilsCompanion;
        com.tencent.cloud.ai.network.okio.g gVar = this.Messages_gKt;
        com.tencent.cloud.ai.network.okio.f fVar = this.ToggleMessageCompanion;
        cVar.FlutterError = socket;
        cVar.IsEnabledMessageCompanion = str;
        cVar.IsEnabledMessage = gVar;
        cVar.ColorUtilsCompanion = fVar;
        cVar.ColorUtils = this;
        cVar.WakelockPlusApiCompanion = i;
        com.tencent.cloud.ai.network.okhttp3.internal.http2.f fVar2 = new com.tencent.cloud.ai.network.okhttp3.internal.http2.f(cVar);
        this.WakelockPlusApiCompanion = fVar2;
        com.tencent.cloud.ai.network.okhttp3.internal.http2.r rVar = fVar2.ICustomTabsServiceDefault;
        synchronized (rVar) {
            if (!rVar.WakelockPlusApi) {
                if (rVar.FlutterError) {
                    if (com.tencent.cloud.ai.network.okhttp3.internal.http2.r.ColorUtilsCompanion.isLoggable(Level.FINE)) {
                        com.tencent.cloud.ai.network.okhttp3.internal.http2.r.ColorUtilsCompanion.fine(com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(">> CONNECTION %s", com.tencent.cloud.ai.network.okhttp3.internal.http2.e.ColorUtilsCompanion.ColorUtilsCompanion()));
                    }
                    rVar.ColorUtils.FlutterError(com.tencent.cloud.ai.network.okhttp3.internal.http2.e.ColorUtilsCompanion.Messages_gKt());
                    rVar.ColorUtils.flush();
                }
            } else {
                throw new IOException("closed");
            }
        }
        com.tencent.cloud.ai.network.okhttp3.internal.http2.r rVar2 = fVar2.ICustomTabsServiceDefault;
        u uVar = fVar2.ICustomTabsCallbackStub;
        synchronized (rVar2) {
            if (!rVar2.WakelockPlusApi) {
                rVar2.IsEnabledMessage(0, Integer.bitCount(uVar.FlutterError) * 6, (byte) 4, (byte) 0);
                int i2 = 0;
                while (i2 < 10) {
                    if (((1 << i2) & uVar.FlutterError) != 0) {
                        rVar2.ColorUtils.ColorUtilsCompanion(i2 == 4 ? 3 : i2 == 7 ? 4 : i2);
                        rVar2.ColorUtils.FlutterError(uVar.IsEnabledMessage[i2]);
                    }
                    i2++;
                }
                rVar2.ColorUtils.flush();
            } else {
                throw new IOException("closed");
            }
        }
        u uVar2 = fVar2.ICustomTabsCallbackStub;
        if (((uVar2.FlutterError & 128) != 0 ? uVar2.IsEnabledMessage[7] : 65535) != 65535) {
            fVar2.ICustomTabsServiceDefault.FlutterError(0, r0 - 65535);
        }
        new Thread(fVar2.ICustomTabsCallback_Parcel).start();
    }

    public final boolean ColorUtils(p pVar) {
        int i = pVar.WakelockPlusApiCompanion;
        p pVar2 = this.FlutterError.FlutterError.ColorUtilsCompanion;
        if (i != pVar2.WakelockPlusApiCompanion) {
            return false;
        }
        if (pVar.ColorUtilsCompanion.equals(pVar2.ColorUtilsCompanion)) {
            return true;
        }
        n nVar = this.WakelockPlusApi;
        if (nVar == null) {
            return false;
        }
        com.tencent.cloud.ai.network.okhttp3.internal.tls.d dVar = com.tencent.cloud.ai.network.okhttp3.internal.tls.d.IsEnabledMessage;
        return com.tencent.cloud.ai.network.okhttp3.internal.tls.d.ColorUtilsCompanion(pVar.ColorUtilsCompanion, (X509Certificate) nVar.ColorUtilsCompanion.get(0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0034, code lost:
    
        if (r3 >= r0._CREATION) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion(boolean r10) {
        /*
            r9 = this;
            java.net.Socket r0 = r9.ColorUtilsCompanion
            boolean r0 = r0.isClosed()
            r1 = 0
            if (r0 != 0) goto L68
            java.net.Socket r0 = r9.ColorUtilsCompanion
            boolean r0 = r0.isInputShutdown()
            if (r0 != 0) goto L68
            java.net.Socket r0 = r9.ColorUtilsCompanion
            boolean r0 = r0.isOutputShutdown()
            if (r0 != 0) goto L68
            com.tencent.cloud.ai.network.okhttp3.internal.http2.f r0 = r9.WakelockPlusApiCompanion
            r2 = 1
            if (r0 == 0) goto L3e
            long r3 = java.lang.System.nanoTime()
            monitor-enter(r0)
            boolean r10 = r0.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L3b
            if (r10 == 0) goto L28
            goto L36
        L28:
            long r5 = r0.ICustomTabsCallback     // Catch: java.lang.Throwable -> L3b
            long r7 = r0.ArtificialStackFrames     // Catch: java.lang.Throwable -> L3b
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 >= 0) goto L38
            long r5 = r0._CREATION     // Catch: java.lang.Throwable -> L3b
            int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r10 < 0) goto L38
        L36:
            monitor-exit(r0)
            goto L3a
        L38:
            monitor-exit(r0)
            r1 = r2
        L3a:
            return r1
        L3b:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        L3e:
            if (r10 == 0) goto L67
            java.net.Socket r10 = r9.ColorUtilsCompanion     // Catch: java.io.IOException -> L66 java.net.SocketTimeoutException -> L67
            int r10 = r10.getSoTimeout()     // Catch: java.io.IOException -> L66 java.net.SocketTimeoutException -> L67
            java.net.Socket r0 = r9.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L5f
            r0.setSoTimeout(r2)     // Catch: java.lang.Throwable -> L5f
            com.tencent.cloud.ai.network.okio.g r0 = r9.Messages_gKt     // Catch: java.lang.Throwable -> L5f
            boolean r0 = r0.WakelockPlusApiCompanion()     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L59
            java.net.Socket r0 = r9.ColorUtilsCompanion     // Catch: java.io.IOException -> L66 java.net.SocketTimeoutException -> L67
            r0.setSoTimeout(r10)     // Catch: java.io.IOException -> L66 java.net.SocketTimeoutException -> L67
            return r1
        L59:
            java.net.Socket r0 = r9.ColorUtilsCompanion     // Catch: java.io.IOException -> L66 java.net.SocketTimeoutException -> L67
            r0.setSoTimeout(r10)     // Catch: java.io.IOException -> L66 java.net.SocketTimeoutException -> L67
            return r2
        L5f:
            r0 = move-exception
            java.net.Socket r3 = r9.ColorUtilsCompanion     // Catch: java.io.IOException -> L66 java.net.SocketTimeoutException -> L67
            r3.setSoTimeout(r10)     // Catch: java.io.IOException -> L66 java.net.SocketTimeoutException -> L67
            throw r0     // Catch: java.io.IOException -> L66 java.net.SocketTimeoutException -> L67
        L66:
            return r1
        L67:
            return r2
        L68:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.connection.e.ColorUtilsCompanion(boolean):boolean");
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http2.f.e
    public final void IsEnabledMessageCompanion(com.tencent.cloud.ai.network.okhttp3.internal.http2.q qVar) {
        com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.REFUSED_STREAM;
        if (qVar.IsEnabledMessageCompanion(bVar, null)) {
            com.tencent.cloud.ai.network.okhttp3.internal.http2.f fVar = qVar.IsEnabledMessage;
            fVar.ICustomTabsServiceDefault.IsEnabledMessageCompanion(qVar.FlutterError, bVar);
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.http2.f.e
    public final void IsEnabledMessage(com.tencent.cloud.ai.network.okhttp3.internal.http2.f fVar) {
        int i;
        synchronized (this.IsEnabledMessageCompanion) {
            synchronized (fVar) {
                u uVar = fVar.ICustomTabsCallbackStubProxy;
                i = (uVar.FlutterError & 16) != 0 ? uVar.IsEnabledMessage[4] : Integer.MAX_VALUE;
            }
            this.WakelockPlusApiCompanioncodec2 = i;
        }
    }
}
