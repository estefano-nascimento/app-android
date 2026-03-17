package com.google.android.gms.internal.tapandpay;

import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes9.dex */
final class zzav<E> extends zzar<E> {
    static final zzav<Object> zza = new zzav<>(new Object[0], 0, null, 0, 0);
    final transient Object[] zzb;
    final transient Object[] zzc;
    private final transient int zzd;
    private final transient int zze;
    private final transient int zzf;

    zzav(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.zzb = objArr;
        this.zzc = objArr2;
        this.zzd = i2;
        this.zze = i;
        this.zzf = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.zzc;
        if (obj == null || objArr == null) {
            return false;
        }
        int iZza = zzam.zza(obj.hashCode());
        while (true) {
            int i = iZza & this.zzd;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iZza = i + 1;
        }
    }

    @Override // com.google.android.gms.internal.tapandpay.zzar, com.google.android.gms.internal.tapandpay.zzan
    /* JADX INFO: renamed from: zza */
    public final zzax<E> iterator() {
        return zzi().listIterator(0);
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan
    final int zze(Object[] objArr, int i) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzf);
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzar
    final boolean zzh() {
        return true;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzar
    final zzaq<E> zzj() {
        return zzaq.zzi(this.zzb, this.zzf);
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan
    final int zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan
    final Object[] zzb() {
        return this.zzb;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzar, com.google.android.gms.internal.tapandpay.zzan, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzi().listIterator(0);
    }

    @Override // com.google.android.gms.internal.tapandpay.zzar, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zze;
    }
}
