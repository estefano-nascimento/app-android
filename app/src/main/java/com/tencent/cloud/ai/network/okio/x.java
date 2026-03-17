package com.tencent.cloud.ai.network.okio;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class x {
    public static final x ToggleMessage = new a();
    public boolean ToggleMessageCompanion;
    public long WakelockPlusApiCompanionExternalSyntheticLambda0;
    public long WakelockPlusApiCompanionExternalSyntheticLambda1;

    public class a extends x {
        @Override // com.tencent.cloud.ai.network.okio.x
        public final x IsEnabledMessage(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // com.tencent.cloud.ai.network.okio.x
        public final x IsEnabledMessageCompanion(long j) {
            return this;
        }

        @Override // com.tencent.cloud.ai.network.okio.x
        public final void O_() {
        }
    }

    public x IsEnabledMessage(long j, TimeUnit timeUnit) {
        if (j < 0) {
            StringBuilder sb = new StringBuilder("timeout < 0: ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = timeUnit.toNanos(j);
        return this;
    }

    public void O_() throws InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.ToggleMessageCompanion && this.WakelockPlusApiCompanionExternalSyntheticLambda1 - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long IsEnabledMessage() {
        if (this.ToggleMessageCompanion) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw new IllegalStateException("No deadline");
    }

    public long ToggleMessage() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public boolean N_() {
        return this.ToggleMessageCompanion;
    }

    public x M_() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0L;
        return this;
    }

    public x IsEnabledMessageCompanion(long j) {
        this.ToggleMessageCompanion = true;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
        return this;
    }

    public x L_() {
        this.ToggleMessageCompanion = false;
        return this;
    }
}
