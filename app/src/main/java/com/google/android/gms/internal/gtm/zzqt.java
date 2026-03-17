package com.google.android.gms.internal.gtm;

import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
final class zzqt implements Iterator<zzqw<?>> {
    final /* synthetic */ Iterator zza;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ zzqw<?> next() {
        return new zzrh((String) this.zza.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zza.remove();
    }

    zzqt(zzqw zzqwVar, Iterator it) {
        this.zza = it;
    }
}
