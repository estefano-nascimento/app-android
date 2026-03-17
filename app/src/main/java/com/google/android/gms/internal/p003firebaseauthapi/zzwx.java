package com.google.android.gms.internal.p003firebaseauthapi;

import android.text.TextUtils;
import com.google.firebase.auth.zze;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class zzwx implements zzabo {
    final /* synthetic */ zzabn zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ Boolean zzd;
    final /* synthetic */ zze zze;
    final /* synthetic */ zzaah zzf;
    final /* synthetic */ zzadg zzg;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabn
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabo
    public final /* synthetic */ void zzb(Object obj) {
        List listZzb = ((zzacw) obj).zzb();
        if (listZzb == null || listZzb.isEmpty()) {
            this.zza.zza("No users.");
            return;
        }
        int i = 0;
        zzacx zzacxVar = (zzacx) listZzb.get(0);
        zzadm zzadmVarZzl = zzacxVar.zzl();
        List listZzc = zzadmVarZzl != null ? zzadmVarZzl.zzc() : null;
        if (listZzc != null && !listZzc.isEmpty()) {
            if (TextUtils.isEmpty(this.zzb)) {
                ((zzadl) listZzc.get(0)).zzh(this.zzc);
            } else {
                while (true) {
                    if (i >= listZzc.size()) {
                        break;
                    }
                    if (((zzadl) listZzc.get(i)).zzf().equals(this.zzb)) {
                        ((zzadl) listZzc.get(i)).zzh(this.zzc);
                        break;
                    }
                    i++;
                }
            }
        }
        zzacxVar.zzh(this.zzd.booleanValue());
        zzacxVar.zze(this.zze);
        this.zzf.zzk(this.zzg, zzacxVar);
    }

    zzwx(zzyk zzykVar, zzabn zzabnVar, String str, String str2, Boolean bool, zze zzeVar, zzaah zzaahVar, zzadg zzadgVar) {
        this.zza = zzabnVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bool;
        this.zze = zzeVar;
        this.zzf = zzaahVar;
        this.zzg = zzadgVar;
    }
}
