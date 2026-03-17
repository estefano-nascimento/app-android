package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzgg implements zzbb {
    private static final byte[] zza = new byte[0];
    private final zzss zzb;
    private final zzbb zzc;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbb
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i <= 0 || i > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i];
            byteBufferWrap.get(bArr3, 0, i);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            byte[] bArrZza = this.zzc.zza(bArr3, zza);
            String strZzf = this.zzb.zzf();
            int i2 = zzco.zza;
            zzaff zzaffVar = zzaff.zzb;
            return ((zzbb) zzco.zze(strZzf, zzaff.zzn(bArrZza, 0, bArrZza.length), zzbb.class)).zza(bArr4, bArr2);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e) {
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbb
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }

    public zzgg(zzss zzssVar, zzbb zzbbVar) {
        this.zzb = zzssVar;
        this.zzc = zzbbVar;
    }
}
