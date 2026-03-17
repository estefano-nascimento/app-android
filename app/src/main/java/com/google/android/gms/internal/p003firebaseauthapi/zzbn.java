package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
final class zzbn implements zzbp {
    final /* synthetic */ zzkh zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbp
    public final zzbk zza(Class cls) throws GeneralSecurityException {
        try {
            return new zzbm(this.zza, cls);
        } catch (IllegalArgumentException e) {
            throw new GeneralSecurityException("Primitive type not supported", e);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbp
    public final zzbk zzb() {
        zzkh zzkhVar = this.zza;
        return new zzbm(zzkhVar, zzkhVar.zzj());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbp
    public final Class zzd() {
        return null;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbp
    public final Set zze() {
        return this.zza.zzm();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbp
    public final Class zzc() {
        return this.zza.getClass();
    }

    zzbn(zzkh zzkhVar) {
        this.zza = zzkhVar;
    }
}
