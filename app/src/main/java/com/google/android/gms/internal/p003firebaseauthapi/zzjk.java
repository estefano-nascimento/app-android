package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class zzjk implements zziz {
    private final zziu zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zziz
    public final byte[] zza(byte[] bArr, zzja zzjaVar) throws GeneralSecurityException {
        byte[] bArrZza = zzvt.zza(zzjaVar.zza().zzc(), bArr);
        byte[] bArrZzb = zzuk.zzb(bArr, zzjaVar.zzb().zzc());
        byte[] bArrZzd = zzjh.zzd(zzjh.zzb);
        zziu zziuVar = this.zza;
        return zziuVar.zzb(null, bArrZza, "eae_prk", bArrZzb, "shared_secret", bArrZzd, zziuVar.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zziz
    public final byte[] zzb() throws GeneralSecurityException {
        if (Arrays.equals(this.zza.zzc(), zzjh.zzf)) {
            return zzjh.zzb;
        }
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    }

    zzjk(zziu zziuVar) {
        this.zza = zziuVar;
    }
}
