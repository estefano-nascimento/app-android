package com.tencent.cloud.ai.network.okhttp3.internal.connection;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class h extends RuntimeException {
    public IOException FlutterError;
    public IOException IsEnabledMessage;

    public h(IOException iOException) {
        super(iOException);
        this.IsEnabledMessage = iOException;
        this.FlutterError = iOException;
    }
}
