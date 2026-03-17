package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzxm implements zzabo {
    final /* synthetic */ String zza;
    final /* synthetic */ zzaah zzb;
    final /* synthetic */ zzyk zzc;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zzb.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzadg zzadgVar = (zzadg) obj;
        this.zzc.zza.zzf(new zzacv(zzadgVar.zze()), new zzxl(this, this, zzadgVar));
    }

    zzxm(zzyk zzykVar, String str, zzaah zzaahVar) {
        this.zzc = zzykVar;
        this.zza = str;
        this.zzb = zzaahVar;
    }
}
