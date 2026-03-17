package com.google.android.recaptcha.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
final class zziy {
    public static final /* synthetic */ int zza = 0;
    private static final zziy zzb = new zziy();
    private final ConcurrentMap zzd = new ConcurrentHashMap();
    private final zzjd zzc = new zzih();

    private zziy() {
    }

    public final zzjc zzb(Class cls) {
        zzhn.zzc(cls, "messageType");
        zzjc zzjcVarZza = (zzjc) this.zzd.get(cls);
        if (zzjcVarZza == null) {
            zzjcVarZza = this.zzc.zza(cls);
            zzhn.zzc(cls, "messageType");
            zzhn.zzc(zzjcVarZza, "schema");
            zzjc zzjcVar = (zzjc) this.zzd.putIfAbsent(cls, zzjcVarZza);
            if (zzjcVar != null) {
                return zzjcVar;
            }
        }
        return zzjcVarZza;
    }

    public static zziy zza() {
        return zzb;
    }
}
