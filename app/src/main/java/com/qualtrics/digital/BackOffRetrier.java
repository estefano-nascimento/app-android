package com.qualtrics.digital;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class BackOffRetrier {
    int a = 0;
    private o b;
    private String c;
    public int retryLimit;

    BackOffRetrier(String str, int i, o oVar) {
        this.c = str;
        this.retryLimit = i;
        this.b = oVar;
    }

    public void backOffAndRetry(Runnable runnable, Runnable runnable2, ScheduledExecutorService scheduledExecutorService) {
        int i = this.a;
        if (i >= this.retryLimit) {
            StringBuilder sb = new StringBuilder("Retrier for ");
            sb.append(this.c);
            sb.append(" - Exceeded retry limit of ");
            sb.append(this.retryLimit);
            sb.append("; No longer retrying");
            B.b(sb.toString());
            this.a = 0;
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        int i2 = i + 1;
        this.a = i2;
        int iA = this.b.a(i2);
        StringBuilder sb2 = new StringBuilder("Retrying ");
        sb2.append(this.c);
        sb2.append(" after ");
        sb2.append(iA);
        sb2.append(" seconds");
        B.b(sb2.toString());
        scheduledExecutorService.schedule(runnable, iA, TimeUnit.MILLISECONDS);
    }

    public void backOffAndRetry(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        backOffAndRetry(runnable, null, scheduledExecutorService);
    }

    public void resetRetryCount() {
        this.a = 0;
    }

    public int getRetryCount() {
        return this.a;
    }
}
