package com.google.android.gms.tagmanager;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class zzat implements zzaw {
    final /* synthetic */ DataLayer zza;

    @Override // com.google.android.gms.tagmanager.zzaw
    public final void zza(List<zzau> list) {
        for (zzau zzauVar : list) {
            DataLayer dataLayer = this.zza;
            dataLayer.zzi(dataLayer.zza(zzauVar.zza, zzauVar.zzb));
        }
        this.zza.zzh.countDown();
    }

    zzat(DataLayer dataLayer) {
        this.zza = dataLayer;
    }
}
