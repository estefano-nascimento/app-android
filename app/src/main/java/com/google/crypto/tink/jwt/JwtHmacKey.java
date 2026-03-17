package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.jwt.JwtHmacParameters;
import com.google.crypto.tink.subtle.Base64;
import com.google.crypto.tink.util.SecretBytes;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class JwtHmacKey extends JwtMacKey {
    private final Optional<Integer> idRequirement;
    private final SecretBytes key;
    private final Optional<String> kid;
    private final JwtHmacParameters parameters;

    public static class Builder {
        private Optional<String> customKid;
        private Optional<Integer> idRequirement;
        private Optional<SecretBytes> keyBytes;
        private Optional<JwtHmacParameters> parameters;

        private Builder() {
            this.parameters = Optional.empty();
            this.keyBytes = Optional.empty();
            this.idRequirement = Optional.empty();
            this.customKid = Optional.empty();
        }

        public Builder setParameters(JwtHmacParameters jwtHmacParameters) {
            this.parameters = Optional.of(jwtHmacParameters);
            return this;
        }

        public Builder setKeyBytes(SecretBytes secretBytes) {
            this.keyBytes = Optional.of(secretBytes);
            return this;
        }

        public Builder setIdRequirement(int i) {
            this.idRequirement = Optional.of(Integer.valueOf(i));
            return this;
        }

        public Builder setCustomKid(String str) {
            this.customKid = Optional.of(str);
            return this;
        }

        private Optional<String> computeKid() throws GeneralSecurityException {
            if (((JwtHmacParameters) this.parameters.get()).getKidStrategy().equals(JwtHmacParameters.KidStrategy.BASE64_ENCODED_KEY_ID)) {
                byte[] bArrArray = ByteBuffer.allocate(4).putInt(((Integer) this.idRequirement.get()).intValue()).array();
                if (this.customKid.isPresent()) {
                    throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
                }
                return Optional.of(Base64.urlSafeEncode(bArrArray));
            }
            if (((JwtHmacParameters) this.parameters.get()).getKidStrategy().equals(JwtHmacParameters.KidStrategy.CUSTOM)) {
                if (this.customKid.isPresent()) {
                    return this.customKid;
                }
                throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
            }
            if (!((JwtHmacParameters) this.parameters.get()).getKidStrategy().equals(JwtHmacParameters.KidStrategy.IGNORED)) {
                throw new IllegalStateException("Unknown kid strategy");
            }
            if (this.customKid.isPresent()) {
                throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
            }
            return Optional.empty();
        }

        public JwtHmacKey build() throws GeneralSecurityException {
            if (!this.parameters.isPresent()) {
                throw new GeneralSecurityException("Parameters are required");
            }
            if (!this.keyBytes.isPresent()) {
                throw new GeneralSecurityException("KeyBytes are required");
            }
            if (((JwtHmacParameters) this.parameters.get()).getKeySizeBytes() != ((SecretBytes) this.keyBytes.get()).size()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (((JwtHmacParameters) this.parameters.get()).hasIdRequirement() && !this.idRequirement.isPresent()) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!((JwtHmacParameters) this.parameters.get()).hasIdRequirement() && this.idRequirement.isPresent()) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new JwtHmacKey((JwtHmacParameters) this.parameters.get(), (SecretBytes) this.keyBytes.get(), this.idRequirement, computeKid());
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private JwtHmacKey(JwtHmacParameters jwtHmacParameters, SecretBytes secretBytes, Optional<Integer> optional, Optional<String> optional2) {
        this.parameters = jwtHmacParameters;
        this.key = secretBytes;
        this.idRequirement = optional;
        this.kid = optional2;
    }

    @Override // com.google.crypto.tink.Key
    @Nullable
    public Integer getIdRequirementOrNull() {
        return (Integer) this.idRequirement.orElse(null);
    }

    @Override // com.google.crypto.tink.Key
    public boolean equalsKey(Key key) {
        if (!(key instanceof JwtHmacKey)) {
            return false;
        }
        JwtHmacKey jwtHmacKey = (JwtHmacKey) key;
        return jwtHmacKey.parameters.equals(this.parameters) && jwtHmacKey.key.equalsSecretBytes(this.key) && jwtHmacKey.kid.equals(this.kid) && jwtHmacKey.idRequirement.equals(this.idRequirement);
    }

    @Override // com.google.crypto.tink.jwt.JwtMacKey, com.google.crypto.tink.Key
    public JwtHmacParameters getParameters() {
        return this.parameters;
    }

    @Override // com.google.crypto.tink.jwt.JwtMacKey
    public Optional<String> getKid() {
        return this.kid;
    }

    public SecretBytes getKeyBytes() {
        return this.key;
    }
}
