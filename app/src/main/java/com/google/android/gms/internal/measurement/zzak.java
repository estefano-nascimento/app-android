package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
final class zzak implements Iterator {
    final /* synthetic */ Iterator zza;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return new zzat((String) this.zza.next());
    }

    zzak(Iterator it) {
        this.zza = it;
    }
}
