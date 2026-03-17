package com.google.firebase.firestore.util;

import com.google.firebase.firestore.util.AsyncQueue;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class ExponentialBackoff {
    public static final double DEFAULT_BACKOFF_FACTOR = 1.5d;
    public static final long DEFAULT_BACKOFF_INITIAL_DELAY_MS = 1000;
    public static final long DEFAULT_BACKOFF_MAX_DELAY_MS = 60000;
    private final double backoffFactor;
    private long currentBaseMs;
    private final long initialDelayMs;
    private long lastAttemptTime;
    private final long maxDelayMs;
    private long nextMaxDelayMs;
    private final AsyncQueue queue;
    private final AsyncQueue.TimerId timerId;
    private AsyncQueue.DelayedTask timerTask;

    public ExponentialBackoff(AsyncQueue asyncQueue, AsyncQueue.TimerId timerId, long j, double d, long j2) {
        this.queue = asyncQueue;
        this.timerId = timerId;
        this.initialDelayMs = j;
        this.backoffFactor = d;
        this.maxDelayMs = j2;
        this.nextMaxDelayMs = j2;
        this.lastAttemptTime = new Date().getTime();
        reset();
    }

    public ExponentialBackoff(AsyncQueue asyncQueue, AsyncQueue.TimerId timerId) {
        this(asyncQueue, timerId, 1000L, 1.5d, 60000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0074 A[PHI: r2
      0x0074: PHI (r2v9 long) = (r2v7 long), (r2v8 long) binds: [B:6:0x0072, B:9:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void backoffAndRun(final java.lang.Runnable r11) {
        /*
            r10 = this;
            r10.cancel()
            long r0 = r10.currentBaseMs
            long r2 = r10.jitterDelayMs()
            long r0 = r0 + r2
            java.util.Date r2 = new java.util.Date
            r2.<init>()
            long r2 = r2.getTime()
            long r4 = r10.lastAttemptTime
            long r2 = r2 - r4
            r4 = 0
            long r2 = java.lang.Math.max(r4, r2)
            long r6 = r0 - r2
            long r6 = java.lang.Math.max(r4, r6)
            long r8 = r10.currentBaseMs
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 <= 0) goto L56
            java.lang.Class r4 = r10.getClass()
            java.lang.String r4 = r4.getSimpleName()
            java.lang.Long r5 = java.lang.Long.valueOf(r6)
            long r8 = r10.currentBaseMs
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            r2 = 4
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r5
            r3 = 1
            r2[r3] = r8
            r3 = 2
            r2[r3] = r0
            r0 = 3
            r2[r0] = r1
            java.lang.String r0 = "Backing off for %d ms (base delay: %d ms, delay with jitter: %d ms, last attempt: %d ms ago)"
            com.google.firebase.firestore.util.Logger.debug(r4, r0, r2)
        L56:
            com.google.firebase.firestore.util.AsyncQueue r0 = r10.queue
            com.google.firebase.firestore.util.AsyncQueue$TimerId r1 = r10.timerId
            com.google.firebase.firestore.util.ExponentialBackoff$$ExternalSyntheticLambda0 r2 = new com.google.firebase.firestore.util.ExponentialBackoff$$ExternalSyntheticLambda0
            r2.<init>()
            com.google.firebase.firestore.util.AsyncQueue$DelayedTask r11 = r0.enqueueAfterDelay(r1, r6, r2)
            r10.timerTask = r11
            long r0 = r10.currentBaseMs
            double r0 = (double) r0
            double r2 = r10.backoffFactor
            double r0 = r0 * r2
            long r0 = (long) r0
            r10.currentBaseMs = r0
            long r2 = r10.initialDelayMs
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 >= 0) goto L77
        L74:
            r10.currentBaseMs = r2
            goto L7e
        L77:
            long r2 = r10.nextMaxDelayMs
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 <= 0) goto L7e
            goto L74
        L7e:
            long r0 = r10.maxDelayMs
            r10.nextMaxDelayMs = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.firestore.util.ExponentialBackoff.backoffAndRun(java.lang.Runnable):void");
    }

    /* JADX INFO: renamed from: lambda$backoffAndRun$0$com-google-firebase-firestore-util-ExponentialBackoff, reason: not valid java name */
    /* synthetic */ void m1163x589b7455(Runnable runnable) {
        this.lastAttemptTime = new Date().getTime();
        runnable.run();
    }

    public void cancel() {
        AsyncQueue.DelayedTask delayedTask = this.timerTask;
        if (delayedTask != null) {
            delayedTask.cancel();
            this.timerTask = null;
        }
    }

    private long jitterDelayMs() {
        return (long) ((Math.random() - 0.5d) * this.currentBaseMs);
    }

    public void setTemporaryMaxDelay(long j) {
        this.nextMaxDelayMs = j;
    }

    public void resetToMax() {
        this.currentBaseMs = this.nextMaxDelayMs;
    }

    public void reset() {
        this.currentBaseMs = 0L;
    }
}
