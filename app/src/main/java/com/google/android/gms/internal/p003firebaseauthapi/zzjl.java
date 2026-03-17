package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzjl implements zzja {
    private final zzvv zza;
    private final zzvv zzb;

    private zzjl(byte[] bArr, byte[] bArr2) {
        this.zza = zzvv.zzb(bArr);
        this.zzb = zzvv.zzb(bArr2);
    }

    static zzjl zzc(byte[] bArr) throws GeneralSecurityException {
        return new zzjl(bArr, zzvt.zzb(bArr));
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
