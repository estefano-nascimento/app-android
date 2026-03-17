package com.google.crypto.tink.jwt;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.util.SecretBigInteger;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: loaded from: classes10.dex */
public final class JwtRsaSsaPkcs1PrivateKey extends JwtSignaturePrivateKey {
    private final SecretBigInteger d;
    private final SecretBigInteger dP;
    private final SecretBigInteger dQ;
    private final SecretBigInteger p;
    private final JwtRsaSsaPkcs1PublicKey publicKey;
    private final SecretBigInteger q;
    private final SecretBigInteger qInv;

    public static class Builder {
        private static final int PRIME_CERTAINTY = 10;
        private Optional<SecretBigInteger> d;
        private Optional<SecretBigInteger> dP;
        private Optional<SecretBigInteger> dQ;
        private Optional<SecretBigInteger> p;
        private Optional<JwtRsaSsaPkcs1PublicKey> publicKey;
        private Optional<SecretBigInteger> q;
        private Optional<SecretBigInteger> qInv;

        private Builder() {
            this.publicKey = Optional.empty();
            this.d = Optional.empty();
            this.p = Optional.empty();
            this.q = Optional.empty();
            this.dP = Optional.empty();
            this.dQ = Optional.empty();
            this.qInv = Optional.empty();
        }

        public Builder setPublicKey(JwtRsaSsaPkcs1PublicKey jwtRsaSsaPkcs1PublicKey) {
            this.publicKey = Optional.of(jwtRsaSsaPkcs1PublicKey);
            return this;
        }

        public Builder setPrimes(SecretBigInteger secretBigInteger, SecretBigInteger secretBigInteger2) {
            this.p = Optional.of(secretBigInteger);
            this.q = Optional.of(secretBigInteger2);
            return this;
        }

        public Builder setPrivateExponent(SecretBigInteger secretBigInteger) {
            this.d = Optional.of(secretBigInteger);
            return this;
        }

        public Builder setPrimeExponents(SecretBigInteger secretBigInteger, SecretBigInteger secretBigInteger2) {
            this.dP = Optional.of(secretBigInteger);
            this.dQ = Optional.of(secretBigInteger2);
            return this;
        }

        public Builder setCrtCoefficient(SecretBigInteger secretBigInteger) {
            this.qInv = Optional.of(secretBigInteger);
            return this;
        }

        public JwtRsaSsaPkcs1PrivateKey build() throws GeneralSecurityException {
            if (!this.publicKey.isPresent()) {
                throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
            }
            if (!this.p.isPresent() || !this.q.isPresent()) {
                throw new GeneralSecurityException("Cannot build without prime factors");
            }
            if (!this.d.isPresent()) {
                throw new GeneralSecurityException("Cannot build without private exponent");
            }
            if (!this.dP.isPresent() || !this.dQ.isPresent()) {
                throw new GeneralSecurityException("Cannot build without prime exponents");
            }
            if (!this.qInv.isPresent()) {
                throw new GeneralSecurityException("Cannot build without CRT coefficient");
            }
            BigInteger publicExponent = ((JwtRsaSsaPkcs1PublicKey) this.publicKey.get()).getParameters().getPublicExponent();
            BigInteger modulus = ((JwtRsaSsaPkcs1PublicKey) this.publicKey.get()).getModulus();
            BigInteger bigInteger = ((SecretBigInteger) this.p.get()).getBigInteger(InsecureSecretKeyAccess.get());
            BigInteger bigInteger2 = ((SecretBigInteger) this.q.get()).getBigInteger(InsecureSecretKeyAccess.get());
            BigInteger bigInteger3 = ((SecretBigInteger) this.d.get()).getBigInteger(InsecureSecretKeyAccess.get());
            BigInteger bigInteger4 = ((SecretBigInteger) this.dP.get()).getBigInteger(InsecureSecretKeyAccess.get());
            BigInteger bigInteger5 = ((SecretBigInteger) this.dQ.get()).getBigInteger(InsecureSecretKeyAccess.get());
            BigInteger bigInteger6 = ((SecretBigInteger) this.qInv.get()).getBigInteger(InsecureSecretKeyAccess.get());
            if (!bigInteger.isProbablePrime(10)) {
                throw new GeneralSecurityException("p is not a prime");
            }
            if (!bigInteger2.isProbablePrime(10)) {
                throw new GeneralSecurityException("q is not a prime");
            }
            if (!bigInteger.multiply(bigInteger2).equals(modulus)) {
                throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
            }
            BigInteger bigIntegerSubtract = bigInteger.subtract(BigInteger.ONE);
            BigInteger bigIntegerSubtract2 = bigInteger2.subtract(BigInteger.ONE);
            if (!publicExponent.multiply(bigInteger3).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(BigInteger.ONE)) {
                throw new GeneralSecurityException("D is invalid.");
            }
            if (!publicExponent.multiply(bigInteger4).mod(bigIntegerSubtract).equals(BigInteger.ONE)) {
                throw new GeneralSecurityException("dP is invalid.");
            }
            if (!publicExponent.multiply(bigInteger5).mod(bigIntegerSubtract2).equals(BigInteger.ONE)) {
                throw new GeneralSecurityException("dQ is invalid.");
            }
            if (!bigInteger2.multiply(bigInteger6).mod(bigInteger).equals(BigInteger.ONE)) {
                throw new GeneralSecurityException("qInv is invalid.");
            }
            return new JwtRsaSsaPkcs1PrivateKey((JwtRsaSsaPkcs1PublicKey) this.publicKey.get(), (SecretBigInteger) this.p.get(), (SecretBigInteger) this.q.get(), (SecretBigInteger) this.d.get(), (SecretBigInteger) this.dP.get(), (SecretBigInteger) this.dQ.get(), (SecretBigInteger) this.qInv.get());
        }
    }

