package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqm {
    private final List<zzqj> zza;
    private final List<zzqj> zzb;
    private final List<zzqj> zzc;
    private final List<zzqj> zzd;

    /* synthetic */ zzqm(List list, List list2, List list3, List list4, zzql zzqlVar) {
        this.zza = Collections.unmodifiableList(list);
        this.zzb = Collections.unmodifiableList(list2);
        this.zzc = Collections.unmodifiableList(list3);
        this.zzd = Collections.unmodifiableList(list4);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        String strValueOf3 = String.valueOf(this.zzc);
        String strValueOf4 = String.valueOf(this.zzd);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 71 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length());
        sb.append("Positive predicates: ");
        sb.append(strValueOf);
        sb.append("  Negative predicates: ");
        sb.append(strValueOf2);
        sb.append("  Add tags: ");
        sb.append(strValueOf3);
        sb.append("  Remove tags: ");
        sb.append(strValueOf4);
        return sb.toString();
    }

    public final List<zzqj> zzd() {
        return this.zzd;
    }

    public final List<zzqj> zzc() {
        return this.zza;
    }

    public final List<zzqj> zzb() {
        return this.zzb;
    }

    public final List<zzqj> zza() {
        return this.zzc;
    }
}
