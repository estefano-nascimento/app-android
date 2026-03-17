package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzxr implements zzabo {
    final /* synthetic */ zzxs zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zzb.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzacq zzacqVar = (zzacq) obj;
        this.zza.zzc.zzQ(new zzadg(zzacqVar.zzc(), zzacqVar.zzb(), Long.valueOf(zzadi.zza(zzacqVar.zzb())), "Bearer"), null, null, false, null, this.zza.zzb, this);
    }

    zzxr(zzxs zzxsVar) {
        this.zza = zzxsVar;
    }
}
