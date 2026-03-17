package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableAutoConnect<T> extends Observable<T> {
    final int ColorUtilsCompanion;
    final Consumer<? super Disposable> FlutterError;
    final AtomicInteger IsEnabledMessage = new AtomicInteger();
    final ConnectableObservable<? extends T> IsEnabledMessageCompanion;

    public ObservableAutoConnect(ConnectableObservable<? extends T> connectableObservable, int i, Consumer<? super Disposable> consumer) {
        this.IsEnabledMessageCompanion = connectableObservable;
        this.ColorUtilsCompanion = i;
        this.FlutterError = consumer;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.IsEnabledMessageCompanion.subscribe((Observer<? super Object>) observer);
        if (this.IsEnabledMessage.incrementAndGet() == this.ColorUtilsCompanion) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.FlutterError);
        }
    }
}
