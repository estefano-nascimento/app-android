package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
final class zzaew extends zzaey {
    final /* synthetic */ zzaff zza;
    private int zzb = 0;
    private final int zzc;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzafa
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

    zzaew(zzaff zzaffVar) {
        this.zza = zzaffVar;
        this.zzc = zzaffVar.zzd();
    }
}
