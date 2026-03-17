package com.google.android.recaptcha.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public final class zzar {
    public static final zzar zza = new zzar();

    public static final zzlx zza(zzm zzmVar, zzm zzmVar2) {
        zzlw zzlwVarZzf = zzlx.zzf();
        zzlwVarZzf.zzp(zzkr.zzb(zzmVar.zzb()));
        zzlwVarZzf.zzq(zzkp.zzb(zzmVar.zza(TimeUnit.NANOSECONDS)));
        zzlwVarZzf.zzd(zzkr.zzb(zzmVar2.zzb()));
        zzlwVarZzf.zze(zzkp.zzb(zzmVar2.zza(TimeUnit.NANOSECONDS)));
        return (zzlx) zzlwVarZzf.zzj();
    }

    private zzar() {
    }
}
