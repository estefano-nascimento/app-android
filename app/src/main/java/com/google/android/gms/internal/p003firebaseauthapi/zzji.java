package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzji implements zziz {
    private final zziu zza;
    private final int zzb;

    static zzji zzc(int i) throws GeneralSecurityException {
        int i2 = i - 1;
        return i2 != 0 ? i2 != 1 ? new zzji(new zziu("HmacSha512"), 3) : new zzji(new zziu("HmacSha384"), 2) : new zzji(new zziu("HmacSha256"), 1);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zziz
    public final byte[] zza(byte[] bArr, zzja zzjaVar) throws GeneralSecurityException {
        byte[] bArrZzf = zzur.zzf(zzur.zzg(this.zzb, zzjaVar.zza().zzc()), zzur.zzh(zzur.zzi(this.zzb), 1, bArr));
        byte[] bArrZzb = zzuk.zzb(bArr, zzjaVar.zzb().zzc());
        byte[] bArrZzd = zzjh.zzd(zzb());
        zziu zziuVar = this.zza;
        return zziuVar.zzb(null, bArrZzf, "eae_prk", bArrZzb, "shared_secret", bArrZzd, zziuVar.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zziz
    public final byte[] zzb() throws GeneralSecurityException {
        int i = this.zzb - 1;
        return i != 0 ? i != 1 ? zzjh.zze : zzjh.zzd : zzjh.zzc;
    }

    private zzji(zziu zziuVar, int i) {
        this.zza = zziuVar;
        this.zzb = i;
    }
}
