package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
final class zzgo implements Runnable, zzpi {
    final /* synthetic */ zzgq zza;

    @Override // java.lang.Runnable
    public final void run() {
        Preconditions.checkState(this.zza.zzm == 2);
        if (zzhs.zza().zze(this.zza.zzb)) {
            return;
        }
        String str = this.zza.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 24);
        sb.append("Refreshing container ");
        sb.append(str);
        sb.append("...");
        zzhl.zzd(sb.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        this.zza.zzf.zzc(this.zza.zzb, this.zza.zzd, this.zza.zzc, arrayList, this, this.zza.zzk);
    }

    @Override // com.google.android.gms.internal.gtm.zzpi
    public final void zza(zzps zzpsVar) {
        if (zzpsVar.getStatus() != Status.RESULT_SUCCESS) {
            zzgq zzgqVar = this.zza;
            zzgq.zzr(zzgqVar, zzgqVar.zzk.zzc());
            return;
        }
        String str = this.zza.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 47);
        sb.append("Refreshed container ");
        sb.append(str);
        sb.append(". Reinitializing runtime...");
        zzhl.zzd(sb.toString());
        this.zza.zzg.execute(new zzgp(this.zza, zzpsVar));
    }
}
