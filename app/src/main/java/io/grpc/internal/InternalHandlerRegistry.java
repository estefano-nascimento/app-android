package io.grpc.internal;

import io.grpc.HandlerRegistry;
import io.grpc.ServerMethodDefinition;
import io.grpc.ServerServiceDefinition;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class InternalHandlerRegistry extends HandlerRegistry {
    private final Map<String, ServerMethodDefinition<?, ?>> IsEnabledMessageCompanion;

    @Override // io.grpc.HandlerRegistry
    @Nullable
    public final ServerMethodDefinition<?, ?> IsEnabledMessageCompanion(String str) {
        return this.IsEnabledMessageCompanion.get(str);
    }

    static final class Builder {
        private final HashMap<String, ServerServiceDefinition> IsEnabledMessageCompanion = new LinkedHashMap();

        Builder() {
        }
    }
}
