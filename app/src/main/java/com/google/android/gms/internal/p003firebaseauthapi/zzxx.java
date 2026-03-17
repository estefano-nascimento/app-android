package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class zzxx implements zzabo {
    final /* synthetic */ zzabo zza;
    final /* synthetic */ zzadg zzb;
    final /* synthetic */ zzxy zzc;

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
            this.zzc.zza.zzk(this.zzb, (zzacx) listZzb.get(0));
        }
    }

    zzxx(zzxy zzxyVar, zzabo zzaboVar, zzadg zzadgVar) {
        this.zzc = zzxyVar;
        this.zza = zzaboVar;
        this.zzb = zzadgVar;
    }
}
