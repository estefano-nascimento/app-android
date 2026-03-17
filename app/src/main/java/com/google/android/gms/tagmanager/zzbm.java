package com.google.android.gms.tagmanager;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.AppMeasurement;

/* JADX INFO: loaded from: classes5.dex */
final class zzbm implements AppMeasurement.OnEventListener {
    final /* synthetic */ zzcj zza;

    @Override // com.google.android.gms.measurement.AppMeasurement.OnEventListener, com.google.android.gms.measurement.internal.zzhf
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        try {
            this.zza.zze(str, str2, bundle, j);
        } catch (RemoteException e) {
            throw new IllegalStateException(e);
        }
    }

    zzbm(zzbn zzbnVar, zzcj zzcjVar) {
        this.zza = zzcjVar;
    }
}
