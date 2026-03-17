package io.grpc.util;

import io.grpc.HandlerRegistry;
import io.grpc.MethodDescriptor;
import io.grpc.ServerMethodDefinition;
import io.grpc.ServerServiceDefinition;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MutableHandlerRegistry extends HandlerRegistry {
    private final ConcurrentMap<String, ServerServiceDefinition> IsEnabledMessage = new ConcurrentHashMap();

    @Override // io.grpc.HandlerRegistry
    @Nullable
    public final ServerMethodDefinition<?, ?> IsEnabledMessageCompanion(String str) {
        ServerServiceDefinition serverServiceDefinition;
        String strColorUtilsCompanion = MethodDescriptor.ColorUtilsCompanion(str);
        if (strColorUtilsCompanion == null || (serverServiceDefinition = this.IsEnabledMessage.get(strColorUtilsCompanion)) == null) {
            return null;
        }
        return serverServiceDefinition.ColorUtils.get(str);
    }
}
