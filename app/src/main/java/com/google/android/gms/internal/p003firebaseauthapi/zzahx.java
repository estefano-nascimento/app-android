package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes9.dex */
final class zzahx {
    private static final zzahx zza = new zzahx();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzaic zzb = new zzahh();

    private zzahx() {
    }

    public final zzaib zzb(Class cls) {
        zzagq.zzc(cls, "messageType");
        zzaib zzaibVarZza = (zzaib) this.zzc.get(cls);
        if (zzaibVarZza == null) {
            zzaibVarZza = this.zzb.zza(cls);
            zzagq.zzc(cls, "messageType");
            zzagq.zzc(zzaibVarZza, "schema");
            zzaib zzaibVar = (zzaib) this.zzc.putIfAbsent(cls, zzaibVarZza);
            if (zzaibVar != null) {
                return zzaibVar;
            }
        }
        return zzaibVarZza;
    }

    public static zzahx zza() {
        return zza;
    }
}
