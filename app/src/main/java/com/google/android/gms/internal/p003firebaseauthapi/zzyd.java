package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzyd implements zzabo {
    final /* synthetic */ zzaah zza;
    final /* synthetic */ zzyk zzb;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzaee zzaeeVar = (zzaee) obj;
        if (zzaeeVar.zzm()) {
            this.zza.zzf(new zzwq(zzaeeVar.zzg(), zzaeeVar.zzl(), zzaeeVar.zzc()));
        } else {
            zzyk.zzd(this.zzb, zzaeeVar, this.zza, this);
        }
    }

    zzyd(zzyk zzykVar, zzaah zzaahVar) {
        this.zzb = zzykVar;
        this.zza = zzaahVar;
    }
}
