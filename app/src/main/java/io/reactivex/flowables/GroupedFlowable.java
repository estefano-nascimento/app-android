package io.reactivex.flowables;

import io.reactivex.Flowable;

/* JADX INFO: loaded from: classes11.dex */
public abstract class GroupedFlowable<K, T> extends Flowable<T> {
    final K FlutterError;

    public GroupedFlowable(K k) {
        this.FlutterError = k;
    }
}
