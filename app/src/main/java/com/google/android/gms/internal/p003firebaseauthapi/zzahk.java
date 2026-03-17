package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzahk {
    public static final int zza(int i, Object obj, Object obj2) {
        zzahj zzahjVar = (zzahj) obj;
        if (zzahjVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzahjVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final boolean zzb(Object obj) {
        return !((zzahj) obj).zze();
    }

    public static final Object zzc(Object obj, Object obj2) {
        zzahj zzahjVarZzb = (zzahj) obj;
        zzahj zzahjVar = (zzahj) obj2;
        if (!zzahjVar.isEmpty()) {
            if (!zzahjVarZzb.zze()) {
                zzahjVarZzb = zzahjVarZzb.zzb();
            }
            zzahjVarZzb.zzd(zzahjVar);
        }
        return zzahjVarZzb;
    }

    zzahk() {
    }
}
