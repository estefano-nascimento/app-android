package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.jwt.JwtRsaSsaPssParameters;
import com.google.crypto.tink.subtle.Base64;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class JwtRsaSsaPssPublicKey extends JwtSignaturePublicKey {
    private final Optional<Integer> idRequirement;
    private final Optional<String> kid;
    private final BigInteger modulus;
    private final JwtRsaSsaPssParameters parameters;

    public static class Builder {
        private Optional<String> customKid;
        private Optional<Integer> idRequirement;
        private Optional<BigInteger> modulus;
        private Optional<JwtRsaSsaPssParameters> parameters;

        private Builder() {
            this.parameters = Optional.empty();
            this.modulus = Optional.empty();
            this.idRequirement = Optional.empty();
            this.customKid = Optional.empty();
        }

        public Builder setParameters(JwtRsaSsaPssParameters jwtRsaSsaPssParameters) {
            this.parameters = Optional.of(jwtRsaSsaPssParameters);
            return this;
        }

        public Builder setModulus(BigInteger bigInteger) {
            this.modulus = Optional.of(bigInteger);
            return this;
        }

        public Builder setIdRequirement(Integer num) {
            this.idRequirement = Optional.of(num);
            return this;
        }

        public Builder setCustomKid(String str) {
            this.customKid = Optional.of(str);
            return this;
        }

        private Optional<String> computeKid() throws GeneralSecurityException {
            if (((JwtRsaSsaPssParameters) this.parameters.get()).getKidStrategy().equals(JwtRsaSsaPssParameters.KidStrategy.BASE64_ENCODED_KEY_ID)) {
                if (this.customKid.isPresent()) {
                    throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
                }
                return Optional.of(Base64.urlSafeEncode(ByteBuffer.allocate(4).putInt(((Integer) this.idRequirement.get()).intValue()).array()));
            }
            if (((JwtRsaSsaPssParameters) this.parameters.get()).getKidStrategy().equals(JwtRsaSsaPssParameters.KidStrategy.CUSTOM)) {
                if (this.customKid.isPresent()) {
                    return this.customKid;
                }
                throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
            }
            if (!((JwtRsaSsaPssParameters) this.parameters.get()).getKidStrategy().equals(JwtRsaSsaPssParameters.KidStrategy.IGNORED)) {
                throw new IllegalStateException("Unknown kid strategy");
            }
            if (this.customKid.isPresent()) {
                throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
            }
            return Optional.empty();
        }

        public JwtRsaSsaPssPublicKey build() throws GeneralSecurityException {
            if (!this.parameters.isPresent()) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            if (!this.modulus.isPresent()) {
                throw new GeneralSecurityException("Cannot build without modulus");
            }
            int iBitLength = ((BigInteger) this.modulus.get()).bitLength();
            int modulusSizeBits = ((JwtRsaSsaPssParameters) this.parameters.get()).getModulusSizeBits();
            if (iBitLength != modulusSizeBits) {
                StringBuilder sb = new StringBuilder("Got modulus size ");
                sb.append(iBitLength);
                sb.append(", but parameters requires modulus size ");
                sb.append(modulusSizeBits);
                throw new GeneralSecurityException(sb.toString());
            }
            if (((JwtRsaSsaPssParameters) this.parameters.get()).hasIdRequirement() && !this.idRequirement.isPresent()) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!((JwtRsaSsaPssParameters) this.parameters.get()).hasIdRequirement() && this.idRequirement.isPresent()) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new JwtRsaSsaPssPublicKey((JwtRsaSsaPssParameters) this.parameters.get(), (BigInteger) this.modulus.get(), this.idRequirement, computeKid());
        }
    }

    private JwtRsaSsaPssPublicKey(JwtRsaSsaPssParameters jwtRsaSsaPssParameters, BigInteger bigInteger, Optional<Integer> optional, Optional<String> optional2) {
        this.parameters = jwtRsaSsaPssParameters;
        this.modulus = bigInteger;
        this.idRequirement = optional;
        this.kid = optional2;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Key
    @Nullable
    public final Integer getIdRequirementOrNull() {
        return (Integer) this.idRequirement.orElse(null);
    }

    @Override // com.google.crypto.tink.Key
    public final boolean equalsKey(Key key) {
        if (!(key instanceof JwtRsaSsaPssPublicKey)) {
            return false;
        }
        JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKey = (JwtRsaSsaPssPublicKey) key;
        return jwtRsaSsaPssPublicKey.parameters.equals(this.parameters) && jwtRsaSsaPssPublicKey.modulus.equals(this.modulus) && jwtRsaSsaPssPublicKey.kid.equals(this.kid) && jwtRsaSsaPssPublicKey.idRequirement.equals(this.idRequirement);
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey, com.google.crypto.tink.Key
    public final JwtRsaSsaPssParameters getParameters() {
        return this.parameters;
    }

    public final BigInteger getModulus() {
        return this.modulus;
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey
    public final Optional<String> getKid() {
        return this.kid;
    }
}