    private JwtRsaSsaPkcs1PrivateKey(JwtRsaSsaPkcs1PublicKey jwtRsaSsaPkcs1PublicKey, SecretBigInteger secretBigInteger, SecretBigInteger secretBigInteger2, SecretBigInteger secretBigInteger3, SecretBigInteger secretBigInteger4, SecretBigInteger secretBigInteger5, SecretBigInteger secretBigInteger6) {
        this.publicKey = jwtRsaSsaPkcs1PublicKey;
        this.p = secretBigInteger;
        this.q = secretBigInteger2;
        this.d = secretBigInteger3;
        this.dP = secretBigInteger4;
        this.dQ = secretBigInteger5;
        this.qInv = secretBigInteger6;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey, com.google.crypto.tink.Key
    public final JwtRsaSsaPkcs1Parameters getParameters() {
        return this.publicKey.getParameters();
    }

    @Override // com.google.crypto.tink.Key
    public final boolean equalsKey(Key key) {
        if (!(key instanceof JwtRsaSsaPkcs1PrivateKey)) {
            return false;
        }
        JwtRsaSsaPkcs1PrivateKey jwtRsaSsaPkcs1PrivateKey = (JwtRsaSsaPkcs1PrivateKey) key;
        return jwtRsaSsaPkcs1PrivateKey.publicKey.equalsKey(this.publicKey) && this.p.equalsSecretBigInteger(jwtRsaSsaPkcs1PrivateKey.p) && this.q.equalsSecretBigInteger(jwtRsaSsaPkcs1PrivateKey.q) && this.d.equalsSecretBigInteger(jwtRsaSsaPkcs1PrivateKey.d) && this.dP.equalsSecretBigInteger(jwtRsaSsaPkcs1PrivateKey.dP) && this.dQ.equalsSecretBigInteger(jwtRsaSsaPkcs1PrivateKey.dQ) && this.qInv.equalsSecretBigInteger(jwtRsaSsaPkcs1PrivateKey.qInv);
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey, com.google.crypto.tink.PrivateKey
    public final JwtRsaSsaPkcs1PublicKey getPublicKey() {
        return this.publicKey;
    }

    public final SecretBigInteger getPrivateExponent() {
        return this.d;
    }

    public final SecretBigInteger getPrimeQ() {
        return this.q;
    }

    public final SecretBigInteger getPrimeP() {
        return this.p;
    }

    public final SecretBigInteger getPrimeExponentQ() {
        return this.dQ;
    }

    public final SecretBigInteger getPrimeExponentP() {
        return this.dP;
    }

    public final SecretBigInteger getCrtCoefficient() {
        return this.qInv;
    }
}
