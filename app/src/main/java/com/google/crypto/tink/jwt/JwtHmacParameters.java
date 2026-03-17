package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class JwtHmacParameters extends JwtMacParameters {
    private final Algorithm algorithm;
    private final int keySizeBytes;
    private final KidStrategy kidStrategy;

    @Immutable
    public static final class KidStrategy {
        private final String name;
        public static final KidStrategy BASE64_ENCODED_KEY_ID = new KidStrategy("BASE64_ENCODED_KEY_ID");
        public static final KidStrategy IGNORED = new KidStrategy("IGNORED");
        public static final KidStrategy CUSTOM = new KidStrategy("CUSTOM");

        private KidStrategy(String str) {
            this.name = str;
        }

        public final String toString() {
            return this.name;
        }
    }

    @Immutable
    public static final class Algorithm {
        public static final Algorithm HS256 = new Algorithm("HS256");
        public static final Algorithm HS384 = new Algorithm("HS384");
        public static final Algorithm HS512 = new Algorithm("HS512");
        private final String name;

        private Algorithm(String str) {
            this.name = str;
        }

        public final String toString() {
            return this.name;
        }

        public final String getStandardName() {
            return this.name;
        }
    }

    public static final class Builder {
        public static int ColorUtilsCompanion;
        public static int FlutterError;
        Optional<Algorithm> algorithm;
        Optional<Integer> keySizeBytes;
        Optional<KidStrategy> kidStrategy;

        public final Builder setKeySizeBytes(int i) {
            this.keySizeBytes = Optional.of(Integer.valueOf(i));
            return this;
        }

        public final Builder setKidStrategy(KidStrategy kidStrategy) {
            this.kidStrategy = Optional.of(kidStrategy);
            return this;
        }

        public final Builder setAlgorithm(Algorithm algorithm) {
            this.algorithm = Optional.of(algorithm);
            return this;
        }

        public final JwtHmacParameters build() throws GeneralSecurityException {
            if (!this.keySizeBytes.isPresent()) {
                throw new GeneralSecurityException("Key Size must be set");
            }
            if (!this.algorithm.isPresent()) {
                throw new GeneralSecurityException("Algorithm must be set");
            }
            if (!this.kidStrategy.isPresent()) {
                throw new GeneralSecurityException("KidStrategy must be set");
            }
            if (((Integer) this.keySizeBytes.get()).intValue() < 16) {
                throw new GeneralSecurityException("Key size must be at least 16 bytes");
            }
            return new JwtHmacParameters(((Integer) this.keySizeBytes.get()).intValue(), (KidStrategy) this.kidStrategy.get(), (Algorithm) this.algorithm.get());
        }

        private Builder() {
            this.keySizeBytes = Optional.empty();
            this.kidStrategy = Optional.empty();
            this.algorithm = Optional.empty();
        }

        public static int ColorUtils() {
            int i = ColorUtilsCompanion;
            int i2 = i % 8479269;
            ColorUtilsCompanion = i + 1;
            if (i2 != 0) {
                return FlutterError;
            }
            int iNextInt = new Random().nextInt(686366701);
            FlutterError = iNextInt;
            return iNextInt;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private JwtHmacParameters(int i, KidStrategy kidStrategy, Algorithm algorithm) {
        this.keySizeBytes = i;
        this.kidStrategy = kidStrategy;
        this.algorithm = algorithm;
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean hasIdRequirement() {
        return this.kidStrategy.equals(KidStrategy.BASE64_ENCODED_KEY_ID);
    }

    @Override // com.google.crypto.tink.jwt.JwtMacParameters
    public boolean allowKidAbsent() {
        return this.kidStrategy.equals(KidStrategy.CUSTOM) || this.kidStrategy.equals(KidStrategy.IGNORED);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JwtHmacParameters)) {
            return false;
        }
        JwtHmacParameters jwtHmacParameters = (JwtHmacParameters) obj;
        return jwtHmacParameters.keySizeBytes == this.keySizeBytes && jwtHmacParameters.kidStrategy.equals(this.kidStrategy) && jwtHmacParameters.algorithm.equals(this.algorithm);
    }

    public int hashCode() {
        return Objects.hash(JwtHmacParameters.class, Integer.valueOf(this.keySizeBytes), this.kidStrategy, this.algorithm);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("JWT HMAC Parameters (kidStrategy: ");
        sb.append(this.kidStrategy);
        sb.append(", Algorithm ");
        sb.append(this.algorithm);
        sb.append(", and ");
        sb.append(this.keySizeBytes);
        sb.append("-byte key)");
        return sb.toString();
    }

    public KidStrategy getKidStrategy() {
        return this.kidStrategy;
    }

    public int getKeySizeBytes() {
        return this.keySizeBytes;
    }

    public Algorithm getAlgorithm() {
        return this.algorithm;
    }
}
