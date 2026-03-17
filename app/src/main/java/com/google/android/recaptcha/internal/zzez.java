package com.google.android.recaptcha.internal;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class zzez extends zzfb {
    final /* synthetic */ zzfi zza;
    private int zzb = 0;
    private final int zzc;

    @Override // com.google.android.recaptcha.internal.zzfd
    public final byte zza() {
        int i = this.zzb;
        if (i >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i + 1;
        return this.zza.zzb(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    zzez(zzfi zzfiVar) {
        this.zza = zzfiVar;
        this.zzc = zzfiVar.zzd();
    }
}
