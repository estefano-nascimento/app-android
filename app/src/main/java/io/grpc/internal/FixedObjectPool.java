package io.grpc.internal;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class FixedObjectPool<T> implements ObjectPool<T> {
    private final T IsEnabledMessageCompanion;

    @Override // io.grpc.internal.ObjectPool
    public final T ColorUtilsCompanion(Object obj) {
        return null;
    }

    public FixedObjectPool(T t) {
        this.IsEnabledMessageCompanion = (T) Preconditions.checkNotNull(t, "object");
    }

    @Override // io.grpc.internal.ObjectPool
    public final T ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }
}
