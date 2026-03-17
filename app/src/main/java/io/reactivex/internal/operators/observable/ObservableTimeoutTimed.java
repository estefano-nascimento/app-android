package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableTimeoutTimed<T> extends AbstractObservableWithUpstream<T, T> {
    final TimeUnit ColorUtils;
    final Scheduler ColorUtilsCompanion;
    final long IsEnabledMessage;
    final ObservableSource<? extends T> IsEnabledMessageCompanion;

    interface TimeoutSupport {
        void ColorUtilsCompanion(long j);
    }

    public ObservableTimeoutTimed(Observable<T> observable, long j, TimeUnit timeUnit, Scheduler scheduler, ObservableSource<? extends T> observableSource) {
        super(observable);
        this.IsEnabledMessage = j;
        this.ColorUtils = timeUnit;
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessageCompanion = observableSource;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        if (this.IsEnabledMessageCompanion == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(observer, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion.createWorker());
            observer.onSubscribe(timeoutObserver);
            timeoutObserver.IsEnabledMessage(0L);
            this.FlutterError.subscribe(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(observer, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion.createWorker(), this.IsEnabledMessageCompanion);
        observer.onSubscribe(timeoutFallbackObserver);
        timeoutFallbackObserver.IsEnabledMessage(0L);
        this.FlutterError.subscribe(timeoutFallbackObserver);
    }

    static final class TimeoutObserver<T> extends AtomicLong implements Observer<T>, Disposable, TimeoutSupport {
        final long ColorUtils;
        final SequentialDisposable ColorUtilsCompanion = new SequentialDisposable();
        final AtomicReference<Disposable> FlutterError = new AtomicReference<>();
        final TimeUnit IsEnabledMessage;
        final Observer<? super T> IsEnabledMessageCompanion;
        final Scheduler.Worker ToggleMessage;

        TimeoutObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.IsEnabledMessageCompanion = observer;
            this.ColorUtils = j;
            this.IsEnabledMessage = timeUnit;
            this.ToggleMessage = worker;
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
                    this.ColorUtilsCompanion.get().dispose();
                    this.IsEnabledMessageCompanion.onNext(t);
                    IsEnabledMessage(j2);
                }
            }
        }

        final void IsEnabledMessage(long j) {
            DisposableHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, this.ToggleMessage.schedule(new TimeoutTask(j, this), this.ColorUtils, this.IsEnabledMessage));
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.ColorUtilsCompanion.dispose();
                this.IsEnabledMessageCompanion.onError(th);
                this.ToggleMessage.dispose();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.ColorUtilsCompanion.dispose();
                this.IsEnabledMessageCompanion.onComplete();
                this.ToggleMessage.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        public final void ColorUtilsCompanion(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.IsEnabledMessage(this.FlutterError);
                this.IsEnabledMessageCompanion.onError(new TimeoutException(ExceptionHelper.ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage)));
                this.ToggleMessage.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            this.ToggleMessage.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.FlutterError.get());
        }
    }

    static final class TimeoutTask implements Runnable {
        final TimeoutSupport ColorUtils;
        final long IsEnabledMessageCompanion;

        TimeoutTask(long j, TimeoutSupport timeoutSupport) {
            this.IsEnabledMessageCompanion = j;
            this.ColorUtils = timeoutSupport;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.ColorUtils.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        }
    }

    static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, TimeoutSupport {
        ObservableSource<? extends T> ColorUtils;
        final Observer<? super T> ColorUtilsCompanion;
        final long IsEnabledMessageCompanion;
        final Scheduler.Worker ToggleMessageCompanion;
        final TimeUnit WakelockPlusApi;
        final SequentialDisposable IsEnabledMessage = new SequentialDisposable();
        final AtomicLong FlutterError = new AtomicLong();
        final AtomicReference<Disposable> WakelockPlusApiCompanion = new AtomicReference<>();

        TimeoutFallbackObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker, ObservableSource<? extends T> observableSource) {
            this.ColorUtilsCompanion = observer;
            this.IsEnabledMessageCompanion = j;
            this.WakelockPlusApi = timeUnit;
            this.ToggleMessageCompanion = worker;
            this.ColorUtils = observableSource;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanion, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            long j = this.FlutterError.get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (this.FlutterError.compareAndSet(j, j2)) {
                    this.IsEnabledMessage.get().dispose();
                    this.ColorUtilsCompanion.onNext(t);
                    IsEnabledMessage(j2);
                }
            }
        }

        final void IsEnabledMessage(long j) {
            DisposableHelper.ColorUtilsCompanion(this.IsEnabledMessage, this.ToggleMessageCompanion.schedule(new TimeoutTask(j, this), this.IsEnabledMessageCompanion, this.WakelockPlusApi));
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.FlutterError.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.IsEnabledMessage.dispose();
                this.ColorUtilsCompanion.onError(th);
                this.ToggleMessageCompanion.dispose();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.FlutterError.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.IsEnabledMessage.dispose();
                this.ColorUtilsCompanion.onComplete();
                this.ToggleMessageCompanion.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        public final void ColorUtilsCompanion(long j) {
            if (this.FlutterError.compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanion);
                ObservableSource<? extends T> observableSource = this.ColorUtils;
                this.ColorUtils = null;
                observableSource.subscribe(new FallbackObserver(this.ColorUtilsCompanion, this));
                this.ToggleMessageCompanion.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanion);
            DisposableHelper.IsEnabledMessage(this);
            this.ToggleMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }

    static final class FallbackObserver<T> implements Observer<T> {
        final AtomicReference<Disposable> IsEnabledMessage;
        final Observer<? super T> IsEnabledMessageCompanion;

        FallbackObserver(Observer<? super T> observer, AtomicReference<Disposable> atomicReference) {
            this.IsEnabledMessageCompanion = observer;
            this.IsEnabledMessage = atomicReference;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.IsEnabledMessage, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessageCompanion.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessageCompanion.onComplete();
        }
    }
}
