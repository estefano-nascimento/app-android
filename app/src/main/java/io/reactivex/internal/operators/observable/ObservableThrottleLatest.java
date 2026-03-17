package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableThrottleLatest<T> extends AbstractObservableWithUpstream<T, T> {
    final TimeUnit ColorUtils;
    final Scheduler ColorUtilsCompanion;
    final boolean IsEnabledMessage;
    final long IsEnabledMessageCompanion;

    public ObservableThrottleLatest(Observable<T> observable, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        super(observable);
        this.IsEnabledMessageCompanion = j;
        this.ColorUtils = timeUnit;
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessage = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new ThrottleLatestObserver(observer, this.IsEnabledMessageCompanion, this.ColorUtils, this.ColorUtilsCompanion.createWorker(), this.IsEnabledMessage));
    }

    static final class ThrottleLatestObserver<T> extends AtomicInteger implements Observer<T>, Disposable, Runnable {
        Disposable ArtificialStackFrames;
        volatile boolean ColorUtils;
        final boolean ColorUtilsCompanion;
        final Observer<? super T> FlutterError;
        volatile boolean IsEnabledMessage;
        Throwable IsEnabledMessageCompanion;
        final AtomicReference<T> Messages_gKt = new AtomicReference<>();
        final long ToggleMessage;
        final TimeUnit ToggleMessageCompanion;
        boolean WakelockPlusApi;
        volatile boolean WakelockPlusApiCompanion;
        final Scheduler.Worker WakelockPlusApiCompanionExternalSyntheticLambda1;

        ThrottleLatestObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker, boolean z) {
            this.FlutterError = observer;
            this.ToggleMessage = j;
            this.ToggleMessageCompanion = timeUnit;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = worker;
            this.ColorUtilsCompanion = z;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ArtificialStackFrames, disposable)) {
                this.ArtificialStackFrames = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.Messages_gKt.set(t);
            FlutterError();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion = th;
            this.IsEnabledMessage = true;
            FlutterError();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessage = true;
            FlutterError();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils = true;
            this.ArtificialStackFrames.dispose();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
            if (getAndIncrement() == 0) {
                this.Messages_gKt.lazySet(null);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.WakelockPlusApiCompanion = true;
            FlutterError();
        }

        private void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<T> atomicReference = this.Messages_gKt;
            Observer<? super T> observer = this.FlutterError;
            int iAddAndGet = 1;
            while (!this.ColorUtils) {
                boolean z = this.IsEnabledMessage;
                if (z && this.IsEnabledMessageCompanion != null) {
                    atomicReference.lazySet(null);
                    observer.onError(this.IsEnabledMessageCompanion);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
                    return;
                }
                boolean z2 = atomicReference.get() == null;
                if (z) {
                    T andSet = atomicReference.getAndSet(null);
                    if (!z2 && this.ColorUtilsCompanion) {
                        observer.onNext(andSet);
                    }
                    observer.onComplete();
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
                    return;
                }
                if (z2) {
                    if (this.WakelockPlusApiCompanion) {
                        this.WakelockPlusApi = false;
                        this.WakelockPlusApiCompanion = false;
                    }
                } else if (!this.WakelockPlusApi || this.WakelockPlusApiCompanion) {
                    observer.onNext(atomicReference.getAndSet(null));
                    this.WakelockPlusApiCompanion = false;
                    this.WakelockPlusApi = true;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.schedule(this, this.ToggleMessage, this.ToggleMessageCompanion);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils;
        }
    }
}
