package io.grpc.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
final class AtomicLongCounter implements LongCounter {
    private final AtomicLong IsEnabledMessage = new AtomicLong();

    AtomicLongCounter() {
    }

    @Override // io.grpc.internal.LongCounter
    public final void FlutterError() {
        this.IsEnabledMessage.getAndAdd(1L);
    }

    @Override // io.grpc.internal.LongCounter
    public final long ColorUtilsCompanion() {
        return this.IsEnabledMessage.get();
    }
}
