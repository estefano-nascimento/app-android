package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleTimeout<T> extends Single<T> {
    final TimeUnit ColorUtils;
    final SingleSource<T> ColorUtilsCompanion;
    final long FlutterError;
    final SingleSource<? extends T> IsEnabledMessage;
    final Scheduler IsEnabledMessageCompanion;

    public SingleTimeout(SingleSource<T> singleSource, long j, TimeUnit timeUnit, Scheduler scheduler, SingleSource<? extends T> singleSource2) {
        this.ColorUtilsCompanion = singleSource;
        this.FlutterError = j;
        this.ColorUtils = timeUnit;
        this.IsEnabledMessageCompanion = scheduler;
        this.IsEnabledMessage = singleSource2;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        TimeoutMainObserver timeoutMainObserver = new TimeoutMainObserver(singleObserver, this.IsEnabledMessage, this.FlutterError, this.ColorUtils);
        singleObserver.onSubscribe(timeoutMainObserver);
        DisposableHelper.ColorUtilsCompanion(timeoutMainObserver.IsEnabledMessageCompanion, this.IsEnabledMessageCompanion.scheduleDirect(timeoutMainObserver, this.FlutterError, this.ColorUtils));
        this.ColorUtilsCompanion.subscribe(timeoutMainObserver);
    }

    static final class TimeoutMainObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Runnable, Disposable {
        SingleSource<? extends T> ColorUtils;
        final long ColorUtilsCompanion;
        final TimeoutFallbackObserver<T> FlutterError;
        final SingleObserver<? super T> IsEnabledMessage;
        final AtomicReference<Disposable> IsEnabledMessageCompanion = new AtomicReference<>();
        final TimeUnit WakelockPlusApiCompanion;

        static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {
            final SingleObserver<? super T> ColorUtils;

            TimeoutFallbackObserver(SingleObserver<? super T> singleObserver) {
                this.ColorUtils = singleObserver;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(T t) {
                this.ColorUtils.onSuccess(t);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                this.ColorUtils.onError(th);
            }
        }

        TimeoutMainObserver(SingleObserver<? super T> singleObserver, SingleSource<? extends T> singleSource, long j, TimeUnit timeUnit) {
            this.IsEnabledMessage = singleObserver;
            this.ColorUtils = singleSource;
            this.ColorUtilsCompanion = j;
            this.WakelockPlusApiCompanion = timeUnit;
            if (singleSource != null) {
                this.FlutterError = new TimeoutFallbackObserver<>(singleObserver);
            } else {
                this.FlutterError = null;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Disposable disposable = get();
            if (disposable == DisposableHelper.DISPOSED || !compareAndSet(disposable, DisposableHelper.DISPOSED)) {
                return;
            }
            if (disposable != null) {
                disposable.dispose();
            }
            SingleSource<? extends T> singleSource = this.ColorUtils;
            if (singleSource == null) {
                this.IsEnabledMessage.onError(new TimeoutException(ExceptionHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, this.WakelockPlusApiCompanion)));
            } else {
                this.ColorUtils = null;
                singleSource.subscribe(this.FlutterError);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            Disposable disposable = get();
            if (disposable == DisposableHelper.DISPOSED || !compareAndSet(disposable, DisposableHelper.DISPOSED)) {
                return;
            }
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
            this.IsEnabledMessage.onSuccess(t);
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            Disposable disposable = get();
            if (disposable != DisposableHelper.DISPOSED && compareAndSet(disposable, DisposableHelper.DISPOSED)) {
                DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
                this.IsEnabledMessage.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
            TimeoutFallbackObserver<T> timeoutFallbackObserver = this.FlutterError;
            if (timeoutFallbackObserver != null) {
                DisposableHelper.IsEnabledMessage(timeoutFallbackObserver);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }
}
