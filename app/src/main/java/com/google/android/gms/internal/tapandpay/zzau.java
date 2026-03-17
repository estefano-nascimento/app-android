package com.google.android.gms.internal.tapandpay;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes9.dex */
final class zzau<E> extends zzaq<E> {
    static final zzaq<Object> zza = new zzau(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    zzau(Object[] objArr, int i) {
        this.zzb = objArr;
        this.zzc = i;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzaj.zza(i, this.zzc, FirebaseAnalytics.Param.INDEX);
        return (E) this.zzb[i];
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzaq, com.google.android.gms.internal.tapandpay.zzan
    final int zze(Object[] objArr, int i) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan
    final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan
    final Object[] zzb() {
        return this.zzb;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }
}
