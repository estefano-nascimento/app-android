package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzxe implements zzabo {
    final /* synthetic */ zzaah zza;
    final /* synthetic */ zzyk zzb;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzaek zzaekVar = (zzaek) obj;
        zzadg zzadgVar = new zzadg(zzaekVar.zze(), zzaekVar.zzc(), Long.valueOf(zzaekVar.zzb()), "Bearer");
        zzyk zzykVar = this.zzb;
        boolean zZzg = zzaekVar.zzg();
        zzykVar.zzQ(zzadgVar, null, null, Boolean.valueOf(zZzg), null, this.zza, this);
    }

    zzxe(zzyk zzykVar, zzaah zzaahVar) {
        this.zzb = zzykVar;
        this.zza = zzaahVar;
    }
}
