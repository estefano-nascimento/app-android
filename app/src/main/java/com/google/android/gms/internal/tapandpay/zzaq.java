package com.google.android.gms.internal.tapandpay;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzaq<E> extends zzan<E> implements List<E>, RandomAccess {
    private static final zzay<Object> zza = new zzao(zzau.zza, 0);

    zzaq() {
    }

    public static <E> zzaq<E> zzg(E e) {
        Object[] objArr = {e};
        zzat.zza(objArr, 1);
        return zzi(objArr, 1);
    }

    public static <E> zzaq<E> zzh(E[] eArr) {
        if (eArr.length == 0) {
            return (zzaq<E>) zzau.zza;
        }
        Object[] objArr = (Object[]) eArr.clone();
        int length = objArr.length;
        zzat.zza(objArr, length);
        return zzi(objArr, length);
    }

    static <E> zzaq<E> zzi(Object[] objArr, int i) {
        return i == 0 ? (zzaq<E>) zzau.zza : new zzau(objArr, i);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(@NullableDecl Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(@NullableDecl Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            int size = size();
            if (size != list.size()) {
                return false;
            }
            if (list instanceof RandomAccess) {
                for (int i = 0; i < size; i++) {
                    if (!zzai.zza(get(i), list.get(i))) {
                        return false;
                    }
                }
            } else {
                Iterator<E> it = iterator();
                Iterator<E> it2 = list.iterator();
                while (it.hasNext()) {
                    if (!it2.hasNext() || !zzai.zza(it.next(), it2.next())) {
                        return false;
                    }
                }
                if (it2.hasNext()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (iHashCode * 31) + get(i).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    public final int indexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan
    /* JADX INFO: renamed from: zza */
    public final zzax<E> iterator() {
        return listIterator(0);
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan
    int zze(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = get(i2);
        }
        return size;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public zzaq<E> subList(int i, int i2) {
        zzaj.zzc(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? (zzaq<E>) zzau.zza : new zzap(this, i, i3);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public final zzay<E> listIterator(int i) {
        zzaj.zzb(i, size(), FirebaseAnalytics.Param.INDEX);
        return isEmpty() ? (zzay<E>) zza : new zzao(this, i);
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }
}
