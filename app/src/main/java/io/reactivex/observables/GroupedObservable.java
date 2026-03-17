package io.reactivex.observables;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes11.dex */
public abstract class GroupedObservable<K, T> extends Observable<T> {
    final K IsEnabledMessage;

    public GroupedObservable(K k) {
        this.IsEnabledMessage = k;
    }
}
