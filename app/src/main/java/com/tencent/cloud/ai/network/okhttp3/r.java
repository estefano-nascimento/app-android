package com.tencent.cloud.ai.network.okhttp3;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public final class r implements Call {
    public boolean ColorUtils;
    public final boolean ColorUtilsCompanion;
    public final OkHttpClient FlutterError;
    public com.tencent.cloud.ai.network.okhttp3.internal.connection.j IsEnabledMessage;
    public final Request IsEnabledMessageCompanion;

    public final class a extends com.tencent.cloud.ai.network.okhttp3.internal.b {
        public static final /* synthetic */ boolean FlutterError = true;
        public final /* synthetic */ r ColorUtils;
        public final Callback ColorUtilsCompanion;
        public volatile AtomicInteger IsEnabledMessage;

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
        public final void FlutterError() {
            this.ColorUtils.IsEnabledMessage.WakelockPlusApi.ColorUtilsCompanion();
            boolean z = false;
            try {
                try {
                    try {
                        this.ColorUtilsCompanion.IsEnabledMessageCompanion(this.ColorUtils.ColorUtils());
                        Dispatcher dispatcher = this.ColorUtils.FlutterError.ColorUtilsCompanion;
                        this.IsEnabledMessage.decrementAndGet();
                        dispatcher.ColorUtils(dispatcher.WakelockPlusApiCompanion, this);
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            com.tencent.cloud.ai.network.okhttp3.internal.platform.c cVar = com.tencent.cloud.ai.network.okhttp3.internal.platform.c.ToggleMessage;
                            StringBuilder sb = new StringBuilder("Callback failure for ");
                            r rVar = this.ColorUtils;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(rVar.IsEnabledMessage.ColorUtils() ? "canceled " : "");
                            sb2.append(rVar.ColorUtilsCompanion ? "web socket" : "call");
                            sb2.append(" to ");
                            sb2.append(rVar.IsEnabledMessageCompanion.ColorUtils.ToggleMessage());
                            sb.append(sb2.toString());
                            cVar.IsEnabledMessage(4, sb.toString(), e);
                        } else {
                            this.ColorUtilsCompanion.IsEnabledMessage(e);
                        }
                        Dispatcher dispatcher2 = this.ColorUtils.FlutterError.ColorUtilsCompanion;
                        this.IsEnabledMessage.decrementAndGet();
                        dispatcher2.ColorUtils(dispatcher2.WakelockPlusApiCompanion, this);
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        this.ColorUtils.IsEnabledMessage.IsEnabledMessage();
                        if (!z) {
                            StringBuilder sb3 = new StringBuilder("canceled due to ");
                            sb3.append(th);
                            IOException iOException = new IOException(sb3.toString());
                            iOException.addSuppressed(th);
                            this.ColorUtilsCompanion.IsEnabledMessage(iOException);
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                Dispatcher dispatcher3 = this.ColorUtils.FlutterError.ColorUtilsCompanion;
                this.IsEnabledMessage.decrementAndGet();
                dispatcher3.ColorUtils(dispatcher3.WakelockPlusApiCompanion, this);
                throw th3;
            }
        }
    }

    private r(OkHttpClient okHttpClient, Request request, boolean z) {
        this.FlutterError = okHttpClient;
        this.IsEnabledMessageCompanion = request;
        this.ColorUtilsCompanion = z;
    }

    public static r ColorUtils(OkHttpClient okHttpClient, Request request, boolean z) {
        r rVar = new r(okHttpClient, request, false);
        rVar.IsEnabledMessage = new com.tencent.cloud.ai.network.okhttp3.internal.connection.j(okHttpClient, rVar);
        return rVar;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Call
    public final Response FlutterError() {
        synchronized (this) {
            if (this.ColorUtils) {
                throw new IllegalStateException("Already Executed");
            }
            this.ColorUtils = true;
        }
        this.IsEnabledMessage.WakelockPlusApi.ColorUtilsCompanion();
        com.tencent.cloud.ai.network.okhttp3.internal.connection.j jVar = this.IsEnabledMessage;
        jVar.ToggleMessage = com.tencent.cloud.ai.network.okhttp3.internal.platform.c.ToggleMessage.FlutterError("response.body().close()");
        m mVar = jVar.FlutterError;
        try {
            Dispatcher dispatcher = this.FlutterError.ColorUtilsCompanion;
            synchronized (dispatcher) {
                dispatcher.ToggleMessageCompanion.add(this);
            }
            return ColorUtils();
        } finally {
            Dispatcher dispatcher2 = this.FlutterError.ColorUtilsCompanion;
            dispatcher2.ColorUtils(dispatcher2.ToggleMessageCompanion, this);
        }
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Call
    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessage.IsEnabledMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.cloud.ai.network.okhttp3.Response ColorUtils() throws java.lang.Throwable {
        /*
            r11 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.tencent.cloud.ai.network.okhttp3.OkHttpClient r0 = r11.FlutterError
            java.util.List<com.tencent.cloud.ai.network.okhttp3.Interceptor> r0 = r0.WakelockPlusApi
            r1.addAll(r0)
            com.tencent.cloud.ai.network.okhttp3.internal.http.RetryAndFollowUpInterceptor r0 = new com.tencent.cloud.ai.network.okhttp3.internal.http.RetryAndFollowUpInterceptor
            com.tencent.cloud.ai.network.okhttp3.OkHttpClient r2 = r11.FlutterError
            r0.<init>(r2)
            r1.add(r0)
            com.tencent.cloud.ai.network.okhttp3.internal.http.BridgeInterceptor r0 = new com.tencent.cloud.ai.network.okhttp3.internal.http.BridgeInterceptor
            com.tencent.cloud.ai.network.okhttp3.OkHttpClient r2 = r11.FlutterError
            com.tencent.cloud.ai.network.okhttp3.l r2 = r2.ArtificialStackFrames
            r0.<init>(r2)
            r1.add(r0)
            com.tencent.cloud.ai.network.okhttp3.OkHttpClient r0 = r11.FlutterError
            com.tencent.cloud.ai.network.okhttp3.internal.cache.d r0 = r0.WakelockPlusApiCodec
            com.tencent.cloud.ai.network.okhttp3.internal.cache.CacheInterceptor r2 = new com.tencent.cloud.ai.network.okhttp3.internal.cache.CacheInterceptor
            r2.<init>(r0)
            r1.add(r2)
            com.tencent.cloud.ai.network.okhttp3.internal.connection.ConnectInterceptor r0 = new com.tencent.cloud.ai.network.okhttp3.internal.connection.ConnectInterceptor
            com.tencent.cloud.ai.network.okhttp3.OkHttpClient r2 = r11.FlutterError
            r0.<init>(r2)
            r1.add(r0)
            boolean r0 = r11.ColorUtilsCompanion
            if (r0 != 0) goto L43
            com.tencent.cloud.ai.network.okhttp3.OkHttpClient r0 = r11.FlutterError
            java.util.List<com.tencent.cloud.ai.network.okhttp3.Interceptor> r0 = r0.Messages_gKt
            r1.addAll(r0)
        L43:
            com.tencent.cloud.ai.network.okhttp3.internal.http.CallServerInterceptor r0 = new com.tencent.cloud.ai.network.okhttp3.internal.http.CallServerInterceptor
            boolean r2 = r11.ColorUtilsCompanion
            r0.<init>(r2)
            r1.add(r0)
            com.tencent.cloud.ai.network.okhttp3.internal.connection.j r2 = r11.IsEnabledMessage
            com.tencent.cloud.ai.network.okhttp3.Request r5 = r11.IsEnabledMessageCompanion
            com.tencent.cloud.ai.network.okhttp3.OkHttpClient r0 = r11.FlutterError
            int r7 = r0.ICustomTabsServiceStub
            com.tencent.cloud.ai.network.okhttp3.OkHttpClient r0 = r11.FlutterError
            com.tencent.cloud.ai.network.okhttp3.internal.http.RealInterceptorChain r10 = new com.tencent.cloud.ai.network.okhttp3.internal.http.RealInterceptorChain
            r3 = 0
            r4 = 0
            int r8 = r0.IEngagementSignalsCallback
            com.tencent.cloud.ai.network.okhttp3.OkHttpClient r0 = r11.FlutterError
            int r9 = r0.FlutterError
            r0 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = 0
            com.tencent.cloud.ai.network.okhttp3.Request r1 = r11.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8d
            com.tencent.cloud.ai.network.okhttp3.internal.connection.j r2 = r10.FlutterError     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8d
            com.tencent.cloud.ai.network.okhttp3.internal.connection.b r3 = r10.ColorUtils     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8d
            com.tencent.cloud.ai.network.okhttp3.Response r1 = r10.ColorUtilsCompanion(r1, r2, r3)     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8d
            com.tencent.cloud.ai.network.okhttp3.internal.connection.j r2 = r11.IsEnabledMessage     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8d
            boolean r2 = r2.ColorUtils()     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8d
            if (r2 != 0) goto L7f
            com.tencent.cloud.ai.network.okhttp3.internal.connection.j r2 = r11.IsEnabledMessage
            r2.FlutterError(r0)
            return r1
        L7f:
            com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(r1)     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8d
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8d
            java.lang.String r2 = "Canceled"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8d
            throw r1     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8d
        L8a:
            r1 = move-exception
            r2 = 0
            goto L97
        L8d:
            r1 = move-exception
            com.tencent.cloud.ai.network.okhttp3.internal.connection.j r2 = r11.IsEnabledMessage     // Catch: java.lang.Throwable -> L95
            java.io.IOException r1 = r2.FlutterError(r1)     // Catch: java.lang.Throwable -> L95
            throw r1     // Catch: java.lang.Throwable -> L95
        L95:
            r1 = move-exception
            r2 = 1
        L97:
            if (r2 != 0) goto L9e
            com.tencent.cloud.ai.network.okhttp3.internal.connection.j r2 = r11.IsEnabledMessage
            r2.FlutterError(r0)
        L9e:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.r.ColorUtils():com.tencent.cloud.ai.network.okhttp3.Response");
    }

    public final Object clone() {
        OkHttpClient okHttpClient = this.FlutterError;
        r rVar = new r(okHttpClient, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        rVar.IsEnabledMessage = new com.tencent.cloud.ai.network.okhttp3.internal.connection.j(okHttpClient, rVar);
        return rVar;
    }
}
