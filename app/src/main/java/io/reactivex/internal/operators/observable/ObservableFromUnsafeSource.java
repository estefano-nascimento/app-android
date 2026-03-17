package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableFromUnsafeSource<T> extends Observable<T> {
    final ObservableSource<T> IsEnabledMessageCompanion;

    public ObservableFromUnsafeSource(ObservableSource<T> observableSource) {
        this.IsEnabledMessageCompanion = observableSource;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.IsEnabledMessageCompanion.subscribe(observer);
    }
}
