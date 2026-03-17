package com.google.android.recaptcha.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
final class zzec implements Iterator {
    boolean zza = true;
    final /* synthetic */ Iterator zzb;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.zzb.next();
        this.zza = false;
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzdr.zze(!this.zza, "no calls to next() since the last call to remove()");
        this.zzb.remove();
    }

    zzec(zzed zzedVar, Iterator it) {
        this.zzb = it;
    }
}
