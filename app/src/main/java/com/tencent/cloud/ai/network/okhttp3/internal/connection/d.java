package com.tencent.cloud.ai.network.okhttp3.internal.connection;

import com.tencent.cloud.ai.network.okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes10.dex */
public class d extends RealWebSocket.Streams {
    public final /* synthetic */ b IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(com.tencent.cloud.ai.network.okio.g gVar, com.tencent.cloud.ai.network.okio.f fVar, b bVar) {
        super(true, gVar, fVar);
        this.IsEnabledMessageCompanion = bVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(true, true, null);
    }
}
