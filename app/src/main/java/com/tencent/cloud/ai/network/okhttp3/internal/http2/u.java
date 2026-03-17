package com.tencent.cloud.ai.network.okhttp3.internal.http2;

/* JADX INFO: loaded from: classes10.dex */
public final class u {
    public int FlutterError;
    public final int[] IsEnabledMessage = new int[10];

    public final u IsEnabledMessageCompanion(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.IsEnabledMessage;
            if (i < iArr.length) {
                this.FlutterError = (1 << i) | this.FlutterError;
                iArr[i] = i2;
            }
        }
        return this;
    }
}
