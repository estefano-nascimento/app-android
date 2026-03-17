package io.grpc;

import io.grpc.ServiceProviders;

/* JADX INFO: loaded from: classes5.dex */
public final class InternalServiceProviders {

    /* JADX INFO: loaded from: classes10.dex */
    public interface PriorityAccessor<T> extends ServiceProviders.PriorityAccessor<T> {
    }

    private InternalServiceProviders() {
    }

    public static boolean IsEnabledMessage(ClassLoader classLoader) {
        return ServiceProviders.IsEnabledMessageCompanion(classLoader);
    }
}
