package com.tencent.cloud.ai.network.okhttp3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public final class i {
    public final com.tencent.cloud.ai.network.okhttp3.internal.connection.f FlutterError;

    public i() {
        this(TimeUnit.MINUTES);
    }

    private i(TimeUnit timeUnit) {
        this.FlutterError = new com.tencent.cloud.ai.network.okhttp3.internal.connection.f(5, 5L, timeUnit);
    }
}
