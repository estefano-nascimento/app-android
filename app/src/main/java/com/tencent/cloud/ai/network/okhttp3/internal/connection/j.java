package com.tencent.cloud.ai.network.okhttp3.internal.connection;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.tencent.cloud.ai.network.okhttp3.Call;
import com.tencent.cloud.ai.network.okhttp3.OkHttpClient;
import com.tencent.cloud.ai.network.okhttp3.Request;
import com.tencent.cloud.ai.network.okhttp3.m;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class j {
    public static final /* synthetic */ boolean ColorUtilsCompanion = true;

    @Nullable
    public com.tencent.cloud.ai.network.okhttp3.internal.connection.b ArtificialStackFrames;
    public final f ColorUtils;
    public final m FlutterError;
    public boolean ICustomTabsCallbackDefault;
    public final OkHttpClient IsEnabledMessage;
    public final Call IsEnabledMessageCompanion;
    public e Messages_gKt;

    @Nullable
    public Object ToggleMessage;
    public c ToggleMessageCompanion;
    public final com.tencent.cloud.ai.network.okio.c WakelockPlusApi;
    public boolean WakelockPlusApiCodec;
    public Request WakelockPlusApiCompanion;
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    public boolean WakelockPlusApiCompanioncodec2;

    public class a extends com.tencent.cloud.ai.network.okio.c {
        public a() {
        }

        @Override // com.tencent.cloud.ai.network.okio.c
        public final void ColorUtils() {
            j.this.IsEnabledMessage();
        }
    }

    public static final class b extends WeakReference<j> {
        public final Object ColorUtils;

        public b(j jVar, Object obj) {
            super(jVar);
            this.ColorUtils = obj;
        }
    }

    public j(OkHttpClient okHttpClient, Call call) {
        a aVar = new a();
        this.WakelockPlusApi = aVar;
        this.IsEnabledMessage = okHttpClient;
        this.ColorUtils = com.tencent.cloud.ai.network.okhttp3.internal.a.ColorUtils.FlutterError(okHttpClient.ICustomTabsCallbackStubProxy);
        this.IsEnabledMessageCompanion = call;
        this.FlutterError = okHttpClient.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils();
        aVar.IsEnabledMessage(okHttpClient.IEngagementSignalsCallbackDefault, TimeUnit.MILLISECONDS);
    }

    public final boolean ColorUtils() {
        boolean z;
        synchronized (this.ColorUtils) {
            z = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        return z;
    }

    public final void ColorUtilsCompanion() {
        synchronized (this.ColorUtils) {
            if (this.ICustomTabsCallbackDefault) {
                throw new IllegalStateException();
            }
            this.ArtificialStackFrames = null;
        }
    }

    @Nullable
    public final Socket FlutterError() {
        if (!ColorUtilsCompanion && !Thread.holdsLock(this.ColorUtils)) {
            throw new AssertionError();
        }
        int size = this.Messages_gKt.CoroutineDebuggingKt.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            if (this.Messages_gKt.CoroutineDebuggingKt.get(i).get() == this) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException();
        }
        e eVar = this.Messages_gKt;
        eVar.CoroutineDebuggingKt.remove(i);
        this.Messages_gKt = null;
        if (eVar.CoroutineDebuggingKt.isEmpty()) {
            eVar._CREATION = System.nanoTime();
            f fVar = this.ColorUtils;
            if (!f.ColorUtils && !Thread.holdsLock(fVar)) {
                throw new AssertionError();
            }
            if (eVar.WakelockPlusApiCodec || fVar.ColorUtilsCompanion == 0) {
                fVar.WakelockPlusApiCompanion.remove(eVar);
                return eVar.ColorUtilsCompanion;
            }
            fVar.notifyAll();
        }
        return null;
    }

    public final void FlutterError(e eVar) {
        if (!ColorUtilsCompanion && !Thread.holdsLock(this.ColorUtils)) {
            throw new AssertionError();
        }
        if (this.Messages_gKt != null) {
            throw new IllegalStateException();
        }
        this.Messages_gKt = eVar;
        eVar.CoroutineDebuggingKt.add(new b(this, this.ToggleMessage));
    }

    public final boolean IsEnabledMessageCompanion() {
        boolean z;
        synchronized (this.ColorUtils) {
            z = this.ArtificialStackFrames != null;
        }
        return z;
    }

    @Nullable
    public final IOException FlutterError(com.tencent.cloud.ai.network.okhttp3.internal.connection.b bVar, boolean z, boolean z2, @Nullable IOException iOException) {
        boolean z3;
        synchronized (this.ColorUtils) {
            com.tencent.cloud.ai.network.okhttp3.internal.connection.b bVar2 = this.ArtificialStackFrames;
            if (bVar != bVar2) {
                return iOException;
            }
            boolean z4 = true;
            if (z) {
                z3 = !this.WakelockPlusApiCompanioncodec2;
                this.WakelockPlusApiCompanioncodec2 = true;
            } else {
                z3 = false;
            }
            if (z2) {
                if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    z3 = true;
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
            }
            if (this.WakelockPlusApiCompanioncodec2 && this.WakelockPlusApiCompanionExternalSyntheticLambda0 && z3) {
                bVar2.IsEnabledMessageCompanion.FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda1++;
                this.ArtificialStackFrames = null;
            } else {
                z4 = false;
            }
            return z4 ? FlutterError(iOException, false) : iOException;
        }
    }

    @Nullable
    public final IOException FlutterError(@Nullable IOException iOException) {
        synchronized (this.ColorUtils) {
            this.ICustomTabsCallbackDefault = true;
        }
        return FlutterError(iOException, false);
    }

    @Nullable
    public final IOException FlutterError(@Nullable IOException iOException, boolean z) {
        Socket socketFlutterError;
        boolean z2;
        synchronized (this.ColorUtils) {
            if (z) {
                if (this.ArtificialStackFrames != null) {
                    throw new IllegalStateException("cannot release connection while it is in use");
                }
            }
            socketFlutterError = (this.Messages_gKt != null && this.ArtificialStackFrames == null && (z || this.ICustomTabsCallbackDefault)) ? FlutterError() : null;
            z2 = this.ICustomTabsCallbackDefault && this.ArtificialStackFrames == null;
        }
        com.tencent.cloud.ai.network.okhttp3.internal.c.FlutterError(socketFlutterError);
        if (!z2 || this.WakelockPlusApiCodec || !this.WakelockPlusApi.IsEnabledMessageCompanion()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x003b A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #0 {, blocks: (B:42:0x0004, B:44:0x000c, B:46:0x0010, B:49:0x0019, B:50:0x001e, B:51:0x001f, B:53:0x0023, B:55:0x0029, B:58:0x0032, B:59:0x0037, B:60:0x0038, B:61:0x003b), top: B:72:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage() {
        /*
            r4 = this;
            com.tencent.cloud.ai.network.okhttp3.internal.connection.f r0 = r4.ColorUtils
            monitor-enter(r0)
            r1 = 1
            r4.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1     // Catch: java.lang.Throwable -> L4e
            com.tencent.cloud.ai.network.okhttp3.internal.connection.b r1 = r4.ArtificialStackFrames     // Catch: java.lang.Throwable -> L4e
            com.tencent.cloud.ai.network.okhttp3.internal.connection.c r2 = r4.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L3b
            boolean r3 = com.tencent.cloud.ai.network.okhttp3.internal.connection.c.FlutterError     // Catch: java.lang.Throwable -> L4e
            if (r3 != 0) goto L1f
            com.tencent.cloud.ai.network.okhttp3.internal.connection.f r3 = r2.IsEnabledMessage     // Catch: java.lang.Throwable -> L4e
            boolean r3 = java.lang.Thread.holdsLock(r3)     // Catch: java.lang.Throwable -> L4e
            if (r3 == 0) goto L19
            goto L1f
        L19:
            java.lang.AssertionError r1 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L4e
            r1.<init>()     // Catch: java.lang.Throwable -> L4e
            throw r1     // Catch: java.lang.Throwable -> L4e
        L1f:
            com.tencent.cloud.ai.network.okhttp3.internal.connection.e r2 = r2.WakelockPlusApi     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L3b
            com.tencent.cloud.ai.network.okhttp3.internal.connection.c r2 = r4.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L4e
            boolean r3 = com.tencent.cloud.ai.network.okhttp3.internal.connection.c.FlutterError     // Catch: java.lang.Throwable -> L4e
            if (r3 != 0) goto L38
            com.tencent.cloud.ai.network.okhttp3.internal.connection.f r3 = r2.IsEnabledMessage     // Catch: java.lang.Throwable -> L4e
            boolean r3 = java.lang.Thread.holdsLock(r3)     // Catch: java.lang.Throwable -> L4e
            if (r3 == 0) goto L32
            goto L38
        L32:
            java.lang.AssertionError r1 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L4e
            r1.<init>()     // Catch: java.lang.Throwable -> L4e
            throw r1     // Catch: java.lang.Throwable -> L4e
        L38:
            com.tencent.cloud.ai.network.okhttp3.internal.connection.e r2 = r2.WakelockPlusApi     // Catch: java.lang.Throwable -> L4e
            goto L3d
        L3b:
            com.tencent.cloud.ai.network.okhttp3.internal.connection.e r2 = r4.Messages_gKt     // Catch: java.lang.Throwable -> L4e
        L3d:
            monitor-exit(r0)
            if (r1 == 0) goto L46
            com.tencent.cloud.ai.network.okhttp3.internal.http.a r0 = r1.IsEnabledMessageCompanion
            r0.IsEnabledMessageCompanion()
            return
        L46:
            if (r2 == 0) goto L4d
            java.net.Socket r0 = r2.ColorUtils
            com.tencent.cloud.ai.network.okhttp3.internal.c.FlutterError(r0)
        L4d:
            return
        L4e:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.connection.j.IsEnabledMessage():void");
    }
}
