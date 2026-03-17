package com.google.crypto.tink.streamingaead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class AesCtrHmacStreamingParameters extends StreamingAeadParameters {
    private final Integer ciphertextSegmentSizeBytes;
    private final Integer derivedKeySizeBytes;
    private final HashType hkdfHashType;
    private final HashType hmacHashType;
    private final Integer hmacTagSizeBytes;
    private final Integer keySizeBytes;

    @Immutable
    public static final class HashType {
        public static final HashType SHA1 = new HashType("SHA1");
        public static final HashType SHA256 = new HashType("SHA256");
        public static final HashType SHA512 = new HashType("SHA512");
        private final String name;

        private HashType(String str) {
            this.name = str;
        }

        public final String toString() {
            return this.name;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        @Nullable
        private Integer keySizeBytes = null;

        @Nullable
        private Integer derivedKeySizeBytes = null;

        @Nullable
        private HashType hkdfHashType = null;

        @Nullable
        private HashType hmacHashType = null;

        @Nullable
        private Integer hmacTagSizeBytes = null;

        @Nullable
        private Integer ciphertextSegmentSizeBytes = null;

        public final Builder setKeySizeBytes(int i) {
            this.keySizeBytes = Integer.valueOf(i);
            return this;
        }

        public final Builder setDerivedKeySizeBytes(int i) {
            this.derivedKeySizeBytes = Integer.valueOf(i);
            return this;
        }

        public final Builder setCiphertextSegmentSizeBytes(int i) {
            this.ciphertextSegmentSizeBytes = Integer.valueOf(i);
            return this;
        }

        public final AesCtrHmacStreamingParameters build() throws GeneralSecurityException {
            if (this.keySizeBytes == null) {
                throw new GeneralSecurityException("keySizeBytes needs to be set");
            }
            Integer num = this.derivedKeySizeBytes;
            if (num == null) {
                throw new GeneralSecurityException("derivedKeySizeBytes needs to be set");
            }
            if (this.hkdfHashType == null) {
                throw new GeneralSecurityException("hkdfHashType needs to be set");
            }
            if (this.hmacHashType == null) {
                throw new GeneralSecurityException("hmacHashType needs to be set");
            }
            if (this.hmacTagSizeBytes == null) {
                throw new GeneralSecurityException("hmacTagSizeBytes needs to be set");
            }
            if (this.ciphertextSegmentSizeBytes == null) {
                throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be set");
            }
            if (num.intValue() != 16 && this.derivedKeySizeBytes.intValue() != 32) {
                StringBuilder sb = new StringBuilder("derivedKeySizeBytes needs to be 16 or 32, not ");
                sb.append(this.derivedKeySizeBytes);
                throw new GeneralSecurityException(sb.toString());
            }
            if (this.keySizeBytes.intValue() < this.derivedKeySizeBytes.intValue()) {
                StringBuilder sb2 = new StringBuilder("keySizeBytes needs to be at least derivedKeySizeBytes, i.e., ");
                sb2.append(this.derivedKeySizeBytes);
                throw new GeneralSecurityException(sb2.toString());
            }
            if (this.ciphertextSegmentSizeBytes.intValue() <= this.derivedKeySizeBytes.intValue() + this.hmacTagSizeBytes.intValue() + 8) {
                StringBuilder sb3 = new StringBuilder("ciphertextSegmentSizeBytes needs to be at least derivedKeySizeBytes + hmacTagSizeBytes + 9, i.e., ");
                sb3.append(this.derivedKeySizeBytes.intValue() + this.hmacTagSizeBytes.intValue() + 9);
                throw new GeneralSecurityException(sb3.toString());
            }
            int i = this.hmacHashType != HashType.SHA256 ? this.hmacHashType == HashType.SHA1 ? 20 : 0 : 32;
            if (this.hmacHashType == HashType.SHA512) {
                i = 64;
            }
            if (this.hmacTagSizeBytes.intValue() < 10 || this.hmacTagSizeBytes.intValue() > i) {
                StringBuilder sb4 = new StringBuilder("hmacTagSize must be in range [10, ");
                sb4.append(i);
                sb4.append("], but is ");
                sb4.append(this.hmacTagSizeBytes);
                throw new GeneralSecurityException(sb4.toString());
            }
            return new AesCtrHmacStreamingParameters(this.keySizeBytes, this.derivedKeySizeBytes, this.hkdfHashType, this.hmacHashType, this.hmacTagSizeBytes, this.ciphertextSegmentSizeBytes);
        }

        public final Builder setHmacTagSizeBytes(Integer num) {
            this.hmacTagSizeBytes = num;
            return this;
        }

        public final Builder setHmacHashType(HashType hashType) {
            this.hmacHashType = hashType;
            return this;
        }

        public final Builder setHkdfHashType(HashType hashType) {
            this.hkdfHashType = hashType;
            return this;
        }
    }

    private AesCtrHmacStreamingParameters(Integer num, Integer num2, HashType hashType, HashType hashType2, Integer num3, Integer num4) {
        this.keySizeBytes = num;
        this.derivedKeySizeBytes = num2;
        this.hkdfHashType = hashType;
        this.hmacHashType = hashType2;
        this.hmacTagSizeBytes = num3;
        this.ciphertextSegmentSizeBytes = num4;
    }

    public int getKeySizeBytes() {
        return this.keySizeBytes.intValue();
    }

    public int getDerivedKeySizeBytes() {
        return this.derivedKeySizeBytes.intValue();
    }

    public int getHmacTagSizeBytes() {
        return this.hmacTagSizeBytes.intValue();
    }

    public int getCiphertextSegmentSizeBytes() {
        return this.ciphertextSegmentSizeBytes.intValue();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesCtrHmacStreamingParameters)) {
            return false;
        }
        AesCtrHmacStreamingParameters aesCtrHmacStreamingParameters = (AesCtrHmacStreamingParameters) obj;
        return aesCtrHmacStreamingParameters.getKeySizeBytes() == getKeySizeBytes() && aesCtrHmacStreamingParameters.getDerivedKeySizeBytes() == getDerivedKeySizeBytes() && aesCtrHmacStreamingParameters.getHkdfHashType() == getHkdfHashType() && aesCtrHmacStreamingParameters.getHmacHashType() == getHmacHashType() && aesCtrHmacStreamingParameters.getHmacTagSizeBytes() == getHmacTagSizeBytes() && aesCtrHmacStreamingParameters.getCiphertextSegmentSizeBytes() == getCiphertextSegmentSizeBytes();
    }

    public int hashCode() {
        return Objects.hash(AesCtrHmacStreamingParameters.class, this.keySizeBytes, this.derivedKeySizeBytes, this.hkdfHashType, this.hmacHashType, this.hmacTagSizeBytes, this.ciphertextSegmentSizeBytes);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AesCtrHmacStreaming Parameters (IKM size: ");
        sb.append(this.keySizeBytes);
        sb.append(", ");
        sb.append(this.derivedKeySizeBytes);
        sb.append("-byte AES key, ");
        sb.append(this.hkdfHashType);
        sb.append(" for HKDF, ");
        sb.append(this.hkdfHashType);
        sb.append(" for HMAC, ");
        sb.append(this.hmacTagSizeBytes);
        sb.append("-byte tags, ");
        sb.append(this.ciphertextSegmentSizeBytes);
        sb.append("-byte ciphertexts)");
        return sb.toString();
    }

    public HashType getHmacHashType() {
        return this.hmacHashType;
    }

    public HashType getHkdfHashType() {
        return this.hkdfHashType;
    }
}
