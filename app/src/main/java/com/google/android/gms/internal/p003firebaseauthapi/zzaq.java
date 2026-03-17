package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzaq implements Map, Serializable {

    @CheckForNull
    private transient zzar zza;

    @CheckForNull
    private transient zzar zzb;

    @CheckForNull
    private transient zzak zzc;

    /* JADX WARN: Multi-variable type inference failed */
    public static zzaq zzc(Iterable iterable) {
        zzap zzapVar = new zzap(iterable instanceof Collection ? iterable.size() : 4);
        zzapVar.zza(iterable);
        zzao zzaoVar = zzapVar.zzc;
        if (zzaoVar != null) {
            throw zzaoVar.zza();
        }
        zzax zzaxVarZzg = zzax.zzg(zzapVar.zzb, zzapVar.zza, zzapVar);
        zzao zzaoVar2 = zzapVar.zzc;
        if (zzaoVar2 == null) {
            return zzaxVarZzg;
        }
        throw zzaoVar2.zza();
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract Object get(@CheckForNull Object obj);

    @Override // java.util.Map
    @CheckForNull
    public final Object getOrDefault(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzay.zza(entrySet());
    }

    @Override // java.util.Map
    public final /* synthetic */ Set keySet() {
        zzar zzarVar = this.zzb;
        if (zzarVar != null) {
            return zzarVar;
        }
        zzar zzarVarZze = zze();
        this.zzb = zzarVarZze;
        return zzarVarZze;
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException("size cannot be negative but was: " + size);
        }
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    abstract zzak zza();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzak values() {
        zzak zzakVar = this.zzc;
        if (zzakVar != null) {
            return zzakVar;
        }
        zzak zzakVarZza = zza();
        this.zzc = zzakVarZza;
        return zzakVarZza;
    }

    abstract zzar zzd();

    abstract zzar zze();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final zzar entrySet() {
        zzar zzarVar = this.zza;
        if (zzarVar != null) {
            return zzarVar;
        }
        zzar zzarVarZzd = zzd();
        this.zza = zzarVarZzd;
        return zzarVarZzd;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    zzaq() {
    }
}
