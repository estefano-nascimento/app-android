package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public final class Ed25519Parameters extends SignatureParameters {
    private final Variant variant;

    @Immutable
    public static final class Variant {
        private final String name;
        public static final Variant TINK = new Variant("TINK");
        public static final Variant CRUNCHY = new Variant("CRUNCHY");
        public static final Variant LEGACY = new Variant("LEGACY");
        public static final Variant NO_PREFIX = new Variant("NO_PREFIX");

        private Variant(String str) {
            this.name = str;
        }

        public final String toString() {
            return this.name;
        }
    }

    public static Ed25519Parameters create() {
        return new Ed25519Parameters(Variant.NO_PREFIX);
    }

    public static Ed25519Parameters create(Variant variant) {
        return new Ed25519Parameters(variant);
    }

    private Ed25519Parameters(Variant variant) {
        this.variant = variant;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Ed25519Parameters) && ((Ed25519Parameters) obj).getVariant() == getVariant();
    }

    public final int hashCode() {
        return Objects.hash(Ed25519Parameters.class, this.variant);
    }

    @Override // com.google.crypto.tink.Parameters
    public final boolean hasIdRequirement() {
        return this.variant != Variant.NO_PREFIX;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ed25519 Parameters (variant: ");
        sb.append(this.variant);
        sb.append(")");
        return sb.toString();
    }

    public final Variant getVariant() {
        return this.variant;
    }
}
