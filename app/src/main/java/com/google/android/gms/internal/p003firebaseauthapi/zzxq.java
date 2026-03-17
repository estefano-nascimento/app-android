package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzxq implements zzabo {
    final /* synthetic */ zzaah zza;
    final /* synthetic */ zzyk zzb;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzaeg zzaegVar = (zzaeg) obj;
        zzadg zzadgVar = new zzadg(zzaegVar.zzd(), zzaegVar.zzc(), Long.valueOf(zzaegVar.zzb()), "Bearer");
        zzyk zzykVar = this.zzb;
        boolean zZze = zzaegVar.zze();
        zzykVar.zzQ(zzadgVar, null, null, Boolean.valueOf(zZze), null, this.zza, this);
    }

    zzxq(zzyk zzykVar, zzaah zzaahVar) {
        this.zzb = zzykVar;
        this.zza = zzaahVar;
    }
}
