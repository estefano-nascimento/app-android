package io.reactivex.internal.operators.observable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableDebounce<T, U> extends AbstractObservableWithUpstream<T, T> {
    final Function<? super T, ? extends ObservableSource<U>> IsEnabledMessage;

    public ObservableDebounce(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<U>> function) {
        super(observableSource);
        this.IsEnabledMessage = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new DebounceObserver(new SerializedObserver(observer), this.IsEnabledMessage));
    }

    static final class DebounceObserver<T, U> implements Observer<T>, Disposable {
        boolean ColorUtils;
        final Function<? super T, ? extends ObservableSource<U>> ColorUtilsCompanion;
        final AtomicReference<Disposable> FlutterError = new AtomicReference<>();
        final Observer<? super T> IsEnabledMessage;
        volatile long IsEnabledMessageCompanion;
        Disposable WakelockPlusApi;

        DebounceObserver(Observer<? super T> observer, Function<? super T, ? extends ObservableSource<U>> function) {
            this.IsEnabledMessage = observer;
            this.ColorUtilsCompanion = function;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApi, disposable)) {
                this.WakelockPlusApi = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            long j = this.IsEnabledMessageCompanion + 1;
            this.IsEnabledMessageCompanion = j;
            Disposable disposable = this.FlutterError.get();
            if (disposable != null) {
                disposable.dispose();
            }
            try {
                ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The ObservableSource supplied is null");
                DebounceInnerObserver debounceInnerObserver = new DebounceInnerObserver(this, j, t);
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, disposable, debounceInnerObserver)) {
                    observableSource.subscribe(debounceInnerObserver);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                dispose();
                this.IsEnabledMessage.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            Disposable disposable = this.FlutterError.get();
            if (disposable != DisposableHelper.DISPOSED) {
                DebounceInnerObserver debounceInnerObserver = (DebounceInnerObserver) disposable;
                if (debounceInnerObserver != null) {
                    debounceInnerObserver.FlutterError();
                }
                DisposableHelper.IsEnabledMessage(this.FlutterError);
                this.IsEnabledMessage.onComplete();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.WakelockPlusApi.dispose();
            DisposableHelper.IsEnabledMessage(this.FlutterError);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApi.isDisposed();
        }

        static final class DebounceInnerObserver<T, U> extends DisposableObserver<U> {
            final AtomicBoolean ColorUtils = new AtomicBoolean();
            boolean ColorUtilsCompanion;
            final long FlutterError;
            final DebounceObserver<T, U> IsEnabledMessage;
            final T IsEnabledMessageCompanion;

            DebounceInnerObserver(DebounceObserver<T, U> debounceObserver, long j, T t) {
                this.IsEnabledMessage = debounceObserver;
                this.FlutterError = j;
                this.IsEnabledMessageCompanion = t;
            }

            @Override // io.reactivex.Observer
            public final void onNext(U u) {
                if (this.ColorUtilsCompanion) {
                    return;
                }
                this.ColorUtilsCompanion = true;
                dispose();
                FlutterError();
            }

            final void FlutterError() {
                if (this.ColorUtils.compareAndSet(false, true)) {
                    DebounceObserver<T, U> debounceObserver = this.IsEnabledMessage;
                    long j = this.FlutterError;
                    T t = this.IsEnabledMessageCompanion;
                    if (j == debounceObserver.IsEnabledMessageCompanion) {
                        debounceObserver.IsEnabledMessage.onNext(t);
                    }
                }
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                if (this.ColorUtilsCompanion) {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                } else {
                    this.ColorUtilsCompanion = true;
                    this.IsEnabledMessage.onError(th);
                }
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                if (this.ColorUtilsCompanion) {
                    return;
                }
                this.ColorUtilsCompanion = true;
                FlutterError();
            }
        }
    }
}
