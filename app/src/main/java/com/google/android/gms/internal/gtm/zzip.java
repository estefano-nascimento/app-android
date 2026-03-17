package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes9.dex */
final class zzip implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ Bundle zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ zziq zzf;
    private boolean zzg = false;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzf.zza.zzo == 3) {
            this.zzf.zza.zzg.zzb(this.zza, this.zzb, this.zzc, this.zzd, true);
            return;
        }
        if (this.zzf.zza.zzo == 4) {
            zzhl.zzd(String.format("Container failed to load: skipping  event interceptor by logging event back to Firebase directly: name = %s, origin = %s, params = %s.", this.zza, this.zzc, this.zzb));
            try {
                this.zzf.zza.zze.zzc(this.zzc, this.zza, this.zzb, this.zzd);
                return;
            } catch (RemoteException e) {
                zzgt.zzb("Error logging event on measurement proxy: ", e, this.zzf.zza.zzd);
                return;
            }
        }
        if (this.zzf.zza.zzo != 1 && this.zzf.zza.zzo != 2) {
            int i = this.zzf.zza.zzo;
            StringBuilder sb = new StringBuilder(28);
            sb.append("Unexpected state:");
            sb.append(i);
            zzgt.zzc(sb.toString(), this.zzf.zza.zzd);
            return;
        }
        if (this.zzg) {
            zzgt.zzc("Invalid state - not expecting to see a deferredevent during container loading.", this.zzf.zza.zzd);
            return;
        }
        zzhl.zzd(String.format("Container not loaded yet: deferring event interceptor by enqueuing the event: name = %s, origin = %s, params = %s.", this.zza, this.zze, this.zzb));
        this.zzg = true;
        this.zzf.zza.zzp.add(this);
    }

    zzip(zziq zziqVar, String str, Bundle bundle, String str2, long j, String str3) {
        this.zzf = zziqVar;
        this.zza = str;
        this.zzb = bundle;
        this.zzc = str2;
        this.zzd = j;
        this.zze = str3;
    }
}
