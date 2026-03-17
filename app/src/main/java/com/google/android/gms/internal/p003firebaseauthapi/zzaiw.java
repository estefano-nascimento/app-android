package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
final class zzaiw implements Iterator {
    final Iterator zza;
    final /* synthetic */ zzaix zzb;

    zzaiw(zzaix zzaixVar) {
        this.zzb = zzaixVar;
        this.zza = zzaixVar.zza.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
