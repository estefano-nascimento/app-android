package com.google.crypto.tink.internal;

import com.google.crypto.tink.Configuration;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.proto.KeyData;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InternalConfiguration extends Configuration {
    public abstract Class<?> getInputPrimitiveClass(Class<?> cls) throws GeneralSecurityException;

    public abstract <P> P getLegacyPrimitive(KeyData keyData, Class<P> cls) throws GeneralSecurityException;

    public abstract <P> P getPrimitive(Key key, Class<P> cls) throws GeneralSecurityException;

    public abstract <B, P> P wrap(PrimitiveSet<B> primitiveSet, Class<P> cls) throws GeneralSecurityException;

    public static InternalConfiguration createFromPrimitiveRegistry(PrimitiveRegistry primitiveRegistry) {
        return new InternalConfigurationImpl(primitiveRegistry);
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class InternalConfigurationImpl extends InternalConfiguration {
        private final PrimitiveRegistry registry;

        /* synthetic */ InternalConfigurationImpl(PrimitiveRegistry primitiveRegistry, AnonymousClass1 anonymousClass1) {
            this(primitiveRegistry);
        }

        private InternalConfigurationImpl(PrimitiveRegistry primitiveRegistry) {
            this.registry = primitiveRegistry;
        }

        @Override // com.google.crypto.tink.internal.InternalConfiguration
        public <P> P getLegacyPrimitive(KeyData keyData, Class<P> cls) throws GeneralSecurityException {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.google.crypto.tink.internal.InternalConfiguration
        public <P> P getPrimitive(Key key, Class<P> cls) throws GeneralSecurityException {
            return (P) this.registry.getPrimitive(key, cls);
        }

        @Override // com.google.crypto.tink.internal.InternalConfiguration
        public Class<?> getInputPrimitiveClass(Class<?> cls) throws GeneralSecurityException {
            return this.registry.getInputPrimitiveClass(cls);
        }

        @Override // com.google.crypto.tink.internal.InternalConfiguration
        public <B, P> P wrap(PrimitiveSet<B> primitiveSet, Class<P> cls) throws GeneralSecurityException {
            return (P) this.registry.wrap(primitiveSet, cls);
        }
    }
}
