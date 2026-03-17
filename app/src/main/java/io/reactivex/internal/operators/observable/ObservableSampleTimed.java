package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSampleTimed<T> extends AbstractObservableWithUpstream<T, T> {
    final boolean ColorUtils;
    final Scheduler ColorUtilsCompanion;
    final long IsEnabledMessage;
    final TimeUnit IsEnabledMessageCompanion;

    public ObservableSampleTimed(ObservableSource<T> observableSource, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        super(observableSource);
        this.IsEnabledMessage = j;
        this.IsEnabledMessageCompanion = timeUnit;
        this.ColorUtilsCompanion = scheduler;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        if (this.ColorUtils) {
            this.FlutterError.subscribe(new SampleTimedEmitLast(serializedObserver, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
        } else {
            this.FlutterError.subscribe(new SampleTimedNoLast(serializedObserver, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
        }
    }

    static abstract class SampleTimedObserver<T> extends AtomicReference<T> implements Observer<T>, Disposable, Runnable {
        final Observer<? super T> ColorUtils;
        final Scheduler ColorUtilsCompanion;
        final AtomicReference<Disposable> FlutterError = new AtomicReference<>();
        final long IsEnabledMessage;
        Disposable Messages_gKt;
        final TimeUnit WakelockPlusApiCompanion;

        abstract void IsEnabledMessageCompanion();

        SampleTimedObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.ColorUtils = observer;
            this.IsEnabledMessage = j;
            this.WakelockPlusApiCompanion = timeUnit;
            this.ColorUtilsCompanion = scheduler;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.Messages_gKt, disposable)) {
                this.Messages_gKt = disposable;
                this.ColorUtils.onSubscribe(this);
                Scheduler scheduler = this.ColorUtilsCompanion;
                long j = this.IsEnabledMessage;
                DisposableHelper.ColorUtilsCompanion(this.FlutterError, scheduler.schedulePeriodicallyDirect(this, j, j, this.WakelockPlusApiCompanion));
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            this.Messages_gKt.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.Messages_gKt.isDisposed();
        }
    }

    static final class SampleTimedNoLast<T> extends SampleTimedObserver<T> {
        SampleTimedNoLast(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(observer, j, timeUnit, scheduler);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleTimed.SampleTimedObserver
        final void IsEnabledMessageCompanion() {
            this.ColorUtils.onComplete();
        }

        @Override // java.lang.Runnable
        public final void run() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.ColorUtils.onNext(andSet);
            }
        }
    }

    static final class SampleTimedEmitLast<T> extends SampleTimedObserver<T> {
        final AtomicInteger IsEnabledMessageCompanion;

        SampleTimedEmitLast(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(observer, j, timeUnit, scheduler);
            this.IsEnabledMessageCompanion = new AtomicInteger(1);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.IsEnabledMessageCompanion.incrementAndGet() == 2) {
                T andSet = getAndSet(null);
                if (andSet != null) {
                    this.ColorUtils.onNext(andSet);
                }
                if (this.IsEnabledMessageCompanion.decrementAndGet() == 0) {
                    this.ColorUtils.onComplete();
                }
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleTimed.SampleTimedObserver
        final void IsEnabledMessageCompanion() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.ColorUtils.onNext(andSet);
            }
            if (this.IsEnabledMessageCompanion.decrementAndGet() == 0) {
                this.ColorUtils.onComplete();
            }
        }
    }
}
