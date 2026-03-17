package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableSubscribeOn<T> extends AbstractObservableWithUpstream<T, T> {
    final Scheduler ColorUtilsCompanion;

    public ObservableSubscribeOn(ObservableSource<T> observableSource, Scheduler scheduler) {
        super(observableSource);
        this.ColorUtilsCompanion = scheduler;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(observer);
        observer.onSubscribe(subscribeOnObserver);
        DisposableHelper.IsEnabledMessage(subscribeOnObserver, this.ColorUtilsCompanion.scheduleDirect(new SubscribeTask(subscribeOnObserver)));
    }

    static final class SubscribeOnObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
        final Observer<? super T> ColorUtils;
        final AtomicReference<Disposable> ColorUtilsCompanion = new AtomicReference<>();

        SubscribeOnObserver(Observer<? super T> observer) {
            this.ColorUtils = observer;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ColorUtils.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtils.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }

    final class SubscribeTask implements Runnable {
        private final SubscribeOnObserver<T> ColorUtils;

        SubscribeTask(SubscribeOnObserver<T> subscribeOnObserver) {
            this.ColorUtils = subscribeOnObserver;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ObservableSubscribeOn.this.FlutterError.subscribe(this.ColorUtils);
        }
    }
}
