package io.grpc.internal;

/* JADX INFO: loaded from: classes5.dex */
final class LongCounterFactory {
    LongCounterFactory() {
    }

    public static LongCounter IsEnabledMessage() {
        if (ReflectionLongAdderCounter.ColorUtils()) {
            return new ReflectionLongAdderCounter();
        }
        return new AtomicLongCounter();
    }
}
