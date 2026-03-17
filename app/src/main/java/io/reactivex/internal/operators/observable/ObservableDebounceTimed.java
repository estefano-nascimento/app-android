package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableDebounceTimed<T> extends AbstractObservableWithUpstream<T, T> {
    final TimeUnit ColorUtils;
    final long ColorUtilsCompanion;
    final Scheduler IsEnabledMessageCompanion;

    public ObservableDebounceTimed(ObservableSource<T> observableSource, long j, TimeUnit timeUnit, Scheduler scheduler) {
        super(observableSource);
        this.ColorUtilsCompanion = j;
        this.ColorUtils = timeUnit;
        this.IsEnabledMessageCompanion = scheduler;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new DebounceTimedObserver(new SerializedObserver(observer), this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessageCompanion.createWorker()));
    }

    static final class DebounceTimedObserver<T> implements Observer<T>, Disposable {
        boolean ColorUtils;
        final Observer<? super T> ColorUtilsCompanion;
        Disposable FlutterError;
        volatile long IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        final Scheduler.Worker Messages_gKt;
        Disposable ToggleMessage;
        final TimeUnit ToggleMessageCompanion;

        DebounceTimedObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.ColorUtilsCompanion = observer;
            this.IsEnabledMessageCompanion = j;
            this.ToggleMessageCompanion = timeUnit;
            this.Messages_gKt = worker;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ToggleMessage, disposable)) {
                this.ToggleMessage = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            long j = this.IsEnabledMessage + 1;
            this.IsEnabledMessage = j;
            Disposable disposable = this.FlutterError;
            if (disposable != null) {
                disposable.dispose();
            }
            DebounceEmitter debounceEmitter = new DebounceEmitter(t, j, this);
            this.FlutterError = debounceEmitter;
            DisposableHelper.ColorUtilsCompanion(debounceEmitter, this.Messages_gKt.schedule(debounceEmitter, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion));
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            Disposable disposable = this.FlutterError;
            if (disposable != null) {
                disposable.dispose();
            }
            this.ColorUtils = true;
            this.ColorUtilsCompanion.onError(th);
            this.Messages_gKt.dispose();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            Disposable disposable = this.FlutterError;
            if (disposable != null) {
                disposable.dispose();
            }
            DebounceEmitter debounceEmitter = (DebounceEmitter) disposable;
            if (debounceEmitter != null) {
                debounceEmitter.run();
            }
            this.ColorUtilsCompanion.onComplete();
            this.Messages_gKt.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ToggleMessage.dispose();
            this.Messages_gKt.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.Messages_gKt.isDisposed();
        }
    }

    static final class DebounceEmitter<T> extends AtomicReference<Disposable> implements Runnable, Disposable {
        final DebounceTimedObserver<T> ColorUtilsCompanion;
        final long FlutterError;
        final T IsEnabledMessage;
        final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean();

        DebounceEmitter(T t, long j, DebounceTimedObserver<T> debounceTimedObserver) {
            this.IsEnabledMessage = t;
            this.FlutterError = j;
            this.ColorUtilsCompanion = debounceTimedObserver;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
                DebounceTimedObserver<T> debounceTimedObserver = this.ColorUtilsCompanion;
                long j = this.FlutterError;
                T t = this.IsEnabledMessage;
                if (j == debounceTimedObserver.IsEnabledMessage) {
                    debounceTimedObserver.ColorUtilsCompanion.onNext(t);
                    dispose();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }
    }
}
