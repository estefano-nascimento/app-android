package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
final class zzjv implements Runnable {
    final /* synthetic */ zzjx zza;

    @Override // java.lang.Runnable
    public final void run() {
        zzjy zzjyVar = this.zza.zza;
        Context contextZzaw = zzjyVar.zzt.zzaw();
        this.zza.zza.zzt.zzay();
        zzjy.zzo(zzjyVar, new ComponentName(contextZzaw, "com.google.android.gms.measurement.AppMeasurementService"));
    }

    zzjv(zzjx zzjxVar) {
        this.zza = zzjxVar;
    }
}
