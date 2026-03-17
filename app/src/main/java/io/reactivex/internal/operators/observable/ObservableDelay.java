package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableDelay<T> extends AbstractObservableWithUpstream<T, T> {
    final long ColorUtils;
    final Scheduler ColorUtilsCompanion;
    final boolean IsEnabledMessage;
    final TimeUnit IsEnabledMessageCompanion;

    public ObservableDelay(ObservableSource<T> observableSource, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        super(observableSource);
        this.ColorUtils = j;
        this.IsEnabledMessageCompanion = timeUnit;
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessage = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new DelayObserver(!this.IsEnabledMessage ? new SerializedObserver(observer) : observer, this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.createWorker(), this.IsEnabledMessage));
    }

    static final class DelayObserver<T> implements Observer<T>, Disposable {
        final Observer<? super T> ColorUtils;
        final TimeUnit ColorUtilsCompanion;
        final long FlutterError;
        Disposable IsEnabledMessage;
        final boolean IsEnabledMessageCompanion;
        final Scheduler.Worker ToggleMessageCompanion;

        DelayObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker, boolean z) {
            this.ColorUtils = observer;
            this.FlutterError = j;
            this.ColorUtilsCompanion = timeUnit;
            this.ToggleMessageCompanion = worker;
            this.IsEnabledMessageCompanion = z;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ToggleMessageCompanion.schedule(new OnNext(t), this.FlutterError, this.ColorUtilsCompanion);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ToggleMessageCompanion.schedule(new OnError(th), this.IsEnabledMessageCompanion ? this.FlutterError : 0L, this.ColorUtilsCompanion);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ToggleMessageCompanion.schedule(new OnComplete(), this.FlutterError, this.ColorUtilsCompanion);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage.dispose();
            this.ToggleMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ToggleMessageCompanion.isDisposed();
        }

        final class OnNext implements Runnable {
            private final T ColorUtils;

            OnNext(T t) {
                this.ColorUtils = t;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DelayObserver.this.ColorUtils.onNext(this.ColorUtils);
            }
        }

        final class OnError implements Runnable {
            private final Throwable ColorUtils;

            OnError(Throwable th) {
                this.ColorUtils = th;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    DelayObserver.this.ColorUtils.onError(this.ColorUtils);
                } finally {
                    DelayObserver.this.ToggleMessageCompanion.dispose();
                }
            }
        }

        final class OnComplete implements Runnable {
            OnComplete() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    DelayObserver.this.ColorUtils.onComplete();
                } finally {
                    DelayObserver.this.ToggleMessageCompanion.dispose();
                }
            }
        }
    }
}
