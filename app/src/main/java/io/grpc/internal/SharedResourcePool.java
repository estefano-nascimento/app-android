package io.grpc.internal;

import io.grpc.internal.SharedResourceHolder;

/* JADX INFO: loaded from: classes5.dex */
public final class SharedResourcePool<T> implements ObjectPool<T> {
    private final SharedResourceHolder.Resource<T> IsEnabledMessage;

    private SharedResourcePool(SharedResourceHolder.Resource<T> resource) {
        this.IsEnabledMessage = resource;
    }

    public static <T> SharedResourcePool<T> FlutterError(SharedResourceHolder.Resource<T> resource) {
        return new SharedResourcePool<>(resource);
    }

    @Override // io.grpc.internal.ObjectPool
    public final T ColorUtils() {
        return (T) SharedResourceHolder.IsEnabledMessageCompanion(this.IsEnabledMessage);
    }

    @Override // io.grpc.internal.ObjectPool
    public final T ColorUtilsCompanion(Object obj) {
        SharedResourceHolder.ColorUtils(this.IsEnabledMessage, obj);
        return null;
    }
}
