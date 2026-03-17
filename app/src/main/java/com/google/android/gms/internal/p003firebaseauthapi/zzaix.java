package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class zzaix extends AbstractList implements RandomAccess, zzagx {
    private final zzagx zza;

    public zzaix(zzagx zzagxVar) {
        this.zza = zzagxVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return ((zzagw) this.zza).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new zzaiw(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new zzaiv(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagx
    public final zzagx zze() {
        return this;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagx
    public final Object zzf(int i) {
        return this.zza.zzf(i);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagx
    public final List zzh() {
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagx
    public final void zzi(zzaff zzaffVar) {
        throw new UnsupportedOperationException();
    }
}
