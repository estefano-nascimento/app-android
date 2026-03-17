package com.google.android.gms.internal.gtm;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes9.dex */
final class zzcm implements Callable<String> {
    final /* synthetic */ zzcn zza;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        return this.zza.zzf();
    }

    zzcm(zzcn zzcnVar) {
        this.zza = zzcnVar;
    }
}
