package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzxf implements zzabo {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzaah zzc;
    final /* synthetic */ zzyk zzd;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zzc.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        zzadg zzadgVar = (zzadg) obj;
        zzadr zzadrVar = new zzadr();
        zzadrVar.zze(zzadgVar.zze());
        zzadrVar.zzd(this.zza);
        zzadrVar.zzg(this.zzb);
        zzyk.zze(this.zzd, this.zzc, zzadgVar, zzadrVar, this);
    }

    zzxf(zzyk zzykVar, String str, String str2, zzaah zzaahVar) {
        this.zzd = zzykVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzaahVar;
    }
}
