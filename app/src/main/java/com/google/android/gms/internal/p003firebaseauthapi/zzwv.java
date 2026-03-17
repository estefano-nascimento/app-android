package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class zzwv implements zzabo {
    final /* synthetic */ zzabn zza;
    final /* synthetic */ zzaah zzb;
    final /* synthetic */ zzadg zzc;
    final /* synthetic */ zzadr zzd;
    final /* synthetic */ zzyk zze;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        List listZzb = ((zzacw) obj).zzb();
        if (listZzb == null || listZzb.isEmpty()) {
            this.zza.zza("No users");
        } else {
            zzyk.zzf(this.zze, this.zzb, this.zzc, (zzacx) listZzb.get(0), this.zzd, this.zza);
        }
    }

    zzwv(zzyk zzykVar, zzabn zzabnVar, zzaah zzaahVar, zzadg zzadgVar, zzadr zzadrVar) {
        this.zze = zzykVar;
        this.zza = zzabnVar;
        this.zzb = zzaahVar;
        this.zzc = zzadgVar;
        this.zzd = zzadrVar;
    }
}
