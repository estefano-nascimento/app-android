package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqg {
    private final List<zzqm> zza;
    private final Map<String, zzqj> zzb;
    private final String zzc;

    public zzqg(List<zzqm> list, Map<String, zzqj> map, String str, int i) {
        this.zza = Collections.unmodifiableList(list);
        this.zzb = Collections.unmodifiableMap(map);
        this.zzc = str;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length());
        sb.append("Rules: ");
        sb.append(strValueOf);
        sb.append("\n  Macros: ");
        sb.append(strValueOf2);
        return sb.toString();
    }

    public final zzqj zza(String str) {
        return this.zzb.get(str);
    }

    public final List<zzqm> zzc() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzc;
    }
}
