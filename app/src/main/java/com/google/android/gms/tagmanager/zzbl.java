package com.google.android.gms.tagmanager;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.AppMeasurement;

/* JADX INFO: loaded from: classes5.dex */
final class zzbl implements AppMeasurement.EventInterceptor {
    final /* synthetic */ zzcm zza;

    @Override // com.google.android.gms.measurement.AppMeasurement.EventInterceptor, com.google.android.gms.measurement.internal.zzhe
    public final void interceptEvent(String str, String str2, Bundle bundle, long j) {
        try {
            this.zza.zze(str, str2, bundle, j);
        } catch (RemoteException e) {
            throw new IllegalStateException(e);
        }
    }

    zzbl(zzbn zzbnVar, zzcm zzcmVar) {
        this.zza = zzcmVar;
    }
}
