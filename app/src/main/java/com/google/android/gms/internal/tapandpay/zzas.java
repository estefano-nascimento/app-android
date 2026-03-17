package com.google.android.gms.internal.tapandpay;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
final class zzas extends zzax {
    boolean zza;
    final /* synthetic */ Object zzb;

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zza) {
            throw new NoSuchElementException();
        }
        this.zza = true;
        return this.zzb;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.zza;
    }

    zzas(Object obj) {
        this.zzb = obj;
    }
}
