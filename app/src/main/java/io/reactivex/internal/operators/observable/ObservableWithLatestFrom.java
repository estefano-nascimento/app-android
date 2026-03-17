package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableWithLatestFrom<T, U, R> extends AbstractObservableWithUpstream<T, R> {
    final ObservableSource<? extends U> ColorUtilsCompanion;
    final BiFunction<? super T, ? super U, ? extends R> IsEnabledMessage;

    public ObservableWithLatestFrom(ObservableSource<T> observableSource, BiFunction<? super T, ? super U, ? extends R> biFunction, ObservableSource<? extends U> observableSource2) {
        super(observableSource);
        this.IsEnabledMessage = biFunction;
        this.ColorUtilsCompanion = observableSource2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(serializedObserver, this.IsEnabledMessage);
        serializedObserver.onSubscribe(withLatestFromObserver);
        this.ColorUtilsCompanion.subscribe(new WithLatestFromOtherObserver(withLatestFromObserver));
        this.FlutterError.subscribe(withLatestFromObserver);
    }

    static final class WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements Observer<T>, Disposable {
        final Observer<? super R> FlutterError;
        final BiFunction<? super T, ? super U, ? extends R> IsEnabledMessage;
        final AtomicReference<Disposable> ColorUtilsCompanion = new AtomicReference<>();
        final AtomicReference<Disposable> IsEnabledMessageCompanion = new AtomicReference<>();

        WithLatestFromObserver(Observer<? super R> observer, BiFunction<? super T, ? super U, ? extends R> biFunction) {
            this.FlutterError = observer;
            this.IsEnabledMessage = biFunction;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            U u = get();
            if (u != null) {
                try {
                    this.FlutterError.onNext(ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(t, u), "The combiner returned a null value"));
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    dispose();
                    this.FlutterError.onError(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
            this.FlutterError.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.ColorUtilsCompanion.get());
        }
    }

    final class WithLatestFromOtherObserver implements Observer<U> {
        private final WithLatestFromObserver<T, U, R> FlutterError;

        @Override // io.reactivex.Observer
        public final void onComplete() {
        }

        WithLatestFromOtherObserver(WithLatestFromObserver<T, U, R> withLatestFromObserver) {
            this.FlutterError = withLatestFromObserver;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.FlutterError.IsEnabledMessageCompanion, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(U u) {
            this.FlutterError.lazySet(u);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            WithLatestFromObserver<T, U, R> withLatestFromObserver = this.FlutterError;
            DisposableHelper.IsEnabledMessage(withLatestFromObserver.ColorUtilsCompanion);
            withLatestFromObserver.FlutterError.onError(th);
        }
    }
}
