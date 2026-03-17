package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes9.dex */
final class zzas extends zzan {
    static final zzan zza = new zzas(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    zzas(Object[] objArr, int i) {
        this.zzb = objArr;
        this.zzc = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzy.zza(i, this.zzc, FirebaseAnalytics.Param.INDEX);
        Object obj = this.zzb[i];
        obj.getClass();
        return obj;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzan, com.google.android.gms.internal.p003firebaseauthapi.zzak
    final int zza(Object[] objArr, int i) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzak
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzak
    final Object[] zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzak
    final int zzb() {
        return this.zzc;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }
}
