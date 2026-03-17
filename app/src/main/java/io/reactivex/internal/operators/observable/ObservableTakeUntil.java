package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableTakeUntil<T, U> extends AbstractObservableWithUpstream<T, T> {
    final ObservableSource<? extends U> IsEnabledMessageCompanion;

    public ObservableTakeUntil(ObservableSource<T> observableSource, ObservableSource<? extends U> observableSource2) {
        super(observableSource);
        this.IsEnabledMessageCompanion = observableSource2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(observer);
        observer.onSubscribe(takeUntilMainObserver);
        this.IsEnabledMessageCompanion.subscribe(takeUntilMainObserver.FlutterError);
        this.FlutterError.subscribe(takeUntilMainObserver);
    }

    static final class TakeUntilMainObserver<T, U> extends AtomicInteger implements Observer<T>, Disposable {
        final Observer<? super T> ColorUtilsCompanion;
        final AtomicReference<Disposable> IsEnabledMessage = new AtomicReference<>();
        final TakeUntilMainObserver<T, U>.OtherObserver FlutterError = new OtherObserver();
        final AtomicThrowable IsEnabledMessageCompanion = new AtomicThrowable();

        TakeUntilMainObserver(Observer<? super T> observer) {
            this.ColorUtilsCompanion = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessage);
            DisposableHelper.IsEnabledMessage(this.FlutterError);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.IsEnabledMessage.get());
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessage, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            HalfSerializer.ColorUtilsCompanion(this.ColorUtilsCompanion, t, this, this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            HalfSerializer.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th, this, this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            HalfSerializer.ColorUtilsCompanion(this.ColorUtilsCompanion, this, this.IsEnabledMessageCompanion);
        }

        final class OtherObserver extends AtomicReference<Disposable> implements Observer<U> {
            OtherObserver() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.Observer
            public final void onNext(U u) {
                DisposableHelper.IsEnabledMessage(this);
                TakeUntilMainObserver takeUntilMainObserver = TakeUntilMainObserver.this;
                DisposableHelper.IsEnabledMessage(takeUntilMainObserver.IsEnabledMessage);
                HalfSerializer.ColorUtilsCompanion(takeUntilMainObserver.ColorUtilsCompanion, takeUntilMainObserver, takeUntilMainObserver.IsEnabledMessageCompanion);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                TakeUntilMainObserver takeUntilMainObserver = TakeUntilMainObserver.this;
                DisposableHelper.IsEnabledMessage(takeUntilMainObserver.IsEnabledMessage);
                HalfSerializer.IsEnabledMessageCompanion(takeUntilMainObserver.ColorUtilsCompanion, th, takeUntilMainObserver, takeUntilMainObserver.IsEnabledMessageCompanion);
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                TakeUntilMainObserver takeUntilMainObserver = TakeUntilMainObserver.this;
                DisposableHelper.IsEnabledMessage(takeUntilMainObserver.IsEnabledMessage);
                HalfSerializer.ColorUtilsCompanion(takeUntilMainObserver.ColorUtilsCompanion, takeUntilMainObserver, takeUntilMainObserver.IsEnabledMessageCompanion);
            }
        }
    }
}
