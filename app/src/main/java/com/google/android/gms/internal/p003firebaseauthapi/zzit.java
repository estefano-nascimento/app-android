package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes9.dex */
final class zzit implements zziv {
    @Override // com.google.android.gms.internal.p003firebaseauthapi.zziv
    public final int zza() {
        return 32;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zziv
    public final byte[] zzb() {
        return zzjh.zzk;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zziv
    public final byte[] zzc(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length == 32) {
            return new zzha(bArr).zzc(bArr2, bArr3, bArr4);
        }
        throw new InvalidAlgorithmParameterException("Unexpected key length: 32");
    }

    zzit() {
    }
}
