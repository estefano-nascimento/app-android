package com.tencent.cloud.ai.network.okhttp3.internal.connection;

import com.tencent.cloud.ai.network.okhttp3.internal.connection.j;
import com.tencent.cloud.ai.network.okhttp3.s;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public final class f {
    public static final /* synthetic */ boolean ColorUtils = true;
    public static final Executor FlutterError = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage("OkHttp ConnectionPool", true));
    public final long IsEnabledMessage;
    public boolean ToggleMessageCompanion;
    public final Runnable IsEnabledMessageCompanion = new Runnable() { // from class: com.tencent.cloud.ai.network.okhttp3.internal.connection.f$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            f.ColorUtils(this.IsEnabledMessage);
        }
    };
    public final Deque<e> WakelockPlusApiCompanion = new ArrayDeque();
    public final g ToggleMessage = new g();
    public final int ColorUtilsCompanion = 5;

    public f(int i, long j, TimeUnit timeUnit) {
        this.IsEnabledMessage = timeUnit.toNanos(5L);
    }

    public final void ColorUtils(s sVar, IOException iOException) {
        if (sVar.IsEnabledMessageCompanion.type() != Proxy.Type.DIRECT) {
            com.tencent.cloud.ai.network.okhttp3.a aVar = sVar.FlutterError;
            aVar.WakelockPlusApi.connectFailed(aVar.ColorUtilsCompanion.WakelockPlusApiCompanion(), sVar.IsEnabledMessageCompanion.address(), iOException);
        }
        g gVar = this.ToggleMessage;
        synchronized (gVar) {
            gVar.IsEnabledMessage.add(sVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0017, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtils(com.tencent.cloud.ai.network.okhttp3.a r8, com.tencent.cloud.ai.network.okhttp3.internal.connection.j r9, @javax.annotation.Nullable java.util.List<com.tencent.cloud.ai.network.okhttp3.s> r10, boolean r11) {
        /*
            r7 = this;
            boolean r0 = com.tencent.cloud.ai.network.okhttp3.internal.connection.f.ColorUtils
            if (r0 != 0) goto L11
            boolean r0 = java.lang.Thread.holdsLock(r7)
            if (r0 == 0) goto Lb
            goto L11
        Lb:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            throw r8
        L11:
            java.util.Deque<com.tencent.cloud.ai.network.okhttp3.internal.connection.e> r0 = r7.WakelockPlusApiCompanion
            java.util.Iterator r0 = r0.iterator()
        L17:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto Lb0
            java.lang.Object r1 = r0.next()
            com.tencent.cloud.ai.network.okhttp3.internal.connection.e r1 = (com.tencent.cloud.ai.network.okhttp3.internal.connection.e) r1
            if (r11 == 0) goto L2a
            com.tencent.cloud.ai.network.okhttp3.internal.http2.f r3 = r1.WakelockPlusApiCompanion
            if (r3 == 0) goto L17
        L2a:
            java.util.List<java.lang.ref.Reference<com.tencent.cloud.ai.network.okhttp3.internal.connection.j>> r3 = r1.CoroutineDebuggingKt
            int r3 = r3.size()
            int r4 = r1.WakelockPlusApiCompanioncodec2
            if (r3 >= r4) goto L17
            boolean r3 = r1.WakelockPlusApiCodec
            if (r3 != 0) goto L17
            com.tencent.cloud.ai.network.okhttp3.internal.a r3 = com.tencent.cloud.ai.network.okhttp3.internal.a.ColorUtils
            com.tencent.cloud.ai.network.okhttp3.s r4 = r1.FlutterError
            com.tencent.cloud.ai.network.okhttp3.a r4 = r4.FlutterError
            com.tencent.cloud.ai.network.okhttp3.OkHttpClient$a r3 = (com.tencent.cloud.ai.network.okhttp3.OkHttpClient.a) r3
            boolean r3 = r4.FlutterError(r8)
            if (r3 == 0) goto L17
            com.tencent.cloud.ai.network.okhttp3.p r3 = r8.ColorUtilsCompanion
            java.lang.String r3 = r3.ColorUtilsCompanion
            com.tencent.cloud.ai.network.okhttp3.s r4 = r1.FlutterError
            com.tencent.cloud.ai.network.okhttp3.a r4 = r4.FlutterError
            com.tencent.cloud.ai.network.okhttp3.p r4 = r4.ColorUtilsCompanion
            java.lang.String r4 = r4.ColorUtilsCompanion
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto Lab
            com.tencent.cloud.ai.network.okhttp3.internal.http2.f r3 = r1.WakelockPlusApiCompanion
            if (r3 == 0) goto L17
            if (r10 == 0) goto L17
            int r3 = r10.size()
        L62:
            if (r2 >= r3) goto L17
            java.lang.Object r4 = r10.get(r2)
            com.tencent.cloud.ai.network.okhttp3.s r4 = (com.tencent.cloud.ai.network.okhttp3.s) r4
            java.net.Proxy r5 = r4.IsEnabledMessageCompanion
            java.net.Proxy$Type r5 = r5.type()
            java.net.Proxy$Type r6 = java.net.Proxy.Type.DIRECT
            if (r5 != r6) goto La8
            com.tencent.cloud.ai.network.okhttp3.s r5 = r1.FlutterError
            java.net.Proxy r5 = r5.IsEnabledMessageCompanion
            java.net.Proxy$Type r5 = r5.type()
            java.net.Proxy$Type r6 = java.net.Proxy.Type.DIRECT
            if (r5 != r6) goto La8
            com.tencent.cloud.ai.network.okhttp3.s r5 = r1.FlutterError
            java.net.InetSocketAddress r5 = r5.ColorUtilsCompanion
            java.net.InetSocketAddress r4 = r4.ColorUtilsCompanion
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto La8
            javax.net.ssl.HostnameVerifier r2 = r8.Messages_gKt
            com.tencent.cloud.ai.network.okhttp3.internal.tls.d r3 = com.tencent.cloud.ai.network.okhttp3.internal.tls.d.IsEnabledMessage
            if (r2 != r3) goto L17
            com.tencent.cloud.ai.network.okhttp3.p r2 = r8.ColorUtilsCompanion
            boolean r2 = r1.ColorUtils(r2)
            if (r2 == 0) goto L17
            com.tencent.cloud.ai.network.okhttp3.e r2 = r8.WakelockPlusApiCodec     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L17
            com.tencent.cloud.ai.network.okhttp3.p r3 = r8.ColorUtilsCompanion     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L17
            java.lang.String r3 = r3.ColorUtilsCompanion     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L17
            com.tencent.cloud.ai.network.okhttp3.n r4 = r1.WakelockPlusApi     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L17
            java.util.List<java.security.cert.Certificate> r4 = r4.ColorUtilsCompanion     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L17
            r2.FlutterError(r3, r4)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L17
            goto Lab
        La8:
            int r2 = r2 + 1
            goto L62
        Lab:
            r9.FlutterError(r1)
            r8 = 1
            return r8
        Lb0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.connection.f.ColorUtils(com.tencent.cloud.ai.network.okhttp3.a, com.tencent.cloud.ai.network.okhttp3.internal.connection.j, java.util.List, boolean):boolean");
    }

    public static /* synthetic */ void ColorUtils(f fVar) {
        long j;
        while (true) {
            long jNanoTime = System.nanoTime();
            synchronized (fVar) {
                e eVar = null;
                long j2 = Long.MIN_VALUE;
                int i = 0;
                int i2 = 0;
                for (e eVar2 : fVar.WakelockPlusApiCompanion) {
                    List<Reference<j>> list = eVar2.CoroutineDebuggingKt;
                    int i3 = 0;
                    while (true) {
                        if (i3 < list.size()) {
                            Reference<j> reference = list.get(i3);
                            if (reference.get() == null) {
                                StringBuilder sb = new StringBuilder("A connection to ");
                                sb.append(eVar2.FlutterError.FlutterError.ColorUtilsCompanion);
                                sb.append(" was leaked. Did you forget to close a response body?");
                                com.tencent.cloud.ai.network.okhttp3.internal.platform.c.ToggleMessage.ColorUtils(sb.toString(), ((j.b) reference).ColorUtils);
                                list.remove(i3);
                                eVar2.WakelockPlusApiCodec = true;
                                if (list.isEmpty()) {
                                    eVar2._CREATION = jNanoTime - fVar.IsEnabledMessage;
                                    break;
                                }
                            } else {
                                i3++;
                            }
                        } else if (list.size() > 0) {
                            i2++;
                        }
                    }
                    i++;
                    long j3 = jNanoTime - eVar2._CREATION;
                    if (j3 > j2) {
                        eVar = eVar2;
                        j2 = j3;
                    }
                }
                j = fVar.IsEnabledMessage;
                if (j2 >= j || i > fVar.ColorUtilsCompanion) {
                    fVar.WakelockPlusApiCompanion.remove(eVar);
                    com.tencent.cloud.ai.network.okhttp3.internal.c.FlutterError(eVar.ColorUtilsCompanion);
                    j = 0;
                } else if (i > 0) {
                    j -= j2;
                } else if (i2 <= 0) {
                    fVar.ToggleMessageCompanion = false;
                    j = -1;
                }
            }
            if (j == -1) {
                return;
            }
            if (j > 0) {
                long j4 = j / 1000000;
                synchronized (fVar) {
                    try {
                        fVar.wait(j4, (int) (j - (1000000 * j4)));
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }
}
