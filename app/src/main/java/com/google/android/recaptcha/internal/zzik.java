package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class zzik {
    public static final int zza(int i, Object obj, Object obj2) {
        zzij zzijVar = (zzij) obj;
        if (zzijVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzijVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final boolean zzb(Object obj) {
        return !((zzij) obj).zze();
    }

    public static final Object zzc(Object obj, Object obj2) {
        zzij zzijVarZzb = (zzij) obj;
        zzij zzijVar = (zzij) obj2;
        if (!zzijVar.isEmpty()) {
            if (!zzijVarZzb.zze()) {
                zzijVarZzb = zzijVarZzb.zzb();
            }
            zzijVarZzb.zzd(zzijVar);
        }
        return zzijVarZzb;
    }

    zzik() {
    }
}
