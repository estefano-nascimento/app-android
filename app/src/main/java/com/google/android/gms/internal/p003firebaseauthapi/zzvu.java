package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzvu implements zzbb {
    private final zzhd zza;

    public zzvu(byte[] bArr) throws GeneralSecurityException {
        this.zza = new zzhd(bArr);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbb
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 24);
        return this.zza.zzb(ByteBuffer.wrap(bArr, 24, length - 24), bArrCopyOf, bArr2);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbb
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }
}
