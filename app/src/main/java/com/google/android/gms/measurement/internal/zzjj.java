package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes9.dex */
final class zzjj implements Runnable {
    final /* synthetic */ zzaw zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ com.google.android.gms.internal.measurement.zzcf zzc;
    final /* synthetic */ zzjy zzd;

    @Override // java.lang.Runnable
    public final void run() {
        zzge zzgeVar;
        byte[] bArrZzu = null;
        try {
            try {
                zzjy zzjyVar = this.zzd;
                zzek zzekVar = zzjyVar.zzb;
                if (zzekVar == null) {
                    zzjyVar.zzt.zzaA().zzd().zza("Discarding data. Failed to send event to service to bundle");
                    zzgeVar = this.zzd.zzt;
                } else {
                    bArrZzu = zzekVar.zzu(this.zza, this.zzb);
                    this.zzd.zzQ();
                    zzgeVar = this.zzd.zzt;
                }
            } catch (RemoteException e) {
                this.zzd.zzt.zzaA().zzd().zzb("Failed to send event to the service to bundle", e);
                zzgeVar = this.zzd.zzt;
            }
            zzgeVar.zzv().zzT(this.zzc, bArrZzu);
        } catch (Throwable th) {
            this.zzd.zzt.zzv().zzT(this.zzc, bArrZzu);
            throw th;
        }
    }

    zzjj(zzjy zzjyVar, zzaw zzawVar, String str, com.google.android.gms.internal.measurement.zzcf zzcfVar) {
        this.zzd = zzjyVar;
        this.zza = zzawVar;
        this.zzb = str;
        this.zzc = zzcfVar;
    }
}
