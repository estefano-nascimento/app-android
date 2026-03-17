package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableThrottleFirstTimed<T> extends AbstractObservableWithUpstream<T, T> {
    final TimeUnit ColorUtils;
    final Scheduler IsEnabledMessage;
    final long IsEnabledMessageCompanion;

    public ObservableThrottleFirstTimed(ObservableSource<T> observableSource, long j, TimeUnit timeUnit, Scheduler scheduler) {
        super(observableSource);
        this.IsEnabledMessageCompanion = j;
        this.ColorUtils = timeUnit;
        this.IsEnabledMessage = scheduler;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new DebounceTimedObserver(new SerializedObserver(observer), this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage.createWorker()));
    }

    static final class DebounceTimedObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, Runnable {
        volatile boolean ColorUtils;
        final TimeUnit ColorUtilsCompanion;
        final Observer<? super T> FlutterError;
        boolean IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        Disposable WakelockPlusApi;
        final Scheduler.Worker WakelockPlusApiCompanion;

        DebounceTimedObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.FlutterError = observer;
            this.IsEnabledMessageCompanion = j;
            this.ColorUtilsCompanion = timeUnit;
            this.WakelockPlusApiCompanion = worker;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApi, disposable)) {
                this.WakelockPlusApi = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtils || this.IsEnabledMessage) {
                return;
            }
            this.ColorUtils = true;
            this.FlutterError.onNext(t);
            Disposable disposable = get();
            if (disposable != null) {
                disposable.dispose();
            }
            DisposableHelper.ColorUtilsCompanion(this, this.WakelockPlusApiCompanion.schedule(this, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.IsEnabledMessage = true;
            this.FlutterError.onError(th);
            this.WakelockPlusApiCompanion.dispose();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.FlutterError.onComplete();
            this.WakelockPlusApiCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.WakelockPlusApi.dispose();
            this.WakelockPlusApiCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCompanion.isDisposed();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.ColorUtils = false;
        }
    }
}
