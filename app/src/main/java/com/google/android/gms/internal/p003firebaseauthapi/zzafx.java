package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzafx {
    static final zzafx zza = new zzafx(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private final Map zzd;

    zzafx() {
        this.zzd = new HashMap();
    }

    public final zzagi zzb(zzahp zzahpVar, int i) {
        return (zzagi) this.zzd.get(new zzafw(zzahpVar, i));
    }

    zzafx(boolean z) {
        this.zzd = Collections.emptyMap();
    }

    public static zzafx zza() {
        return zza;
    }
}
