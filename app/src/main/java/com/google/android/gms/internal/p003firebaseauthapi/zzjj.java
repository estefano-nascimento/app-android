package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzjj implements zzja {
    private final zzvv zza;
    private final zzvv zzb;

    private zzjj(byte[] bArr, byte[] bArr2) {
        this.zza = zzvv.zzb(bArr);
        this.zzb = zzvv.zzb(bArr2);
    }

    static zzjj zzc(byte[] bArr, byte[] bArr2, int i) throws GeneralSecurityException {
        zzur.zzd(zzur.zzh(zzur.zzi(i), 1, bArr2), zzur.zzg(i, bArr));
        return new zzjj(bArr, bArr2);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzja
    public final zzvv zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzja
    public final zzvv zza() {
        return this.zza;
    }
}
