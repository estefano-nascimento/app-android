package com.google.crypto.tink.signature;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.util.Bytes;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RsaSsaPssPublicKey extends SignaturePublicKey {

    @Nullable
    private final Integer idRequirement;
    private final BigInteger modulus;
    private final Bytes outputPrefix;
    private final RsaSsaPssParameters parameters;

    public static class Builder {

        @Nullable
        private Integer idRequirement;

        @Nullable
        private BigInteger modulus;

        @Nullable
        private RsaSsaPssParameters parameters;

        private Builder() {
            this.parameters = null;
            this.modulus = null;
            this.idRequirement = null;
        }

        private Bytes getOutputPrefix() {
            if (this.parameters.getVariant() == RsaSsaPssParameters.Variant.NO_PREFIX) {
                return OutputPrefixUtil.EMPTY_PREFIX;
            }
            if (this.parameters.getVariant() == RsaSsaPssParameters.Variant.LEGACY || this.parameters.getVariant() == RsaSsaPssParameters.Variant.CRUNCHY) {
                return OutputPrefixUtil.getLegacyOutputPrefix(this.idRequirement.intValue());
            }
            if (this.parameters.getVariant() == RsaSsaPssParameters.Variant.TINK) {
                return OutputPrefixUtil.getTinkOutputPrefix(this.idRequirement.intValue());
            }
            StringBuilder sb = new StringBuilder("Unknown RsaSsaPssParameters.Variant: ");
            sb.append(this.parameters.getVariant());
            throw new IllegalStateException(sb.toString());
        }

        public RsaSsaPssPublicKey build() throws GeneralSecurityException {
            if (this.parameters == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            BigInteger bigInteger = this.modulus;
            if (bigInteger == null) {
                throw new GeneralSecurityException("Cannot build without modulus");
            }
            int iBitLength = bigInteger.bitLength();
            int modulusSizeBits = this.parameters.getModulusSizeBits();
            if (iBitLength != modulusSizeBits) {
                StringBuilder sb = new StringBuilder("Got modulus size ");
                sb.append(iBitLength);
                sb.append(", but parameters requires modulus size ");
                sb.append(modulusSizeBits);
                throw new GeneralSecurityException(sb.toString());
            }
            if (this.parameters.hasIdRequirement() && this.idRequirement == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.parameters.hasIdRequirement() && this.idRequirement != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new RsaSsaPssPublicKey(this.parameters, this.modulus, getOutputPrefix(), this.idRequirement);
        }

        public Builder setParameters(RsaSsaPssParameters rsaSsaPssParameters) {
            this.parameters = rsaSsaPssParameters;
            return this;
        }

        public Builder setModulus(BigInteger bigInteger) {
            this.modulus = bigInteger;
            return this;
        }

        public Builder setIdRequirement(@Nullable Integer num) {
            this.idRequirement = num;
            return this;
        }
    }

    private RsaSsaPssPublicKey(RsaSsaPssParameters rsaSsaPssParameters, BigInteger bigInteger, Bytes bytes, @Nullable Integer num) {
        this.parameters = rsaSsaPssParameters;
        this.modulus = bigInteger;
        this.outputPrefix = bytes;
        this.idRequirement = num;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Key
    public final boolean equalsKey(Key key) {
        if (!(key instanceof RsaSsaPssPublicKey)) {
            return false;
        }
        RsaSsaPssPublicKey rsaSsaPssPublicKey = (RsaSsaPssPublicKey) key;
        return rsaSsaPssPublicKey.parameters.equals(this.parameters) && rsaSsaPssPublicKey.modulus.equals(this.modulus) && Objects.equals(rsaSsaPssPublicKey.idRequirement, this.idRequirement);
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey, com.google.crypto.tink.Key
    public final RsaSsaPssParameters getParameters() {
        return this.parameters;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public final Bytes getOutputPrefix() {
        return this.outputPrefix;
    }

    public final BigInteger getModulus() {
        return this.modulus;
    }

    @Override // com.google.crypto.tink.Key
    @Nullable
    public final Integer getIdRequirementOrNull() {
        return this.idRequirement;
    }
}
