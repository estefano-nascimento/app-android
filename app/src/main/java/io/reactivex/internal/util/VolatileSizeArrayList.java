package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class VolatileSizeArrayList<T> extends AtomicInteger implements List<T>, RandomAccess {
    final ArrayList<T> ColorUtils = new ArrayList<>();

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return get();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return get() == 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.ColorUtils.contains(obj);
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return this.ColorUtils.iterator();
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return this.ColorUtils.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public final <E> E[] toArray(E[] eArr) {
        return (E[]) this.ColorUtils.toArray(eArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t) {
        boolean zAdd = this.ColorUtils.add(t);
        lazySet(this.ColorUtils.size());
        return zAdd;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        boolean zRemove = this.ColorUtils.remove(obj);
        lazySet(this.ColorUtils.size());
        return zRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        return this.ColorUtils.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        boolean zAddAll = this.ColorUtils.addAll(collection);
        lazySet(this.ColorUtils.size());
        return zAddAll;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends T> collection) {
        boolean zAddAll = this.ColorUtils.addAll(i, collection);
        lazySet(this.ColorUtils.size());
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        boolean zRemoveAll = this.ColorUtils.removeAll(collection);
        lazySet(this.ColorUtils.size());
        return zRemoveAll;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        boolean zRetainAll = this.ColorUtils.retainAll(collection);
        lazySet(this.ColorUtils.size());
        return zRetainAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.ColorUtils.clear();
        lazySet(0);
    }

    @Override // java.util.List
    public final T get(int i) {
        return this.ColorUtils.get(i);
    }

    @Override // java.util.List
    public final T set(int i, T t) {
        return this.ColorUtils.set(i, t);
    }

    @Override // java.util.List
    public final void add(int i, T t) {
        this.ColorUtils.add(i, t);
        lazySet(this.ColorUtils.size());
    }

    @Override // java.util.List
    public final T remove(int i) {
        T tRemove = this.ColorUtils.remove(i);
        lazySet(this.ColorUtils.size());
        return tRemove;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.ColorUtils.indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return this.ColorUtils.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return this.ColorUtils.listIterator();
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i) {
        return this.ColorUtils.listIterator(i);
    }

    @Override // java.util.List
    public final List<T> subList(int i, int i2) {
        return this.ColorUtils.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof VolatileSizeArrayList) {
            return this.ColorUtils.equals(((VolatileSizeArrayList) obj).ColorUtils);
        }
        return this.ColorUtils.equals(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }

    @Override // java.util.concurrent.atomic.AtomicInteger
    public final String toString() {
        return this.ColorUtils.toString();
    }
}
