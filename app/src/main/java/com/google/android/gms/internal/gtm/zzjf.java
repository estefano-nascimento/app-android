package com.google.android.gms.internal.gtm;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes9.dex */
final class zzjf implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhg zzd;
    final /* synthetic */ zzji zze;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            if (!this.zze.zza.containsKey(this.zza)) {
                this.zze.zza.put(this.zza, this.zze.zzc.zza(this.zza, this.zzb, this.zzc));
            }
            z = true;
        } catch (Exception e) {
            zzgt.zzb("Fail to load container: ", e, this.zze.zze);
            z = false;
        }
        try {
            zzhg zzhgVar = this.zzd;
            if (zzhgVar != null) {
                zzhgVar.zze(z, this.zza);
            }
        } catch (RemoteException e2) {
            zzgt.zzb("Error relaying callback: ", e2, this.zze.zze);
        }
    }

    zzjf(zzji zzjiVar, String str, String str2, String str3, zzhg zzhgVar) {
        this.zze = zzjiVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = zzhgVar;
    }
}
