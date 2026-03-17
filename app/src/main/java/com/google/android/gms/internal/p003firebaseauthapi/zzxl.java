package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.auth.internal.zzak;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class zzxl implements zzabo {
    final /* synthetic */ zzabo zza;
    final /* synthetic */ zzadg zzb;
    final /* synthetic */ zzxm zzc;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zzc.zzb.zzh(zzak.zza(str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        List listZzb = ((zzacw) obj).zzb();
        if (listZzb == null || listZzb.isEmpty()) {
            this.zza.zza("No users.");
            return;
        }
        zzacx zzacxVar = (zzacx) listZzb.get(0);
        zzadr zzadrVar = new zzadr();
        zzadrVar.zze(this.zzb.zze());
        zzadrVar.zzb(this.zzc.zza);
        zzxm zzxmVar = this.zzc;
        zzyk.zzf(zzxmVar.zzc, zzxmVar.zzb, this.zzb, zzacxVar, zzadrVar, this.zza);
    }

    zzxl(zzxm zzxmVar, zzabo zzaboVar, zzadg zzadgVar) {
        this.zzc = zzxmVar;
        this.zza = zzaboVar;
        this.zzb = zzadgVar;
    }
}
