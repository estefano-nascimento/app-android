package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class LegacyKmsAeadParameters extends AeadParameters {
    private final String keyUri;
    private final Variant variant;

    @Immutable
    public static final class Variant {
        private final String name;
        public static final Variant TINK = new Variant("TINK");
        public static final Variant NO_PREFIX = new Variant("NO_PREFIX");

        private Variant(String str) {
            this.name = str;
        }

        public final String toString() {
            return this.name;
        }
    }

    private LegacyKmsAeadParameters(String str, Variant variant) {
        this.keyUri = str;
        this.variant = variant;
    }

    public static LegacyKmsAeadParameters create(String str) throws GeneralSecurityException {
        return new LegacyKmsAeadParameters(str, Variant.NO_PREFIX);
    }

    public static LegacyKmsAeadParameters create(String str, Variant variant) {
        return new LegacyKmsAeadParameters(str, variant);
    }

    @Override // com.google.crypto.tink.Parameters
    public final boolean hasIdRequirement() {
        return this.variant != Variant.NO_PREFIX;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LegacyKmsAeadParameters)) {
            return false;
        }
        LegacyKmsAeadParameters legacyKmsAeadParameters = (LegacyKmsAeadParameters) obj;
        return legacyKmsAeadParameters.keyUri.equals(this.keyUri) && legacyKmsAeadParameters.variant.equals(this.variant);
    }

    public final int hashCode() {
        return Objects.hash(LegacyKmsAeadParameters.class, this.keyUri, this.variant);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LegacyKmsAead Parameters (keyUri: ");
        sb.append(this.keyUri);
        sb.append(", variant: ");
        sb.append(this.variant);
        sb.append(")");
        return sb.toString();
    }

    public final Variant variant() {
        return this.variant;
    }

    public final String keyUri() {
        return this.keyUri;
    }
}
