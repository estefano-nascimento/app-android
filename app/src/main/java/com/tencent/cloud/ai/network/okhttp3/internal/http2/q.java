package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import android.support.v4.media.session.PlaybackStateCompat;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.tencent.cloud.ai.network.okio.w;
import com.tencent.cloud.ai.network.okio.x;
import java.io.EOFException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.RejectedExecutionException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class q {
    public static final /* synthetic */ boolean IsEnabledMessageCompanion = true;
    public long ColorUtils = 0;
    public long ColorUtilsCompanion;
    public final int FlutterError;
    public final f IsEnabledMessage;
    public boolean Messages_gKt;
    public final c ToggleMessage;
    public final b ToggleMessageCompanion;
    public final a WakelockPlusApi;

    @Nullable
    public IOException WakelockPlusApiCodec;
    public final Deque<com.tencent.cloud.ai.network.okhttp3.o> WakelockPlusApiCompanion;
    public final c WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Nullable
    public com.tencent.cloud.ai.network.okhttp3.internal.http2.b WakelockPlusApiCompanioncodec2;

    public final class a implements com.tencent.cloud.ai.network.okio.v {
        public static final /* synthetic */ boolean FlutterError = true;
        public final com.tencent.cloud.ai.network.okio.e ColorUtils = new com.tencent.cloud.ai.network.okio.e();
        public boolean ColorUtilsCompanion;
        public boolean IsEnabledMessageCompanion;

        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:93:0x006d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void IsEnabledMessage(boolean r12) throws java.net.SocketTimeoutException {
            /*
                r11 = this;
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r0 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this
                monitor-enter(r0)
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r1 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> Lbe
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q$c r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.Throwable -> Lbe
                r1.ColorUtilsCompanion()     // Catch: java.lang.Throwable -> Lbe
            La:
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r1 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> Laa
                long r1 = r1.ColorUtilsCompanion     // Catch: java.lang.Throwable -> Laa
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 > 0) goto L35
                boolean r1 = r11.ColorUtilsCompanion     // Catch: java.lang.Throwable -> Laa
                if (r1 != 0) goto L35
                boolean r1 = r11.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> Laa
                if (r1 != 0) goto L35
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r1 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> Laa
                com.tencent.cloud.ai.network.okhttp3.internal.http2.b r1 = r1.WakelockPlusApiCompanioncodec2     // Catch: java.lang.Throwable -> Laa
                if (r1 != 0) goto L35
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r1 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> Laa
                r1.wait()     // Catch: java.lang.InterruptedException -> L28 java.lang.Throwable -> Laa
                goto La
            L28:
                java.lang.Thread r12 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> Laa
                r12.interrupt()     // Catch: java.lang.Throwable -> Laa
                java.io.InterruptedIOException r12 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> Laa
                r12.<init>()     // Catch: java.lang.Throwable -> Laa
                throw r12     // Catch: java.lang.Throwable -> Laa
            L35:
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r1 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> Lbe
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q$c r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.Throwable -> Lbe
                boolean r1 = r1.IsEnabledMessageCompanion()     // Catch: java.lang.Throwable -> Lbe
                if (r1 != 0) goto La2
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r1 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> Lbe
                r1.IsEnabledMessageCompanion()     // Catch: java.lang.Throwable -> Lbe
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r1 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> Lbe
                long r1 = r1.ColorUtilsCompanion     // Catch: java.lang.Throwable -> Lbe
                com.tencent.cloud.ai.network.okio.e r3 = r11.ColorUtils     // Catch: java.lang.Throwable -> Lbe
                long r3 = r3.IsEnabledMessage     // Catch: java.lang.Throwable -> Lbe
                long r9 = java.lang.Math.min(r1, r3)     // Catch: java.lang.Throwable -> Lbe
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r1 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> Lbe
                long r2 = r1.ColorUtilsCompanion     // Catch: java.lang.Throwable -> Lbe
                long r2 = r2 - r9
                r1.ColorUtilsCompanion = r2     // Catch: java.lang.Throwable -> Lbe
                monitor-exit(r0)
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r0 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q$c r0 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0
                r0.ColorUtilsCompanion()
                if (r12 == 0) goto L6d
                com.tencent.cloud.ai.network.okio.e r12 = r11.ColorUtils     // Catch: java.lang.Throwable -> L6b
                long r0 = r12.IsEnabledMessage     // Catch: java.lang.Throwable -> L6b
                int r12 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r12 != 0) goto L6d
                r12 = 1
                goto L6e
            L6b:
                r12 = move-exception
                goto L8f
            L6d:
                r12 = 0
            L6e:
                r7 = r12
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r12 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> L6b
                com.tencent.cloud.ai.network.okhttp3.internal.http2.f r5 = r12.IsEnabledMessage     // Catch: java.lang.Throwable -> L6b
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r12 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> L6b
                int r6 = r12.FlutterError     // Catch: java.lang.Throwable -> L6b
                com.tencent.cloud.ai.network.okio.e r8 = r11.ColorUtils     // Catch: java.lang.Throwable -> L6b
                r5.FlutterError(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6b
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r12 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q$c r12 = r12.WakelockPlusApiCompanionExternalSyntheticLambda0
                boolean r12 = r12.IsEnabledMessageCompanion()
                if (r12 != 0) goto L87
                return
            L87:
                java.net.SocketTimeoutException r12 = new java.net.SocketTimeoutException
                java.lang.String r0 = "timeout"
                r12.<init>(r0)
                throw r12
            L8f:
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r0 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q$c r0 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0
                boolean r0 = r0.IsEnabledMessageCompanion()
                if (r0 == 0) goto La1
                java.net.SocketTimeoutException r12 = new java.net.SocketTimeoutException
                java.lang.String r0 = "timeout"
                r12.<init>(r0)
                throw r12
            La1:
                throw r12
            La2:
                java.net.SocketTimeoutException r12 = new java.net.SocketTimeoutException     // Catch: java.lang.Throwable -> Lbe
                java.lang.String r1 = "timeout"
                r12.<init>(r1)     // Catch: java.lang.Throwable -> Lbe
                throw r12     // Catch: java.lang.Throwable -> Lbe
            Laa:
                r12 = move-exception
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q r1 = com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this     // Catch: java.lang.Throwable -> Lbe
                com.tencent.cloud.ai.network.okhttp3.internal.http2.q$c r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.Throwable -> Lbe
                boolean r1 = r1.IsEnabledMessageCompanion()     // Catch: java.lang.Throwable -> Lbe
                if (r1 == 0) goto Lbd
                java.net.SocketTimeoutException r12 = new java.net.SocketTimeoutException     // Catch: java.lang.Throwable -> Lbe
                java.lang.String r1 = "timeout"
                r12.<init>(r1)     // Catch: java.lang.Throwable -> Lbe
                throw r12     // Catch: java.lang.Throwable -> Lbe
            Lbd:
                throw r12     // Catch: java.lang.Throwable -> Lbe
            Lbe:
                r12 = move-exception
                monitor-exit(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.http2.q.a.IsEnabledMessage(boolean):void");
        }

        @Override // com.tencent.cloud.ai.network.okio.v
        public final void FlutterError(com.tencent.cloud.ai.network.okio.e eVar, long j) throws SocketTimeoutException {
            if (!FlutterError && Thread.holdsLock(q.this)) {
                throw new AssertionError();
            }
            this.ColorUtils.FlutterError(eVar, j);
            while (this.ColorUtils.IsEnabledMessage >= PlaybackStateCompat.ACTION_PREPARE) {
                IsEnabledMessage(false);
            }
        }

        @Override // com.tencent.cloud.ai.network.okio.v
        public final x IsEnabledMessage() {
            return q.this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        @Override // com.tencent.cloud.ai.network.okio.v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws SocketTimeoutException {
            if (!FlutterError && Thread.holdsLock(q.this)) {
                throw new AssertionError();
            }
            synchronized (q.this) {
                if (this.IsEnabledMessageCompanion) {
                    return;
                }
                if (!q.this.WakelockPlusApi.ColorUtilsCompanion) {
                    if (this.ColorUtils.IsEnabledMessage > 0) {
                        while (this.ColorUtils.IsEnabledMessage > 0) {
                            IsEnabledMessage(true);
                        }
                    } else {
                        q qVar = q.this;
                        qVar.IsEnabledMessage.FlutterError(qVar.FlutterError, true, null, 0L);
                    }
                }
                synchronized (q.this) {
                    this.IsEnabledMessageCompanion = true;
                }
                q.this.IsEnabledMessage.ColorUtils();
                q.this.IsEnabledMessage();
            }
        }

        @Override // com.tencent.cloud.ai.network.okio.v, java.io.Flushable
        public final void flush() throws SocketTimeoutException {
            if (!FlutterError && Thread.holdsLock(q.this)) {
                throw new AssertionError();
            }
            synchronized (q.this) {
                q.this.IsEnabledMessageCompanion();
            }
            while (this.ColorUtils.IsEnabledMessage > 0) {
                IsEnabledMessage(false);
                q.this.IsEnabledMessage.ColorUtils();
            }
        }
    }

    public final class b implements w {
        public static final /* synthetic */ boolean ColorUtilsCompanion = true;
        public com.tencent.cloud.ai.network.okhttp3.o FlutterError;
        public final long IsEnabledMessageCompanion;
        public boolean Messages_gKt;
        public boolean ToggleMessage;
        public final com.tencent.cloud.ai.network.okio.e IsEnabledMessage = new com.tencent.cloud.ai.network.okio.e();
        public final com.tencent.cloud.ai.network.okio.e ColorUtils = new com.tencent.cloud.ai.network.okio.e();

        public b(long j) {
            this.IsEnabledMessageCompanion = j;
        }

        /* JADX WARN: Code restructure failed: missing block: B:115:0x00b0, code lost:
        
            r12 = -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x00b9, code lost:
        
            if (com.tencent.cloud.ai.network.okhttp3.internal.http2.q.this.ToggleMessage.IsEnabledMessageCompanion() != false) goto L126;
         */
        /* JADX WARN: Code restructure failed: missing block: B:127:0x00cf, code lost:
        
            throw new java.net.SocketTimeoutException(com.adobe.marketing.mobile.signal.internal.SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
         */
        @Override // com.tencent.cloud.ai.network.okio.w
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final long ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.e r12, long r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.http2.q.b.ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.e, long):long");
        }

        public final void ColorUtilsCompanion(long j) {
            if (!ColorUtilsCompanion && Thread.holdsLock(q.this)) {
                throw new AssertionError();
            }
            q.this.IsEnabledMessage.ColorUtils(j);
        }

        @Override // com.tencent.cloud.ai.network.okio.w
        public final x IsEnabledMessage() {
            return q.this.ToggleMessage;
        }

        @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long j;
            synchronized (q.this) {
                this.Messages_gKt = true;
                j = this.ColorUtils.IsEnabledMessage;
                com.tencent.cloud.ai.network.okio.e eVar = this.ColorUtils;
                try {
                    eVar.IsEnabledMessage(eVar.IsEnabledMessage);
                    q.this.notifyAll();
                } catch (EOFException e) {
                    throw new AssertionError(e);
                }
            }
            if (j > 0) {
                ColorUtilsCompanion(j);
            }
            q.this.IsEnabledMessage();
        }
    }

    public class c extends com.tencent.cloud.ai.network.okio.c {
        public c() {
        }

        @Override // com.tencent.cloud.ai.network.okio.c
        public final void ColorUtils() {
            q qVar = q.this;
            com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.CANCEL;
            if (qVar.IsEnabledMessageCompanion(bVar, null)) {
                qVar.IsEnabledMessage.IsEnabledMessage(qVar.FlutterError, bVar);
            }
            f fVar = q.this.IsEnabledMessage;
            synchronized (fVar) {
                if (fVar.ICustomTabsCallback < fVar.ArtificialStackFrames) {
                    return;
                }
                fVar.ArtificialStackFrames++;
                fVar._CREATION = System.nanoTime() + C.NANOS_PER_SECOND;
                try {
                    fVar.WakelockPlusApiCompanion.execute(new g(fVar, "OkHttp %s ping", fVar.ToggleMessage));
                } catch (RejectedExecutionException unused) {
                }
            }
        }

        @Override // com.tencent.cloud.ai.network.okio.c
        public final IOException ColorUtilsCompanion(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    public q(int i, f fVar, boolean z, boolean z2, @Nullable com.tencent.cloud.ai.network.okhttp3.o oVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.WakelockPlusApiCompanion = arrayDeque;
        this.ToggleMessage = new c();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new c();
        if (fVar == null) {
            throw new NullPointerException("connection == null");
        }
        this.FlutterError = i;
        this.IsEnabledMessage = fVar;
        this.ColorUtilsCompanion = (fVar.ICustomTabsCallbackStubProxy.FlutterError & 128) != 0 ? r7.IsEnabledMessage[7] : 65535;
        b bVar = new b((fVar.ICustomTabsCallbackStub.FlutterError & 128) != 0 ? r8.IsEnabledMessage[7] : 65535);
        this.ToggleMessageCompanion = bVar;
        a aVar = new a();
        this.WakelockPlusApi = aVar;
        bVar.ToggleMessage = z2;
        aVar.ColorUtilsCompanion = z;
        if (oVar != null) {
            arrayDeque.add(oVar);
        }
        if (ColorUtils() && oVar != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!ColorUtils() && oVar == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    public final void ColorUtils(com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar, @Nullable IOException iOException) {
        if (IsEnabledMessageCompanion(bVar, iOException)) {
            f fVar = this.IsEnabledMessage;
            fVar.ICustomTabsServiceDefault.IsEnabledMessageCompanion(this.FlutterError, bVar);
        }
    }

    public final boolean ColorUtilsCompanion() {
        synchronized (this) {
            if (this.WakelockPlusApiCompanioncodec2 != null) {
                return false;
            }
            b bVar = this.ToggleMessageCompanion;
            if (bVar.ToggleMessage || bVar.Messages_gKt) {
                a aVar = this.WakelockPlusApi;
                if (aVar.ColorUtilsCompanion || aVar.IsEnabledMessageCompanion) {
                    if (this.Messages_gKt) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public final com.tencent.cloud.ai.network.okio.v FlutterError() {
        synchronized (this) {
            if (!this.Messages_gKt && !ColorUtils()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.WakelockPlusApi;
    }

    public final boolean IsEnabledMessageCompanion(com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar, @Nullable IOException iOException) {
        if (!IsEnabledMessageCompanion && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.WakelockPlusApiCompanioncodec2 != null) {
                return false;
            }
            if (this.ToggleMessageCompanion.ToggleMessage && this.WakelockPlusApi.ColorUtilsCompanion) {
                return false;
            }
            this.WakelockPlusApiCompanioncodec2 = bVar;
            this.WakelockPlusApiCodec = iOException;
            notifyAll();
            this.IsEnabledMessage.ColorUtils(this.FlutterError);
            return true;
        }
    }

    public final boolean ColorUtils() {
        return this.IsEnabledMessage.ColorUtils == ((this.FlutterError & 1) == 1);
    }

    public final void FlutterError(com.tencent.cloud.ai.network.okhttp3.o oVar, boolean z) {
        boolean zColorUtilsCompanion;
        if (!IsEnabledMessageCompanion && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.Messages_gKt && z) {
                this.ToggleMessageCompanion.FlutterError = oVar;
            } else {
                this.Messages_gKt = true;
                this.WakelockPlusApiCompanion.add(oVar);
            }
            if (z) {
                this.ToggleMessageCompanion.ToggleMessage = true;
            }
            zColorUtilsCompanion = ColorUtilsCompanion();
            notifyAll();
        }
        if (zColorUtilsCompanion) {
            return;
        }
        this.IsEnabledMessage.ColorUtils(this.FlutterError);
    }

    public final void IsEnabledMessageCompanion() throws IOException {
        a aVar = this.WakelockPlusApi;
        if (!aVar.IsEnabledMessageCompanion) {
            if (aVar.ColorUtilsCompanion) {
                throw new IOException("stream finished");
            }
            if (this.WakelockPlusApiCompanioncodec2 != null) {
                IOException iOException = this.WakelockPlusApiCodec;
                if (iOException != null) {
                    throw iOException;
                }
                throw new v(this.WakelockPlusApiCompanioncodec2);
            }
            return;
        }
        throw new IOException("stream closed");
    }

    public final void IsEnabledMessage() {
        boolean z;
        boolean zColorUtilsCompanion;
        if (!IsEnabledMessageCompanion && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = !this.ToggleMessageCompanion.ToggleMessage && this.ToggleMessageCompanion.Messages_gKt && (this.WakelockPlusApi.ColorUtilsCompanion || this.WakelockPlusApi.IsEnabledMessageCompanion);
            zColorUtilsCompanion = ColorUtilsCompanion();
        }
        if (!z) {
            if (zColorUtilsCompanion) {
                return;
            }
            this.IsEnabledMessage.ColorUtils(this.FlutterError);
        } else {
            com.tencent.cloud.ai.network.okhttp3.internal.http2.b bVar = com.tencent.cloud.ai.network.okhttp3.internal.http2.b.CANCEL;
            if (IsEnabledMessageCompanion(bVar, null)) {
                this.IsEnabledMessage.ICustomTabsServiceDefault.IsEnabledMessageCompanion(this.FlutterError, bVar);
            }
        }
    }
}
