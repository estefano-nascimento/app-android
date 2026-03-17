package com.samsung.android.sdk.samsungpay.v2;

import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes10.dex */
abstract class BindRetry {
    private static final int BIND_COUNTER_MAX = 4;
    private static final String TAG = "SPAYSDK:BindRetry";
    private long SPAY_BIND_TIMEOUT;
    private BindRetryTimerTask bindRetryTimerTask;
    protected boolean isScheduled;
    private int mBindCounter;
    private final Object scheduleLock;

    abstract void runTimer();

    protected class BindRetryTimerTask extends TimerTask {
        protected BindRetryTimerTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            synchronized (BindRetry.this.scheduleLock) {
                BindRetry.this.isScheduled = false;
            }
            BindRetry.this.runTimer();
        }
    }

    protected BindRetry(long j) {
        this.SPAY_BIND_TIMEOUT = HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
        this.scheduleLock = new Object();
        if (j > 0) {
            this.SPAY_BIND_TIMEOUT = j;
        }
        init();
    }

    protected BindRetry() {
        this.SPAY_BIND_TIMEOUT = HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
        this.scheduleLock = new Object();
        init();
    }

    protected boolean isOverCounter() {
        return getBindCounter() <= 0;
    }

    private int getBindCounter() {
        int i;
        synchronized (this.scheduleLock) {
            i = this.mBindCounter;
        }
        return i;
    }

    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cannot clone instance of this class");
    }

    protected boolean isScheduled() {
        boolean z;
        synchronized (this.scheduleLock) {
            z = this.isScheduled;
        }
        return z;
    }

    protected boolean scheduleBindTimer() {
        synchronized (this.scheduleLock) {
            if (isOverCounter()) {
                releaseBindTimerTask();
                return false;
            }
            this.mBindCounter--;
            try {
                this.bindRetryTimerTask = new BindRetryTimerTask();
                new Timer().schedule(this.bindRetryTimerTask, this.SPAY_BIND_TIMEOUT);
                setIsScheduled(true);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                setIsScheduled(false);
                return false;
            }
        }
    }

    protected void releaseBindTimerTask() {
        synchronized (this.scheduleLock) {
            try {
                try {
                    this.bindRetryTimerTask.cancel();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                init();
            }
        }
    }

    private void setIsScheduled(boolean z) {
        this.isScheduled = z;
    }

    private void init() {
        this.isScheduled = false;
        this.mBindCounter = 4;
    }
}
