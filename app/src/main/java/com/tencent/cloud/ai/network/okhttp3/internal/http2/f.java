package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import com.tencent.cloud.ai.network.okhttp3.internal.http2.p;
import com.tencent.cloud.ai.network.okio.ByteString;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements Closeable {
    public static final ExecutorService IsEnabledMessage = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage("OkHttp Http2Connection", true));
    public static final /* synthetic */ boolean IsEnabledMessageCompanion = true;
    public final boolean ColorUtils;
    public final e ColorUtilsCompanion;
    public final u ICustomTabsCallbackStubProxy;
    public final g ICustomTabsCallback_Parcel;
    public final Socket ICustomTabsService;
    public final r ICustomTabsServiceDefault;
    public final Set<Integer> ICustomTabsServiceStub;
    public int Messages_gKt;
    public final String ToggleMessage;
    public boolean ToggleMessageCompanion;
    public int WakelockPlusApi;
    public final ScheduledExecutorService WakelockPlusApiCompanion;
    public final ExecutorService WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final t WakelockPlusApiCompanionExternalSyntheticLambda1;
    public long _BOUNDARY;
    public final Map<Integer, q> FlutterError = new LinkedHashMap();
    public long WakelockPlusApiCodec = 0;
    public long WakelockPlusApiCompanioncodec2 = 0;
    public long ArtificialStackFrames = 0;
    public long ICustomTabsCallback = 0;
    public long ICustomTabsCallbackDefault = 0;
    public long _CREATION = 0;
    public long CoroutineDebuggingKt = 0;
    public u ICustomTabsCallbackStub = new u();

    public class a extends com.tencent.cloud.ai.network.okhttp3.internal.b {
        public final /* synthetic */ com.tencent.cloud.ai.network.okhttp3.internal.http2.b ColorUtils;
        public final /* synthetic */ int ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, int i, com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar) {
            super(str, objArr);
            this.ColorUtilsCompanion = i;
            this.ColorUtils = bVar;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
        public final void FlutterError() {
            try {
                f fVar = f.this;
                fVar.ICustomTabsServiceDefault.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils);
            } catch (IOException e) {
                f fVar2 = f.this;
                com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.PROTOCOL_ERROR;
                fVar2.ColorUtilsCompanion(bVar, bVar, e);
            }
        }
    }

    public class b extends com.tencent.cloud.ai.network.okhttp3.internal.b {
        public final /* synthetic */ long ColorUtils;
        public final /* synthetic */ int ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, int i, long j) {
            super(str, objArr);
            this.ColorUtilsCompanion = i;
            this.ColorUtils = j;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
        public final void FlutterError() {
            try {
                f.this.ICustomTabsServiceDefault.FlutterError(this.ColorUtilsCompanion, this.ColorUtils);
            } catch (IOException e) {
                f fVar = f.this;
                com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.PROTOCOL_ERROR;
                fVar.ColorUtilsCompanion(bVar, bVar, e);
            }
        }
    }

    public static class c {
        public com.tencent.cloud.ai.network.okio.f ColorUtilsCompanion;
        public Socket FlutterError;
        public com.tencent.cloud.ai.network.okio.g IsEnabledMessage;
        public String IsEnabledMessageCompanion;
        public int WakelockPlusApiCompanion;
        public e ColorUtils = e._BOUNDARY;
        public t Messages_gKt = t.ColorUtilsCompanion;
        public boolean ToggleMessageCompanion = true;
    }

    public final class d extends com.tencent.cloud.ai.network.okhttp3.internal.b {
        @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
        public final void FlutterError() {
            boolean z;
            synchronized (f.this) {
                if (f.this.WakelockPlusApiCompanioncodec2 < f.this.WakelockPlusApiCodec) {
                    z = true;
                } else {
                    f.this.WakelockPlusApiCodec++;
                    z = false;
                }
            }
            if (z) {
                f fVar = f.this;
                com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.PROTOCOL_ERROR;
                fVar.ColorUtilsCompanion(bVar, bVar, null);
            } else {
                f fVar2 = f.this;
                try {
                    fVar2.ICustomTabsServiceDefault.IsEnabledMessage(false, 1, 0);
                } catch (IOException e) {
                    com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar2 = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.PROTOCOL_ERROR;
                    fVar2.ColorUtilsCompanion(bVar2, bVar2, e);
                }
            }
        }

        public d() {
            super("OkHttp %s ping", f.this.ToggleMessage);
        }
    }

    public static abstract class e {
        public static final e _BOUNDARY = new a();

        public class a extends e {
            @Override // com.tencent.cloud.ai.network.okhttp3.internal.http2.f.e
            public final void IsEnabledMessageCompanion(q qVar) {
                com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.REFUSED_STREAM;
                if (qVar.IsEnabledMessageCompanion(bVar, null)) {
                    f fVar = qVar.IsEnabledMessage;
                    fVar.ICustomTabsServiceDefault.IsEnabledMessageCompanion(qVar.FlutterError, bVar);
                }
            }
        }

        public void IsEnabledMessage(f fVar) {
        }

        public abstract void IsEnabledMessageCompanion(q qVar);
    }

    /* JADX INFO: renamed from: com.tencent.cloud.ai.network.okhttp3.internal.http2.f$f, reason: collision with other inner class name */
    public final class C0254f extends com.tencent.cloud.ai.network.okhttp3.internal.b {
        public final boolean ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
        public final void FlutterError() {
            f fVar = f.this;
            try {
                fVar.ICustomTabsServiceDefault.IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessage, this.FlutterError);
            } catch (IOException e) {
                com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.PROTOCOL_ERROR;
                fVar.ColorUtilsCompanion(bVar, bVar, e);
            }
        }

        public C0254f(int i, int i2) {
            super("OkHttp %s ping %08x%08x", f.this.ToggleMessage, Integer.valueOf(i), Integer.valueOf(i2));
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessage = i;
            this.FlutterError = i2;
        }
    }

    public class g extends com.tencent.cloud.ai.network.okhttp3.internal.b implements p.b {
        public final p ColorUtils;

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
        public final void FlutterError() throws Throwable {
            Throwable th;
            com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar;
            com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar2;
            com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar3 = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.INTERNAL_ERROR;
            IOException e = null;
            try {
                p pVar = this.ColorUtils;
                if (!pVar.IsEnabledMessage) {
                    ByteString byteStringIsEnabledMessageCompanion = pVar.ColorUtilsCompanion.IsEnabledMessageCompanion(com.tencent.cloud.ai.network.okhttp3.internal.http2.e.ColorUtilsCompanion.FlutterError());
                    Logger logger = p.ColorUtils;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion("<< CONNECTION %s", byteStringIsEnabledMessageCompanion.ColorUtilsCompanion()));
                    }
                    if (!com.tencent.cloud.ai.network.okhttp3.internal.http2.e.ColorUtilsCompanion.equals(byteStringIsEnabledMessageCompanion)) {
                        com.tencent.cloud.ai.network.okhttp3.internal.http2.e.ColorUtilsCompanion("Expected a connection header but was %s", byteStringIsEnabledMessageCompanion.WakelockPlusApiCompanion());
                        throw null;
                    }
                } else if (!pVar.ColorUtils(true, this)) {
                    com.tencent.cloud.ai.network.okhttp3.internal.http2.e.ColorUtilsCompanion("Required SETTINGS preface not received", new Object[0]);
                    throw null;
                }
                while (this.ColorUtils.ColorUtils(false, this)) {
                }
                bVar = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.NO_ERROR;
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar3;
                f.this.ColorUtilsCompanion(bVar, bVar3, e);
                com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(this.ColorUtils);
                throw th;
            }
            try {
                try {
                    bVar2 = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.CANCEL;
                } catch (Throwable th3) {
                    th = th3;
                    f.this.ColorUtilsCompanion(bVar, bVar3, e);
                    com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(this.ColorUtils);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                bVar = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.PROTOCOL_ERROR;
                bVar2 = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.PROTOCOL_ERROR;
            }
            f.this.ColorUtilsCompanion(bVar, bVar2, e);
            com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(this.ColorUtils);
        }

        public g(p pVar) {
            super("OkHttp %s", f.this.ToggleMessage);
            this.ColorUtils = pVar;
        }
    }

    public f(c cVar) {
        u uVar = new u();
        this.ICustomTabsCallbackStubProxy = uVar;
        this.ICustomTabsServiceStub = new LinkedHashSet();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = cVar.Messages_gKt;
        boolean z = cVar.ToggleMessageCompanion;
        this.ColorUtils = z;
        this.ColorUtilsCompanion = cVar.ColorUtils;
        int i = z ? 1 : 2;
        this.WakelockPlusApi = i;
        if (cVar.ToggleMessageCompanion) {
            this.WakelockPlusApi = i + 2;
        }
        if (cVar.ToggleMessageCompanion) {
            this.ICustomTabsCallbackStub.IsEnabledMessageCompanion(7, 16777216);
        }
        String str = cVar.IsEnabledMessageCompanion;
        this.ToggleMessage = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion("OkHttp %s Writer", str), false));
        this.WakelockPlusApiCompanion = scheduledThreadPoolExecutor;
        if (cVar.WakelockPlusApiCompanion != 0) {
            d dVar = new d();
            long j = cVar.WakelockPlusApiCompanion;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(dVar, j, j, TimeUnit.MILLISECONDS);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion("OkHttp %s Push Observer", str), true));
        uVar.IsEnabledMessageCompanion(7, 65535);
        uVar.IsEnabledMessageCompanion(5, 16384);
        this._BOUNDARY = (uVar.FlutterError & 128) != 0 ? uVar.IsEnabledMessage[7] : 65535;
        this.ICustomTabsService = cVar.FlutterError;
        this.ICustomTabsServiceDefault = new r(cVar.ColorUtilsCompanion, z);
        this.ICustomTabsCallback_Parcel = new g(new p(cVar.IsEnabledMessage, z));
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(f fVar) {
        fVar.ToggleMessageCompanion = true;
        return true;
    }

    public static boolean FlutterError(int i) {
        return i != 0 && (i & 1) == 0;
    }

    public final q ColorUtils(int i) {
        q qVarRemove;
        synchronized (this) {
            qVarRemove = this.FlutterError.remove(Integer.valueOf(i));
            notifyAll();
        }
        return qVarRemove;
    }

    public final void ColorUtils() {
        r rVar = this.ICustomTabsServiceDefault;
        synchronized (rVar) {
            if (rVar.WakelockPlusApi) {
                throw new IOException("closed");
            }
            rVar.ColorUtils.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ColorUtilsCompanion(com.tencent.cloud.ai.network.okhttp3.internal.http2.b.NO_ERROR, com.tencent.cloud.ai.network.okhttp3.internal.http2.b.CANCEL, null);
    }

    public final void ColorUtils(long j) {
        synchronized (this) {
            long j2 = this.CoroutineDebuggingKt + j;
            this.CoroutineDebuggingKt = j2;
            if (j2 >= ((this.ICustomTabsCallbackStub.FlutterError & 128) != 0 ? r3.IsEnabledMessage[7] : 65535) / 2) {
                IsEnabledMessageCompanion(0, this.CoroutineDebuggingKt);
                this.CoroutineDebuggingKt = 0L;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.ICustomTabsServiceDefault.IsEnabledMessage);
        r6 = r2;
        r8._BOUNDARY -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(int r9, boolean r10, com.tencent.cloud.ai.network.okio.e r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            com.tencent.cloud.ai.network.okhttp3.internal.http2.r r12 = r8.ICustomTabsServiceDefault
            r12.ColorUtilsCompanion(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L65
            monitor-enter(r8)
        L12:
            long r4 = r8._BOUNDARY     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L30
            java.util.Map<java.lang.Integer, com.tencent.cloud.ai.network.okhttp3.internal.http2.q> r2 = r8.FlutterError     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            if (r2 == 0) goto L28
            r8.wait()     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            goto L12
        L28:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            throw r9     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
        L30:
            long r4 = java.lang.Math.min(r12, r4)     // Catch: java.lang.Throwable -> L54
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L54
            com.tencent.cloud.ai.network.okhttp3.internal.http2.r r4 = r8.ICustomTabsServiceDefault     // Catch: java.lang.Throwable -> L54
            int r4 = r4.IsEnabledMessage     // Catch: java.lang.Throwable -> L54
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L54
            long r4 = r8._BOUNDARY     // Catch: java.lang.Throwable -> L54
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L54
            long r4 = r4 - r6
            r8._BOUNDARY = r4     // Catch: java.lang.Throwable -> L54
            monitor-exit(r8)
            long r12 = r12 - r6
            com.tencent.cloud.ai.network.okhttp3.internal.http2.r r4 = r8.ICustomTabsServiceDefault
            if (r10 == 0) goto L4f
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L4f
            r5 = 1
            goto L50
        L4f:
            r5 = r3
        L50:
            r4.ColorUtilsCompanion(r5, r9, r11, r2)
            goto Ld
        L54:
            r9 = move-exception
            goto L63
        L56:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L54
            r9.interrupt()     // Catch: java.lang.Throwable -> L54
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L54
            r9.<init>()     // Catch: java.lang.Throwable -> L54
            throw r9     // Catch: java.lang.Throwable -> L54
        L63:
            monitor-exit(r8)
            throw r9
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.http2.f.FlutterError(int, boolean, com.tencent.cloud.ai.network.okio.e, long):void");
    }

    public final void IsEnabledMessage(int i, com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar) {
        try {
            this.WakelockPlusApiCompanion.execute(new a("OkHttp %s stream %d", new Object[]{this.ToggleMessage, Integer.valueOf(i)}, i, bVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void IsEnabledMessageCompanion(int i, long j) {
        try {
            this.WakelockPlusApiCompanion.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.ToggleMessage, Integer.valueOf(i)}, i, j));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void ColorUtils(com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar) {
        synchronized (this.ICustomTabsServiceDefault) {
            synchronized (this) {
                if (this.ToggleMessageCompanion) {
                    return;
                }
                this.ToggleMessageCompanion = true;
                int i = this.Messages_gKt;
                r rVar = this.ICustomTabsServiceDefault;
                byte[] bArr = com.tencent.cloud.ai.network.okhttp3.internal.c.FlutterError;
                synchronized (rVar) {
                    if (!rVar.WakelockPlusApi) {
                        if (bVar.WakelockPlusApiCodec != -1) {
                            rVar.IsEnabledMessage(0, bArr.length + 8, (byte) 7, (byte) 0);
                            rVar.ColorUtils.FlutterError(i);
                            rVar.ColorUtils.FlutterError(bVar.WakelockPlusApiCodec);
                            if (bArr.length > 0) {
                                rVar.ColorUtils.FlutterError(bArr);
                            }
                            rVar.ColorUtils.flush();
                        } else {
                            com.tencent.cloud.ai.network.okhttp3.internal.http2.e.IsEnabledMessageCompanion("errorCode.httpCode == -1", new Object[0]);
                            throw null;
                        }
                    } else {
                        throw new IOException("closed");
                    }
                }
            }
        }
    }

    public final void ColorUtilsCompanion(com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar, com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar2, @Nullable IOException iOException) {
        q[] qVarArr;
        if (!IsEnabledMessageCompanion && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        try {
            ColorUtils(bVar);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.FlutterError.isEmpty()) {
                qVarArr = null;
            } else {
                qVarArr = (q[]) this.FlutterError.values().toArray(new q[this.FlutterError.size()]);
                this.FlutterError.clear();
            }
        }
        if (qVarArr != null) {
            for (q qVar : qVarArr) {
                try {
                    qVar.ColorUtils(bVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.ICustomTabsServiceDefault.close();
        } catch (IOException unused3) {
        }
        try {
            this.ICustomTabsService.close();
        } catch (IOException unused4) {
        }
        this.WakelockPlusApiCompanion.shutdown();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.shutdown();
    }
}
