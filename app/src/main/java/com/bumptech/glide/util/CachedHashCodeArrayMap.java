package com.bumptech.glide.util;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes4.dex */
public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {
    private int ColorUtilsCompanion;

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final void clear() {
        this.ColorUtilsCompanion = 0;
        super.clear();
    }

    @Override // androidx.collection.SimpleArrayMap
    public final V setValueAt(int i, V v) {
        this.ColorUtilsCompanion = 0;
        return (V) super.setValueAt(i, v);
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final V put(K k, V v) {
        this.ColorUtilsCompanion = 0;
        return (V) super.put(k, v);
    }

    @Override // androidx.collection.SimpleArrayMap
    public final void putAll(SimpleArrayMap<? extends K, ? extends V> simpleArrayMap) {
        this.ColorUtilsCompanion = 0;
        super.putAll(simpleArrayMap);
    }

    @Override // androidx.collection.SimpleArrayMap
    public final V removeAt(int i) {
        this.ColorUtilsCompanion = 0;
        return (V) super.removeAt(i);
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final int hashCode() {
        if (this.ColorUtilsCompanion == 0) {
            this.ColorUtilsCompanion = super.hashCode();
        }
        return this.ColorUtilsCompanion;
    }
}
