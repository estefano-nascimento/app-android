package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqj {
    private final Map<String, zzqs> zza;
    private final zzqs zzb;

    /* synthetic */ zzqj(Map map, zzqs zzqsVar, zzqi zzqiVar) {
        this.zza = Collections.unmodifiableMap(map);
        this.zzb = zzqsVar;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 32 + String.valueOf(strValueOf2).length());
        sb.append("Properties: ");
        sb.append(strValueOf);
        sb.append(" pushAfterEvaluate: ");
        sb.append(strValueOf2);
        return sb.toString();
    }

    public final Map<String, zzqs> zza() {
        return this.zza;
    }
}
