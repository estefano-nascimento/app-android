package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkp {
    private static final zzkp zza = new zzkp();
    private static final zzko zzb = new zzko(null);
    private final AtomicReference zzc = new AtomicReference();

    public final zznz zzb() {
        zznz zznzVar = (zznz) this.zzc.get();
        return zznzVar == null ? zzb : zznzVar;
    }

    public static zzkp zza() {
        return zza;
    }
}
