package com.google.firebase.auth.internal;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public final class zzca implements Executor {
    private static final zzca zza = new zzca();
    private final Handler zzb = new com.google.android.gms.internal.p003firebaseauthapi.zzg(Looper.getMainLooper());

    private zzca() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zzb.post(runnable);
    }

    public static zzca zza() {
        return zza;
    }
}
