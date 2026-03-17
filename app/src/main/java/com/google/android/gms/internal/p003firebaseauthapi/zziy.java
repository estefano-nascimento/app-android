package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zziy implements zzbi {
    private final zzsi zza;
    private final zziz zzb;
    private final zziv zzc;
    private final zziu zzd;

    static zziy zza(zzsi zzsiVar) throws GeneralSecurityException {
        if (zzsiVar.zzg().zzp()) {
            throw new IllegalArgumentException("HpkePublicKey.public_key is empty.");
        }
        zzsc zzscVarZzb = zzsiVar.zzb();
        return new zziy(zzsiVar, zzjb.zzb(zzscVarZzb), zzjb.zzc(zzscVarZzb), zzjb.zza(zzscVarZzb));
    }

    private zziy(zzsi zzsiVar, zziz zzizVar, zziu zziuVar, zziv zzivVar) {
        this.zza = zzsiVar;
        this.zzb = zzizVar;
        this.zzd = zziuVar;
        this.zzc = zzivVar;
    }
}
