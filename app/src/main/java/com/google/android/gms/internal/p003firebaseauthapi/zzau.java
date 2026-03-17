package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes9.dex */
final class zzau extends zzar {
    private final transient zzaq zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    zzau(zzaq zzaqVar, Object[] objArr, int i, int i2) {
        this.zza = zzaqVar;
        this.zzb = objArr;
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzak, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.zza.get(key));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzar, com.google.android.gms.internal.p003firebaseauthapi.zzak, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzf().listIterator(0);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzak
    final int zza(Object[] objArr, int i) {
        return zzf().zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzar, com.google.android.gms.internal.p003firebaseauthapi.zzak
    /* JADX INFO: renamed from: zzd */
    public final zzaz iterator() {
        return zzf().listIterator(0);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzar
    final zzan zzg() {
        return new zzat(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }
}
