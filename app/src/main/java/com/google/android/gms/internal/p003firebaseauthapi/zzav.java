package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes9.dex */
final class zzav extends zzar {
    private final transient zzaq zza;
    private final transient zzan zzb;

    zzav(zzaq zzaqVar, zzan zzanVar) {
        this.zza = zzaqVar;
        this.zzb = zzanVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzak, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzar, com.google.android.gms.internal.p003firebaseauthapi.zzak, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzak
    final int zza(Object[] objArr, int i) {
        return this.zzb.zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzar, com.google.android.gms.internal.p003firebaseauthapi.zzak
    /* JADX INFO: renamed from: zzd */
    public final zzaz iterator() {
        return this.zzb.listIterator(0);
    }
}
