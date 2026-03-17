package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableTimeoutTimed;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableTimeout<T, U, V> extends AbstractObservableWithUpstream<T, T> {
    final ObservableSource<? extends T> ColorUtils;
    final Function<? super T, ? extends ObservableSource<V>> ColorUtilsCompanion;
    final ObservableSource<U> IsEnabledMessageCompanion;

    interface TimeoutSelectorSupport extends ObservableTimeoutTimed.TimeoutSupport {
        void ColorUtils(long j, Throwable th);
    }

    public ObservableTimeout(Observable<T> observable, ObservableSource<U> observableSource, Function<? super T, ? extends ObservableSource<V>> function, ObservableSource<? extends T> observableSource2) {
        super(observable);
        this.IsEnabledMessageCompanion = observableSource;
        this.ColorUtilsCompanion = function;
        this.ColorUtils = observableSource2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        if (this.ColorUtils == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(observer, this.ColorUtilsCompanion);
            observer.onSubscribe(timeoutObserver);
            ObservableSource<U> observableSource = this.IsEnabledMessageCompanion;
            if (observableSource != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, timeoutObserver);
                if (DisposableHelper.ColorUtilsCompanion(timeoutObserver.ColorUtilsCompanion, timeoutConsumer)) {
                    observableSource.subscribe(timeoutConsumer);
                }
            }
            this.FlutterError.subscribe(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(observer, this.ColorUtilsCompanion, this.ColorUtils);
        observer.onSubscribe(timeoutFallbackObserver);
        ObservableSource<U> observableSource2 = this.IsEnabledMessageCompanion;
        if (observableSource2 != null) {
            TimeoutConsumer timeoutConsumer2 = new TimeoutConsumer(0L, timeoutFallbackObserver);
            if (DisposableHelper.ColorUtilsCompanion(timeoutFallbackObserver.FlutterError, timeoutConsumer2)) {
                observableSource2.subscribe(timeoutConsumer2);
            }
        }
        this.FlutterError.subscribe(timeoutFallbackObserver);
    }

    static final class TimeoutObserver<T> extends AtomicLong implements Observer<T>, Disposable, TimeoutSelectorSupport {
        final Observer<? super T> ColorUtils;
        final SequentialDisposable ColorUtilsCompanion = new SequentialDisposable();
        final AtomicReference<Disposable> FlutterError = new AtomicReference<>();
        final Function<? super T, ? extends ObservableSource<?>> IsEnabledMessageCompanion;

        TimeoutObserver(Observer<? super T> observer, Function<? super T, ? extends ObservableSource<?>> function) {
            this.ColorUtils = observer;
            this.IsEnabledMessageCompanion = function;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.FlutterError, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    Disposable disposable = this.ColorUtilsCompanion.get();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.ColorUtils.onNext(t);
                    try {
                        ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(t), "The itemTimeoutIndicator returned a null ObservableSource.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j2, this);
                        if (DisposableHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, timeoutConsumer)) {
                            observableSource.subscribe(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.FlutterError.get().dispose();
                        getAndSet(Long.MAX_VALUE);
                        this.ColorUtils.onError(th);
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.ColorUtilsCompanion.dispose();
                this.ColorUtils.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.ColorUtilsCompanion.dispose();
                this.ColorUtils.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        public final void ColorUtilsCompanion(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.IsEnabledMessage(this.FlutterError);
                this.ColorUtils.onError(new TimeoutException());
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeout.TimeoutSelectorSupport
        public final void ColorUtils(long j, Throwable th) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.IsEnabledMessage(this.FlutterError);
                this.ColorUtils.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            this.ColorUtilsCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.FlutterError.get());
        }
    }

    static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, TimeoutSelectorSupport {
        final Function<? super T, ? extends ObservableSource<?>> ColorUtils;
        final Observer<? super T> ColorUtilsCompanion;
        ObservableSource<? extends T> IsEnabledMessage;
        final SequentialDisposable FlutterError = new SequentialDisposable();
        final AtomicLong IsEnabledMessageCompanion = new AtomicLong();
        final AtomicReference<Disposable> ToggleMessageCompanion = new AtomicReference<>();

        TimeoutFallbackObserver(Observer<? super T> observer, Function<? super T, ? extends ObservableSource<?>> function, ObservableSource<? extends T> observableSource) {
            this.ColorUtilsCompanion = observer;
            this.ColorUtils = function;
            this.IsEnabledMessage = observableSource;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            long j = this.IsEnabledMessageCompanion.get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (this.IsEnabledMessageCompanion.compareAndSet(j, j2)) {
                    Disposable disposable = this.FlutterError.get();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.ColorUtilsCompanion.onNext(t);
                    try {
                        ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.ColorUtils.apply(t), "The itemTimeoutIndicator returned a null ObservableSource.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j2, this);
                        if (DisposableHelper.ColorUtilsCompanion(this.FlutterError, timeoutConsumer)) {
                            observableSource.subscribe(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.ToggleMessageCompanion.get().dispose();
                        this.IsEnabledMessageCompanion.getAndSet(Long.MAX_VALUE);
                        this.ColorUtilsCompanion.onError(th);
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.FlutterError.dispose();
                this.ColorUtilsCompanion.onError(th);
                this.FlutterError.dispose();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.FlutterError.dispose();
                this.ColorUtilsCompanion.onComplete();
                this.FlutterError.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        public final void ColorUtilsCompanion(long j) {
            if (this.IsEnabledMessageCompanion.compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
                ObservableSource<? extends T> observableSource = this.IsEnabledMessage;
                this.IsEnabledMessage = null;
                observableSource.subscribe(new ObservableTimeoutTimed.FallbackObserver(this.ColorUtilsCompanion, this));
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeout.TimeoutSelectorSupport
        public final void ColorUtils(long j, Throwable th) {
            if (this.IsEnabledMessageCompanion.compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.IsEnabledMessage(this);
                this.ColorUtilsCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            DisposableHelper.IsEnabledMessage(this);
            this.FlutterError.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }

    static final class TimeoutConsumer extends AtomicReference<Disposable> implements Observer<Object>, Disposable {
        final TimeoutSelectorSupport ColorUtils;
        final long ColorUtilsCompanion;

        TimeoutConsumer(long j, TimeoutSelectorSupport timeoutSelectorSupport) {
            this.ColorUtilsCompanion = j;
            this.ColorUtils = timeoutSelectorSupport;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(Object obj) {
            Disposable disposable = (Disposable) get();
            if (disposable != DisposableHelper.DISPOSED) {
                disposable.dispose();
                lazySet(DisposableHelper.DISPOSED);
                this.ColorUtils.ColorUtilsCompanion(this.ColorUtilsCompanion);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (get() != DisposableHelper.DISPOSED) {
                lazySet(DisposableHelper.DISPOSED);
                this.ColorUtils.ColorUtils(this.ColorUtilsCompanion, th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (get() != DisposableHelper.DISPOSED) {
                lazySet(DisposableHelper.DISPOSED);
                this.ColorUtils.ColorUtilsCompanion(this.ColorUtilsCompanion);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }
}
