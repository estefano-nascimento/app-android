package com.google.android.gms.internal.gtm;

import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
final class zzjg implements Runnable {
    final /* synthetic */ zzgx zza;
    final /* synthetic */ zzji zzb;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzb.zza.isEmpty()) {
            zzhl.zza("TagManagerBackend emit called without loaded container.");
            return;
        }
        Iterator it = this.zzb.zza.values().iterator();
        while (it.hasNext()) {
            ((zzgq) it.next()).zzt(this.zza);
        }
    }

    zzjg(zzji zzjiVar, zzgx zzgxVar) {
        this.zzb = zzjiVar;
        this.zza = zzgxVar;
    }
}
