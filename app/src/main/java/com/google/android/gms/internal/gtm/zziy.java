package com.google.android.gms.internal.gtm;

import android.net.Uri;

/* JADX INFO: loaded from: classes9.dex */
final class zziy implements Runnable {
    final /* synthetic */ Uri zza;
    final /* synthetic */ zzje zzb;

    @Override // java.lang.Runnable
    public final void run() {
        String strValueOf = String.valueOf(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 25);
        sb.append("Preview requested to uri ");
        sb.append(strValueOf);
        zzhl.zzd(sb.toString());
        synchronized (this.zzb.zzl) {
            if (this.zzb.zzo == 2) {
                zzhl.zzd("Still initializing. Defer preview container loading.");
                this.zzb.zzp.add(this);
                return;
            }
            String str = (String) this.zzb.zzp(null).first;
            if (str == null) {
                zzhl.zze("Preview failed (no container found)");
                return;
            }
            if (!this.zzb.zzj.zzf(str, this.zza)) {
                String strValueOf2 = String.valueOf(this.zza);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 73);
                sb2.append("Cannot preview the app with the uri: ");
                sb2.append(strValueOf2);
                sb2.append(". Launching current version instead.");
                zzhl.zze(sb2.toString());
                return;
            }
            if (!this.zzb.zzq) {
                String strValueOf3 = String.valueOf(this.zza);
                StringBuilder sb3 = new StringBuilder(String.valueOf(strValueOf3).length() + 84);
                sb3.append("Deferring container loading for preview uri: ");
                sb3.append(strValueOf3);
                sb3.append("(Tag Manager has not been initialized).");
                zzhl.zzd(sb3.toString());
                return;
            }
            String strValueOf4 = String.valueOf(this.zza);
            StringBuilder sb4 = new StringBuilder(String.valueOf(strValueOf4).length() + 36);
            sb4.append("Starting to load preview container: ");
            sb4.append(strValueOf4);
            zzhl.zzc(sb4.toString());
            if (!this.zzb.zzg.zze()) {
                zzhl.zze("Failed to reset TagManager service for preview");
                return;
            }
            this.zzb.zzq = false;
            this.zzb.zzo = 1;
            this.zzb.zzm(null);
        }
    }

    zziy(zzje zzjeVar, Uri uri) {
        this.zzb = zzjeVar;
        this.zza = uri;
    }
}
