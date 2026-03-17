package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.services.Log;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes9.dex */
class LifecycleTimerState {
    private static final String SELF_LOG_TAG = "LifecycleTimerState";
    private AdobeCallback<Boolean> callback;
    private final String debugName;
    private Timer timer;
    private TimerTask timerTask;
    private long timeout = 0;
    private boolean isTimerRunning = false;
    private final Object timerMutex = new Object();

    LifecycleTimerState(String str) {
        this.debugName = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean isTimerRunning() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.timerMutex
            monitor-enter(r0)
            java.util.TimerTask r1 = r2.timerTask     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto Ld
            boolean r1 = r2.isTimerRunning     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            monitor-exit(r0)
            return r1
        L10:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.lifecycle.LifecycleTimerState.isTimerRunning():boolean");
    }

    void startTimer(long j, AdobeCallback<Boolean> adobeCallback) {
        synchronized (this.timerMutex) {
            if (this.timerTask != null) {
                Log.debug("Lifecycle", SELF_LOG_TAG, "Timer has already started.", new Object[0]);
                return;
            }
            this.timeout = j;
            this.isTimerRunning = true;
            this.callback = adobeCallback;
            try {
                this.timerTask = new TimerTask() { // from class: com.adobe.marketing.mobile.lifecycle.LifecycleTimerState.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        LifecycleTimerState.this.isTimerRunning = false;
                        if (LifecycleTimerState.this.callback != null) {
                            LifecycleTimerState.this.callback.call(Boolean.TRUE);
                        }
                    }
                };
                Timer timer = new Timer(this.debugName);
                this.timer = timer;
                timer.schedule(this.timerTask, j);
                Log.trace("Lifecycle", SELF_LOG_TAG, "%s timer scheduled having timeout %s ms", this.debugName, Long.valueOf(this.timeout));
            } catch (Exception e) {
                Log.warning("Lifecycle", SELF_LOG_TAG, "Error creating %s timer, failed with error: (%s)", this.debugName, e);
            }
        }
    }

    void cancel() {
        synchronized (this.timerMutex) {
            Timer timer = this.timer;
            if (timer != null) {
                try {
                    timer.cancel();
                    Log.trace("Lifecycle", SELF_LOG_TAG, "%s timer was canceled", this.debugName);
                } catch (Exception e) {
                    Log.warning("Lifecycle", SELF_LOG_TAG, "Error cancelling %s timer, failed with error: (%s)", this.debugName, e);
                }
                this.timerTask = null;
                this.isTimerRunning = false;
            } else {
                this.isTimerRunning = false;
            }
        }
    }
}
