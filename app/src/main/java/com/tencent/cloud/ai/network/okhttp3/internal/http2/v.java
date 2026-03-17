package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class v extends IOException {
    public final b IsEnabledMessage;

    public v(b bVar) {
        StringBuilder sb = new StringBuilder("stream was reset: ");
        sb.append(bVar);
        super(sb.toString());
        this.IsEnabledMessage = bVar;
    }
}
