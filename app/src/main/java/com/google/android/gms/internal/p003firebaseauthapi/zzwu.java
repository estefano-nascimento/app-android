package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzwu implements zzabo {
    final /* synthetic */ zzaah zza;
    final /* synthetic */ zzyk zzb;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzaco zzacoVar = (zzaco) obj;
        if (zzacoVar.zzg()) {
            this.zza.zzf(new zzwq(zzacoVar.zzd(), zzacoVar.zzf(), null));
            return;
        }
        zzadg zzadgVar = new zzadg(zzacoVar.zze(), zzacoVar.zzc(), Long.valueOf(zzacoVar.zzb()), "Bearer");
        zzyk zzykVar = this.zzb;
        boolean zZzh = zzacoVar.zzh();
        zzykVar.zzQ(zzadgVar, null, null, Boolean.valueOf(zZzh), null, this.zza, this);
    }

    zzwu(zzyk zzykVar, zzaah zzaahVar) {
        this.zzb = zzykVar;
        this.zza = zzaahVar;
    }
}
