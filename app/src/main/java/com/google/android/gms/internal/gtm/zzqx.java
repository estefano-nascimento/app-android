package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqx extends zzqw<Boolean> {
    private static final Map<String, zzjt> zzb;
    private final Boolean zzc;

    static {
        HashMap map = new HashMap();
        map.put("hasOwnProperty", zzlu.zza);
        map.put("toString", new zzmw());
        zzb = Collections.unmodifiableMap(map);
    }

    public zzqx(Boolean bool) {
        Preconditions.checkNotNull(bool);
        this.zzc = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzqx) && ((zzqx) obj).zzc == this.zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    /* JADX INFO: renamed from: toString */
    public final String zzc() {
        return this.zzc.toString();
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final zzjt zza(String str) {
        if (zzg(str)) {
            return zzb.get(str);
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 54);
        sb.append("Native Method ");
        sb.append(str);
        sb.append(" is not defined for type BooleanWrapper.");
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final boolean zzg(String str) {
        return zzb.containsKey(str);
    }

    public final Boolean zzi() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final /* bridge */ /* synthetic */ Boolean zzc() {
        return this.zzc;
    }
}
