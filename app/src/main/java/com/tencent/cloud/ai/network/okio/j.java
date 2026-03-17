package com.tencent.cloud.ai.network.okio;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class j extends x {
    public x FlutterError;

    public j(x xVar) {
        if (xVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.FlutterError = xVar;
    }

    @Override // com.tencent.cloud.ai.network.okio.x
    public final long IsEnabledMessage() {
        return this.FlutterError.IsEnabledMessage();
    }

    @Override // com.tencent.cloud.ai.network.okio.x
    public final x IsEnabledMessage(long j, TimeUnit timeUnit) {
        return this.FlutterError.IsEnabledMessage(j, timeUnit);
    }

    @Override // com.tencent.cloud.ai.network.okio.x
    public final x M_() {
        return this.FlutterError.M_();
    }

    @Override // com.tencent.cloud.ai.network.okio.x
    public final boolean N_() {
        return this.FlutterError.N_();
    }

    @Override // com.tencent.cloud.ai.network.okio.x
    public final void O_() throws InterruptedIOException {
        this.FlutterError.O_();
    }

    @Override // com.tencent.cloud.ai.network.okio.x
    public final long ToggleMessage() {
        return this.FlutterError.ToggleMessage();
    }

    @Override // com.tencent.cloud.ai.network.okio.x
    public final x IsEnabledMessageCompanion(long j) {
        return this.FlutterError.IsEnabledMessageCompanion(j);
    }

    @Override // com.tencent.cloud.ai.network.okio.x
    public final x L_() {
        return this.FlutterError.L_();
    }
}
