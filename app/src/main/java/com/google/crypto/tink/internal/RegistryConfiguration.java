package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Registry;
import com.google.crypto.tink.proto.KeyData;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class RegistryConfiguration extends InternalConfiguration {
    private static final RegistryConfiguration CONFIG = new RegistryConfiguration();

    private RegistryConfiguration() {
    }

    @Override // com.google.crypto.tink.internal.InternalConfiguration
    public final <P> P getLegacyPrimitive(KeyData keyData, Class<P> cls) throws GeneralSecurityException {
        return (P) Registry.getPrimitive(keyData, cls);
    }

    @Override // com.google.crypto.tink.internal.InternalConfiguration
    public final <P> P getPrimitive(Key key, Class<P> cls) throws GeneralSecurityException {
        return (P) MutablePrimitiveRegistry.globalInstance().getPrimitive(key, cls);
    }

    @Override // com.google.crypto.tink.internal.InternalConfiguration
    public final <B, P> P wrap(PrimitiveSet<B> primitiveSet, Class<P> cls) throws GeneralSecurityException {
        return (P) Registry.wrap(primitiveSet, cls);
    }

    @Override // com.google.crypto.tink.internal.InternalConfiguration
    @Nullable
    public final Class<?> getInputPrimitiveClass(Class<?> cls) {
        return Registry.getInputPrimitive(cls);
    }

    public static InternalConfiguration createFromPrimitiveRegistry(PrimitiveRegistry primitiveRegistry) {
        throw new UnsupportedOperationException("Cannot create RegistryConfiguration from a PrimitiveRegistry");
    }

    public static RegistryConfiguration get() {
        return CONFIG;
    }
}
