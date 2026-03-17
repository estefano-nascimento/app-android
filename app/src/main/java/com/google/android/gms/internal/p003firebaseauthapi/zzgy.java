package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzgy extends zzgz {
    public zzgy(byte[] bArr, int i) throws InvalidKeyException {
        super(bArr, i);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzgz
    public final int zza() {
        return 12;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzgz
    public final int[] zzb(int[] iArr, int i) {
        int length = iArr.length;
        if (length != 3) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(length * 32)));
        }
        int[] iArr2 = new int[16];
        zzgv.zzb(iArr2, this.zza);
        iArr2[12] = i;
        System.arraycopy(iArr, 0, iArr2, 13, 3);
        return iArr2;
    }
}
