package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;

/* JADX INFO: loaded from: classes9.dex */
final class zzyg implements zzabo {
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
        zzadr zzadrVar = new zzadr();
        zzadrVar.zze(zzadgVar.zze());
        zzadrVar.zzd(this.zza);
        zzyk.zze(this.zzc, this.zzb, zzadgVar, zzadrVar, this);
    }

    zzyg(zzyk zzykVar, String str, zzaah zzaahVar) {
        this.zzc = zzykVar;
        this.zza = str;
        this.zzb = zzaahVar;
    }
}
