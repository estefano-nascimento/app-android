package com.google.android.gms.internal.gtm;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes9.dex */
final class zzbp implements Callable<Void> {
    final /* synthetic */ zzbq zza;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Void call() throws Exception {
        this.zza.zza.zzac();
        return null;
    }

    zzbp(zzbq zzbqVar) {
        this.zza = zzbqVar;
    }
}
