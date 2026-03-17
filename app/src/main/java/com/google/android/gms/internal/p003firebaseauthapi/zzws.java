package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzws implements zzabo {
    final /* synthetic */ zzaah zza;
    final /* synthetic */ zzyk zzb;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzaei zzaeiVar = (zzaei) obj;
        if (zzaeiVar.zzg()) {
            this.zza.zzf(new zzwq(zzaeiVar.zzd(), zzaeiVar.zzf(), null));
        } else {
            this.zzb.zzQ(new zzadg(zzaeiVar.zze(), zzaeiVar.zzc(), Long.valueOf(zzaeiVar.zzb()), "Bearer"), null, null, false, null, this.zza, this);
        }
    }

    zzws(zzyk zzykVar, zzaah zzaahVar) {
        this.zzb = zzykVar;
        this.zza = zzaahVar;
    }
}
