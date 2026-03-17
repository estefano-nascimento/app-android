package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzjm {
    private final zzbb zza;
    private final zzbg zzb;

    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        zzbb zzbbVar = this.zza;
        return zzbbVar != null ? zzbbVar.zza(bArr, bArr2) : this.zzb.zza(bArr, bArr2);
    }

    public zzjm(zzbg zzbgVar) {
        this.zza = null;
        this.zzb = zzbgVar;
    }

    public zzjm(zzbb zzbbVar) {
        this.zza = zzbbVar;
        this.zzb = null;
    }
}
