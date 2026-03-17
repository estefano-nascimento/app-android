package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Poly1305;
import com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Poly1305Jce;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
final class ChaCha20Poly1305HpkeAead implements HpkeAead {
    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public final int getKeyLength() {
        return 32;
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public final int getNonceLength() {
        return 12;
    }

    ChaCha20Poly1305HpkeAead() {
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public final byte[] seal(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != getKeyLength()) {
            StringBuilder sb = new StringBuilder("Unexpected key length: ");
            sb.append(getKeyLength());
            throw new InvalidAlgorithmParameterException(sb.toString());
        }
        if (InsecureNonceChaCha20Poly1305Jce.isSupported()) {
            return InsecureNonceChaCha20Poly1305Jce.create(bArr).encrypt(bArr2, bArr3, bArr4);
        }
        return new InsecureNonceChaCha20Poly1305(bArr).encrypt(bArr2, bArr3, bArr4);
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public final byte[] open(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != getKeyLength()) {
            StringBuilder sb = new StringBuilder("Unexpected key length: ");
            sb.append(getKeyLength());
            throw new InvalidAlgorithmParameterException(sb.toString());
        }
        if (InsecureNonceChaCha20Poly1305Jce.isSupported()) {
            return InsecureNonceChaCha20Poly1305Jce.create(bArr).decrypt(bArr2, bArr3, bArr4);
        }
        return new InsecureNonceChaCha20Poly1305(bArr).decrypt(bArr2, bArr3, bArr4);
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public final byte[] getAeadId() {
        return HpkeUtil.CHACHA20_POLY1305_AEAD_ID;
    }
}
