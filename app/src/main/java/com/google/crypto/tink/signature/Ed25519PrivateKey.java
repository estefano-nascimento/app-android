package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.Ed25519;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
public final class Ed25519PrivateKey extends SignaturePrivateKey {
    private final SecretBytes privateKeyBytes;
    private final Ed25519PublicKey publicKey;

    private Ed25519PrivateKey(Ed25519PublicKey ed25519PublicKey, SecretBytes secretBytes) {
        this.publicKey = ed25519PublicKey;
        this.privateKeyBytes = secretBytes;
    }

    public static Ed25519PrivateKey create(Ed25519PublicKey ed25519PublicKey, SecretBytes secretBytes) throws GeneralSecurityException {
        if (ed25519PublicKey == null) {
            throw new GeneralSecurityException("Ed25519 key cannot be constructed without an Ed25519 public key");
        }
        if (secretBytes.size() != 32) {
            StringBuilder sb = new StringBuilder("Ed25519 key must be constructed with key of length 32 bytes, not ");
            sb.append(secretBytes.size());
            throw new GeneralSecurityException(sb.toString());
        }
        if (!Arrays.equals(ed25519PublicKey.getPublicKeyBytes().toByteArray(), Ed25519.scalarMultWithBaseToBytes(Ed25519.getHashedScalar(secretBytes.toByteArray(InsecureSecretKeyAccess.get()))))) {
            throw new GeneralSecurityException("Ed25519 keys mismatch");
        }
        return new Ed25519PrivateKey(ed25519PublicKey, secretBytes);
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey, com.google.crypto.tink.Key
    public final Ed25519Parameters getParameters() {
        return this.publicKey.getParameters();
    }

    @Override // com.google.crypto.tink.Key
    public final boolean equalsKey(Key key) {
        if (!(key instanceof Ed25519PrivateKey)) {
            return false;
        }
        Ed25519PrivateKey ed25519PrivateKey = (Ed25519PrivateKey) key;
        return ed25519PrivateKey.publicKey.equalsKey(this.publicKey) && this.privateKeyBytes.equalsSecretBytes(ed25519PrivateKey.privateKeyBytes);
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey, com.google.crypto.tink.PrivateKey
    public final Ed25519PublicKey getPublicKey() {
        return this.publicKey;
    }

    public final SecretBytes getPrivateKeyBytes() {
        return this.privateKeyBytes;
    }
}
