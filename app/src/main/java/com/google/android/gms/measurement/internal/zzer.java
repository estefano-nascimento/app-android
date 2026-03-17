package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes5.dex */
final class zzer implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Object zzc;
    final /* synthetic */ Object zzd;
    final /* synthetic */ Object zze;
    final /* synthetic */ zzeu zzf;

    @Override // java.lang.Runnable
    public final void run() {
        zzfj zzfjVarZzm = this.zzf.zzt.zzm();
        if (!zzfjVarZzm.zzy()) {
            Log.println(6, this.zzf.zzr(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        zzeu zzeuVar = this.zzf;
        if (zzeuVar.zza == 0) {
            if (zzeuVar.zzt.zzf().zzy()) {
                zzeu zzeuVar2 = this.zzf;
                zzeuVar2.zzt.zzay();
                zzeuVar2.zza = 'C';
            } else {
                zzeu zzeuVar3 = this.zzf;
                zzeuVar3.zzt.zzay();
                zzeuVar3.zza = 'c';
            }
        }
        zzeu zzeuVar4 = this.zzf;
        if (zzeuVar4.zzb < 0) {
            zzeuVar4.zzt.zzf().zzh();
            zzeuVar4.zzb = 77000L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.zza);
        zzeu zzeuVar5 = this.zzf;
        String strSubstring = "2" + cCharAt + zzeuVar5.zza + zzeuVar5.zzb + Global.COLON + zzeu.zzo(true, this.zzb, this.zzc, this.zzd, this.zze);
        if (strSubstring.length() > 1024) {
            strSubstring = this.zzb.substring(0, 1024);
        }
        zzfh zzfhVar = zzfjVarZzm.zzb;
        if (zzfhVar != null) {
            zzfhVar.zzb(strSubstring, 1L);
        }
    }

    zzer(zzeu zzeuVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.zzf = zzeuVar;
        this.zza = i;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        this.zze = obj3;
    }
}
