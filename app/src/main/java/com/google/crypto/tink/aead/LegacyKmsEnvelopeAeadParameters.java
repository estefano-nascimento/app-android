package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LegacyKmsEnvelopeAeadParameters extends AeadParameters {
    private final AeadParameters dekParametersForNewKeys;
    private final DekParsingStrategy dekParsingStrategy;
    private final String kekUri;
    private final Variant variant;

    /* synthetic */ LegacyKmsEnvelopeAeadParameters(Variant variant, String str, DekParsingStrategy dekParsingStrategy, AeadParameters aeadParameters, AnonymousClass1 anonymousClass1) {
        this(variant, str, dekParsingStrategy, aeadParameters);
    }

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

    @Immutable
    public static final class DekParsingStrategy {
        private final String name;
        public static final DekParsingStrategy ASSUME_AES_GCM = new DekParsingStrategy("ASSUME_AES_GCM");
        public static final DekParsingStrategy ASSUME_XCHACHA20POLY1305 = new DekParsingStrategy("ASSUME_XCHACHA20POLY1305");
        public static final DekParsingStrategy ASSUME_CHACHA20POLY1305 = new DekParsingStrategy("ASSUME_CHACHA20POLY1305");
        public static final DekParsingStrategy ASSUME_AES_CTR_HMAC = new DekParsingStrategy("ASSUME_AES_CTR_HMAC");
        public static final DekParsingStrategy ASSUME_AES_EAX = new DekParsingStrategy("ASSUME_AES_EAX");
        public static final DekParsingStrategy ASSUME_AES_GCM_SIV = new DekParsingStrategy("ASSUME_AES_GCM_SIV");

        private DekParsingStrategy(String str) {
            this.name = str;
        }

        public final String toString() {
            return this.name;
        }
    }

    private LegacyKmsEnvelopeAeadParameters(Variant variant, String str, DekParsingStrategy dekParsingStrategy, AeadParameters aeadParameters) {
        this.variant = variant;
        this.kekUri = str;
        this.dekParsingStrategy = dekParsingStrategy;
        this.dekParametersForNewKeys = aeadParameters;
    }

    public static class Builder {

        @Nullable
        private AeadParameters dekParametersForNewKeys;

        @Nullable
        private DekParsingStrategy dekParsingStrategy;

        @Nullable
        private String kekUri;

        @Nullable
        private Variant variant;

        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
        }

        private static boolean parsingStrategyAllowed(DekParsingStrategy dekParsingStrategy, AeadParameters aeadParameters) {
            if (dekParsingStrategy.equals(DekParsingStrategy.ASSUME_AES_GCM) && (aeadParameters instanceof AesGcmParameters)) {
                return true;
            }
            if (dekParsingStrategy.equals(DekParsingStrategy.ASSUME_CHACHA20POLY1305) && (aeadParameters instanceof ChaCha20Poly1305Parameters)) {
                return true;
            }
            if (dekParsingStrategy.equals(DekParsingStrategy.ASSUME_XCHACHA20POLY1305) && (aeadParameters instanceof XChaCha20Poly1305Parameters)) {
                return true;
            }
            if (dekParsingStrategy.equals(DekParsingStrategy.ASSUME_AES_CTR_HMAC) && (aeadParameters instanceof AesCtrHmacAeadParameters)) {
                return true;
            }
            if (dekParsingStrategy.equals(DekParsingStrategy.ASSUME_AES_EAX) && (aeadParameters instanceof AesEaxParameters)) {
                return true;
            }
            return dekParsingStrategy.equals(DekParsingStrategy.ASSUME_AES_GCM_SIV) && (aeadParameters instanceof AesGcmSivParameters);
        }

        public LegacyKmsEnvelopeAeadParameters build() throws GeneralSecurityException {
            if (this.variant == null) {
                this.variant = Variant.NO_PREFIX;
            }
            if (this.kekUri == null) {
                throw new GeneralSecurityException("kekUri must be set");
            }
            if (this.dekParsingStrategy == null) {
                throw new GeneralSecurityException("dekParsingStrategy must be set");
            }
            AeadParameters aeadParameters = this.dekParametersForNewKeys;
            if (aeadParameters == null) {
                throw new GeneralSecurityException("dekParametersForNewKeys must be set");
            }
            if (aeadParameters.hasIdRequirement()) {
                throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
            }
            if (!parsingStrategyAllowed(this.dekParsingStrategy, this.dekParametersForNewKeys)) {
                StringBuilder sb = new StringBuilder("Cannot use parsing strategy ");
                sb.append(this.dekParsingStrategy.toString());
                sb.append(" when new keys are picked according to ");
                sb.append(this.dekParametersForNewKeys);
                sb.append(".");
                throw new GeneralSecurityException(sb.toString());
            }
            return new LegacyKmsEnvelopeAeadParameters(this.variant, this.kekUri, this.dekParsingStrategy, this.dekParametersForNewKeys);
        }

        public Builder setVariant(Variant variant) {
            this.variant = variant;
            return this;
        }

        public Builder setKekUri(String str) {
            this.kekUri = str;
            return this;
        }

        public Builder setDekParsingStrategy(DekParsingStrategy dekParsingStrategy) {
            this.dekParsingStrategy = dekParsingStrategy;
            return this;
        }

        public Builder setDekParametersForNewKeys(AeadParameters aeadParameters) {
            this.dekParametersForNewKeys = aeadParameters;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public final boolean hasIdRequirement() {
        return this.variant != Variant.NO_PREFIX;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LegacyKmsEnvelopeAeadParameters)) {
            return false;
        }
        LegacyKmsEnvelopeAeadParameters legacyKmsEnvelopeAeadParameters = (LegacyKmsEnvelopeAeadParameters) obj;
        return legacyKmsEnvelopeAeadParameters.dekParsingStrategy.equals(this.dekParsingStrategy) && legacyKmsEnvelopeAeadParameters.dekParametersForNewKeys.equals(this.dekParametersForNewKeys) && legacyKmsEnvelopeAeadParameters.kekUri.equals(this.kekUri) && legacyKmsEnvelopeAeadParameters.variant.equals(this.variant);
    }

    public final int hashCode() {
        return Objects.hash(LegacyKmsEnvelopeAeadParameters.class, this.kekUri, this.dekParsingStrategy, this.dekParametersForNewKeys, this.variant);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LegacyKmsEnvelopeAead Parameters (kekUri: ");
        sb.append(this.kekUri);
        sb.append(", dekParsingStrategy: ");
        sb.append(this.dekParsingStrategy);
        sb.append(", dekParametersForNewKeys: ");
        sb.append(this.dekParametersForNewKeys);
        sb.append(", variant: ");
        sb.append(this.variant);
        sb.append(")");
        return sb.toString();
    }

    public final Variant getVariant() {
        return this.variant;
    }

    public final String getKekUri() {
        return this.kekUri;
    }

    public final DekParsingStrategy getDekParsingStrategy() {
        return this.dekParsingStrategy;
    }

    public final AeadParameters getDekParametersForNewKeys() {
        return this.dekParametersForNewKeys;
    }
}
