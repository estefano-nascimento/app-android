package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqz extends zzqw<zzjt> {
    private static final Map<String, zzjt> zzb;
    private final zzjt zzc;

    static {
        HashMap map = new HashMap();
        map.put("hasOwnProperty", zzlu.zza);
        zzb = Collections.unmodifiableMap(map);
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
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 60);
        sb.append("Native Method ");
        sb.append(str);
        sb.append(" is not defined for type InstructionReference.");
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final Iterator<zzqw<?>> zze() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final boolean zzg(String str) {
        return zzb.containsKey(str);
    }

    public final zzjt zzi() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final /* bridge */ /* synthetic */ zzjt zzc() {
        return this.zzc;
    }

    public zzqz(zzjt zzjtVar) {
        this.zzc = zzjtVar;
    }
}
