package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzrh extends zzqw<String> {
    private static final Map<String, zzjt> zzb;
    private final String zzc;

    static {
        HashMap map = new HashMap();
        map.put("charAt", new zzmj());
        map.put("concat", new zzmk());
        map.put("hasOwnProperty", zzlu.zza);
        map.put("indexOf", new zzml());
        map.put("lastIndexOf", new zzmm());
        map.put("match", new zzmn());
        map.put("replace", new zzmo());
        map.put(FirebaseAnalytics.Event.SEARCH, new zzmp());
        map.put("slice", new zzmq());
        map.put("split", new zzmr());
        map.put("substring", new zzms());
        map.put("toLocaleLowerCase", new zzmt());
        map.put("toLocaleUpperCase", new zzmu());
        map.put("toLowerCase", new zzmv());
        map.put("toUpperCase", new zzmx());
        map.put("toString", new zzmw());
        map.put("trim", new zzmy());
        zzb = Collections.unmodifiableMap(map);
    }

    public zzrh(String str) {
        Preconditions.checkNotNull(str);
        this.zzc = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzrh) {
            return this.zzc.equals(((zzrh) obj).zzc);
        }
        return false;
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
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
        sb.append("Native Method ");
        sb.append(str);
        sb.append(" is not defined for type ListWrapper.");
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final Iterator<zzqw<?>> zze() {
        return new zzrg(this);
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final boolean zzg(String str) {
        return zzb.containsKey(str);
    }

    public final zzqw<?> zzi(int i) {
        return (i < 0 || i >= this.zzc.length()) ? zzra.zze : new zzrh(String.valueOf(this.zzc.charAt(i)));
    }

    public final String zzk() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final /* bridge */ /* synthetic */ String zzc() {
        return this.zzc;
    }
}
