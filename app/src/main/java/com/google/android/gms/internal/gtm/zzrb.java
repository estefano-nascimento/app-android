package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
final class zzrb implements Iterator<zzqw<?>> {
    final /* synthetic */ zzrd zza;
    private int zzb = 0;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        for (int i = this.zzb; i < this.zza.zzc.size(); i++) {
            if (this.zza.zzc.get(i) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzqw<?> next() {
        if (this.zzb >= this.zza.zzc.size()) {
            throw new NoSuchElementException();
        }
        for (int i = this.zzb; i < this.zza.zzc.size(); i++) {
            if (this.zza.zzc.get(i) != null) {
                this.zzb = i + 1;
                return new zzqy(Double.valueOf(i));
            }
        }
        throw new NoSuchElementException();
    }

    zzrb(zzrd zzrdVar) {
        this.zza = zzrdVar;
    }
}
