package com.google.android.gms.internal.gtm;

import java.lang.Thread;

/* JADX INFO: loaded from: classes9.dex */
final class zzbu implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ zzbv zza;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        zzfb zzfbVarZzn = this.zza.zzn();
        if (zzfbVarZzn != null) {
            zzfbVarZzn.zzK("Job execution failed", th);
        }
    }

    zzbu(zzbv zzbvVar) {
        this.zza = zzbvVar;
    }
}
