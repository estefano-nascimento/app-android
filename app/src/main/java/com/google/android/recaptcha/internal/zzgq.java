package com.google.android.recaptcha.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class zzgq {
    static final zzgq zza = new zzgq(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private final Map zzd;

    zzgq() {
        this.zzd = new HashMap();
    }

    public final zzhd zza(zzip zzipVar, int i) {
        return (zzhd) this.zzd.get(new zzgp(zzipVar, i));
    }

    zzgq(boolean z) {
        this.zzd = Collections.emptyMap();
    }
}
