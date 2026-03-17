package com.tencent.could.component.common.ai.utils;

/* JADX INFO: loaded from: classes10.dex */
public class TwoTuple<T, V> {
    public T first;
    public V second;

    public TwoTuple(T t, V v) {
        this.first = t;
        this.second = v;
    }

    public V getSecond() {
        return this.second;
    }

    public T getFirst() {
        return this.first;
    }
}
