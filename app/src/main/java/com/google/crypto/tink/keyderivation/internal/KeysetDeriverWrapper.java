package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveSet;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.keyderivation.KeysetDeriver;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public final class KeysetDeriverWrapper implements PrimitiveWrapper<KeyDeriver, KeysetDeriver> {
    private static final KeysetDeriverWrapper WRAPPER = new KeysetDeriverWrapper();

    private static void validate(PrimitiveSet<KeyDeriver> primitiveSet) throws GeneralSecurityException {
        if (primitiveSet.getPrimary() == null) {
            throw new GeneralSecurityException("Primitive set has no primary.");
        }
    }

    @Immutable
    static class WrappedKeysetDeriver implements KeysetDeriver {
        private final PrimitiveSet<KeyDeriver> primitiveSet;

        private WrappedKeysetDeriver(PrimitiveSet<KeyDeriver> primitiveSet) {
            this.primitiveSet = primitiveSet;
        }

        private static KeysetHandle.Builder.Entry deriveAndGetEntry(byte[] bArr, PrimitiveSet.Entry<KeyDeriver> entry, int i) throws GeneralSecurityException {
            KeyDeriver fullPrimitive = entry.getFullPrimitive();
            if (fullPrimitive == null) {
                throw new GeneralSecurityException("Primitive set has non-full primitives -- this is probably a bug");
            }
            KeysetHandle.Builder.Entry entryImportKey = KeysetHandle.importKey(fullPrimitive.deriveKey(bArr));
            entryImportKey.withFixedId(entry.getKeyId());
            if (entry.getKeyId() == i) {
                entryImportKey.makePrimary();
            }
            return entryImportKey;
        }

        @Override // com.google.crypto.tink.keyderivation.KeysetDeriver
        public KeysetHandle deriveKeyset(byte[] bArr) throws GeneralSecurityException {
            KeysetHandle.Builder builderNewBuilder = KeysetHandle.newBuilder();
            Iterator<PrimitiveSet.Entry<KeyDeriver>> it = this.primitiveSet.getAllInKeysetOrder().iterator();
            while (it.hasNext()) {
                builderNewBuilder.addEntry(deriveAndGetEntry(bArr, it.next(), this.primitiveSet.getPrimary().getKeyId()));
            }
            return builderNewBuilder.build();
        }
    }

    KeysetDeriverWrapper() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public final KeysetDeriver wrap(PrimitiveSet<KeyDeriver> primitiveSet) throws GeneralSecurityException {
        validate(primitiveSet);
        return new WrappedKeysetDeriver(primitiveSet);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public final Class<KeysetDeriver> getPrimitiveClass() {
        return KeysetDeriver.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public final Class<KeyDeriver> getInputPrimitiveClass() {
        return KeyDeriver.class;
    }

    public static void register() throws GeneralSecurityException {
        MutablePrimitiveRegistry.globalInstance().registerPrimitiveWrapper(WRAPPER);
    }
}
