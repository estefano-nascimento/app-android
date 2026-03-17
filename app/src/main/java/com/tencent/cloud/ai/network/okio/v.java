package com.tencent.cloud.ai.network.okio;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes10.dex */
public interface v extends Closeable, Flushable {
    void FlutterError(e eVar, long j);

    x IsEnabledMessage();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
