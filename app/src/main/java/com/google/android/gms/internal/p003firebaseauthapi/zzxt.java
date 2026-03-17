package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzxt implements zzabo {
    final /* synthetic */ zzaah zza;
    final /* synthetic */ zzyk zzb;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzacr zzacrVar = (zzacr) obj;
        this.zzb.zzQ(new zzadg(zzacrVar.zzc(), zzacrVar.zzb(), Long.valueOf(zzadi.zza(zzacrVar.zzb())), "Bearer"), null, null, false, null, this.zza, this);
    }

    zzxt(zzyk zzykVar, zzaah zzaahVar) {
        this.zzb = zzykVar;
        this.zza = zzaahVar;
    }
}
