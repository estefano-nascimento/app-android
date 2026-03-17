package com.tencent.cloud.ai.network.okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class c extends x {

    @Nullable
    public static c ColorUtils;
    public static final long FlutterError;
    public static final long IsEnabledMessage;
    public boolean Messages_gKt;

    @Nullable
    public c WakelockPlusApi;
    public long WakelockPlusApiCompanion;

    public static final class a extends Thread {
        public a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.ColorUtils();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<com.tencent.cloud.ai.network.okio.c> r0 = com.tencent.cloud.ai.network.okio.c.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                com.tencent.cloud.ai.network.okio.c r1 = com.tencent.cloud.ai.network.okio.c.FlutterError()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)
                goto L0
            Lb:
                com.tencent.cloud.ai.network.okio.c r2 = com.tencent.cloud.ai.network.okio.c.ColorUtils     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                com.tencent.cloud.ai.network.okio.c.ColorUtils = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)
                return
            L14:
                monitor-exit(r0)
                r1.ColorUtils()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okio.c.a.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IsEnabledMessage = millis;
        FlutterError = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    @Nullable
    public static c FlutterError() throws InterruptedException {
        c cVar = ColorUtils.WakelockPlusApi;
        if (cVar == null) {
            long jNanoTime = System.nanoTime();
            c.class.wait(IsEnabledMessage);
            if (ColorUtils.WakelockPlusApi != null || System.nanoTime() - jNanoTime < FlutterError) {
                return null;
            }
            return ColorUtils;
        }
        long jNanoTime2 = cVar.WakelockPlusApiCompanion - System.nanoTime();
        if (jNanoTime2 > 0) {
            long j = jNanoTime2 / 1000000;
            c.class.wait(j, (int) (jNanoTime2 - (1000000 * j)));
            return null;
        }
        ColorUtils.WakelockPlusApi = cVar.WakelockPlusApi;
        cVar.WakelockPlusApi = null;
        return cVar;
    }

    public void ColorUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {, blocks: (B:10:0x0017, B:12:0x001b, B:13:0x002a, B:16:0x0032, B:17:0x003b, B:22:0x004a, B:23:0x004e, B:25:0x0052, B:29:0x005e, B:31:0x0066, B:21:0x0044, B:34:0x006d, B:35:0x0072), top: B:41:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion() {
        /*
            r11 = this;
            boolean r0 = r11.Messages_gKt
            if (r0 != 0) goto L76
            long r0 = r11.WakelockPlusApiCompanionExternalSyntheticLambda0
            boolean r2 = r11.ToggleMessageCompanion
            r3 = 0
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto L11
            if (r2 != 0) goto L11
            return
        L11:
            r4 = 1
            r11.Messages_gKt = r4
            java.lang.Class<com.tencent.cloud.ai.network.okio.c> r4 = com.tencent.cloud.ai.network.okio.c.class
            monitor-enter(r4)
            com.tencent.cloud.ai.network.okio.c r5 = com.tencent.cloud.ai.network.okio.c.ColorUtils     // Catch: java.lang.Throwable -> L73
            if (r5 != 0) goto L2a
            com.tencent.cloud.ai.network.okio.c r5 = new com.tencent.cloud.ai.network.okio.c     // Catch: java.lang.Throwable -> L73
            r5.<init>()     // Catch: java.lang.Throwable -> L73
            com.tencent.cloud.ai.network.okio.c.ColorUtils = r5     // Catch: java.lang.Throwable -> L73
            com.tencent.cloud.ai.network.okio.c$a r5 = new com.tencent.cloud.ai.network.okio.c$a     // Catch: java.lang.Throwable -> L73
            r5.<init>()     // Catch: java.lang.Throwable -> L73
            r5.start()     // Catch: java.lang.Throwable -> L73
        L2a:
            long r5 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L73
            if (r3 == 0) goto L3f
            if (r2 == 0) goto L3f
            long r2 = r11.IsEnabledMessage()     // Catch: java.lang.Throwable -> L73
            long r2 = r2 - r5
            long r0 = java.lang.Math.min(r0, r2)     // Catch: java.lang.Throwable -> L73
        L3b:
            long r0 = r0 + r5
            r11.WakelockPlusApiCompanion = r0     // Catch: java.lang.Throwable -> L73
            goto L4a
        L3f:
            if (r3 == 0) goto L42
            goto L3b
        L42:
            if (r2 == 0) goto L6d
            long r0 = r11.IsEnabledMessage()     // Catch: java.lang.Throwable -> L73
            r11.WakelockPlusApiCompanion = r0     // Catch: java.lang.Throwable -> L73
        L4a:
            long r0 = r11.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L73
            com.tencent.cloud.ai.network.okio.c r2 = com.tencent.cloud.ai.network.okio.c.ColorUtils     // Catch: java.lang.Throwable -> L73
        L4e:
            com.tencent.cloud.ai.network.okio.c r3 = r2.WakelockPlusApi     // Catch: java.lang.Throwable -> L73
            if (r3 == 0) goto L5e
            long r7 = r0 - r5
            long r9 = r3.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L73
            long r9 = r9 - r5
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 >= 0) goto L5c
            goto L5e
        L5c:
            r2 = r3
            goto L4e
        L5e:
            r11.WakelockPlusApi = r3     // Catch: java.lang.Throwable -> L73
            r2.WakelockPlusApi = r11     // Catch: java.lang.Throwable -> L73
            com.tencent.cloud.ai.network.okio.c r0 = com.tencent.cloud.ai.network.okio.c.ColorUtils     // Catch: java.lang.Throwable -> L73
            if (r2 != r0) goto L6b
            java.lang.Class<com.tencent.cloud.ai.network.okio.c> r0 = com.tencent.cloud.ai.network.okio.c.class
            r0.notify()     // Catch: java.lang.Throwable -> L73
        L6b:
            monitor-exit(r4)
            return
        L6d:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
            throw r0     // Catch: java.lang.Throwable -> L73
        L73:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L76:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unbalanced enter/exit"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okio.c.ColorUtilsCompanion():void");
    }

    public final boolean IsEnabledMessageCompanion() {
        if (!this.Messages_gKt) {
            return false;
        }
        this.Messages_gKt = false;
        synchronized (c.class) {
            c cVar = ColorUtils;
            while (cVar != null) {
                c cVar2 = cVar.WakelockPlusApi;
                if (cVar2 == this) {
                    cVar.WakelockPlusApi = this.WakelockPlusApi;
                    this.WakelockPlusApi = null;
                    return false;
                }
                cVar = cVar2;
            }
            return true;
        }
    }

    public IOException ColorUtilsCompanion(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }
}
