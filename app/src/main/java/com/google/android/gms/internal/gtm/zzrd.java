package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzrd extends zzqw<List<zzqw<?>>> {
    private static final Map<String, zzjt> zzb;
    private final ArrayList<zzqw<?>> zzc;

    static {
        HashMap map = new HashMap();
        map.put("concat", new zzjw());
        map.put("every", new zzjx());
        map.put("filter", new zzjy());
        map.put("forEach", new zzjz());
        map.put("indexOf", new zzka());
        map.put("hasOwnProperty", zzlu.zza);
        map.put("join", new zzkb());
        map.put("lastIndexOf", new zzkc());
        map.put("map", new zzkd());
        map.put("pop", new zzke());
        map.put("push", new zzkf());
        map.put("reduce", new zzkg());
        map.put("reduceRight", new zzkh());
        map.put("reverse", new zzki());
        map.put("shift", new zzkj());
        map.put("slice", new zzkk());
        map.put("some", new zzkl());
        map.put("sort", new zzkp());
        map.put("splice", new zzkq());
        map.put("toString", new zzmw());
        map.put("unshift", new zzkr());
        zzb = Collections.unmodifiableMap(map);
    }

    public zzrd(List<zzqw<?>> list) {
        Preconditions.checkNotNull(list);
        this.zzc = new ArrayList<>(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzrd) {
            ArrayList<zzqw<?>> arrayList = ((zzrd) obj).zzc;
            if (this.zzc.size() == arrayList.size()) {
                boolean zEquals = true;
                for (int i = 0; i < this.zzc.size(); i++) {
                    zEquals = this.zzc.get(i) == null ? arrayList.get(i) == null : this.zzc.get(i).equals(arrayList.get(i));
                    if (!zEquals) {
                        break;
                    }
                }
                return zEquals;
            }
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
        return new zzrc(this, new zzrb(this), super.zzd());
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final boolean zzg(String str) {
        return zzb.containsKey(str);
    }

    public final zzqw<?> zzi(int i) {
        if (i < 0 || i >= this.zzc.size()) {
            return zzra.zze;
        }
        zzqw<?> zzqwVar = this.zzc.get(i);
        return zzqwVar == null ? zzra.zze : zzqwVar;
    }

    public final void zzm(int i) {
        Preconditions.checkArgument(i >= 0, "Invalid array length");
        if (this.zzc.size() == i) {
            return;
        }
        if (this.zzc.size() >= i) {
            ArrayList<zzqw<?>> arrayList = this.zzc;
            arrayList.subList(i, arrayList.size()).clear();
            return;
        }
        this.zzc.ensureCapacity(i);
        for (int size = this.zzc.size(); size < i; size++) {
            this.zzc.add(null);
        }
    }

    public final boolean zzn(int i) {
        return i >= 0 && i < this.zzc.size() && this.zzc.get(i) != null;
    }

    public final void zzl(int i, zzqw<?> zzqwVar) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i >= this.zzc.size()) {
            zzm(i + 1);
        }
        this.zzc.set(i, zzqwVar);
    }

    public final List<zzqw<?>> zzk() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final /* bridge */ /* synthetic */ List<zzqw<?>> zzc() {
        return this.zzc;
    }
}
