package com.google.crypto.tink.prf;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public final class AesCmacPrfParameters extends PrfParameters {
    private final int keySizeBytes;

    @Override // com.google.crypto.tink.Parameters
    public final boolean hasIdRequirement() {
        return false;
    }

    public static AesCmacPrfParameters create(int i) throws GeneralSecurityException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i * 8)));
        }
        return new AesCmacPrfParameters(i);
    }

    private AesCmacPrfParameters(int i) {
        this.keySizeBytes = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AesCmacPrfParameters) && ((AesCmacPrfParameters) obj).getKeySizeBytes() == getKeySizeBytes();
    }

    public final int hashCode() {
        return Objects.hash(AesCmacPrfParameters.class, Integer.valueOf(this.keySizeBytes));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesCmac PRF Parameters (");
        sb.append(this.keySizeBytes);
        sb.append("-byte key)");
        return sb.toString();
    }

    public final int getKeySizeBytes() {
        return this.keySizeBytes;
    }
}
