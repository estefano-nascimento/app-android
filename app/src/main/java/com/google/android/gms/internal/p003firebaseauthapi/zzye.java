package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzye implements zzabo {
    final /* synthetic */ zzaah zza;
    final /* synthetic */ zzyk zzb;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzadu zzaduVar = (zzadu) obj;
        this.zzb.zzQ(new zzadg(zzaduVar.zzd(), zzaduVar.zzc(), Long.valueOf(zzaduVar.zzb()), "Bearer"), null, null, true, null, this.zza, this);
    }

    zzye(zzyk zzykVar, zzaah zzaahVar) {
        this.zzb = zzykVar;
        this.zza = zzaahVar;
    }
}
