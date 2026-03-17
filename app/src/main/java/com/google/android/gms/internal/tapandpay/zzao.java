package com.google.android.gms.internal.tapandpay;

/* JADX INFO: loaded from: classes9.dex */
final class zzao<E> extends zzal<E> {
    private final zzaq<E> zza;

    zzao(zzaq<E> zzaqVar, int i) {
        super(zzaqVar.size(), i);
        this.zza = zzaqVar;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzal
    protected final E zza(int i) {
        return this.zza.get(i);
    }
}
