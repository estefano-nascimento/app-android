package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleDelay<T> extends Single<T> {
    final SingleSource<? extends T> ColorUtils;
    final boolean ColorUtilsCompanion;
    final Scheduler FlutterError;
    final long IsEnabledMessage;
    final TimeUnit IsEnabledMessageCompanion;

    public SingleDelay(SingleSource<? extends T> singleSource, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        this.ColorUtils = singleSource;
        this.IsEnabledMessage = j;
        this.IsEnabledMessageCompanion = timeUnit;
        this.FlutterError = scheduler;
        this.ColorUtilsCompanion = z;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        singleObserver.onSubscribe(sequentialDisposable);
        this.ColorUtils.subscribe(new Delay(sequentialDisposable, singleObserver));
    }

    final class Delay implements SingleObserver<T> {
        private final SequentialDisposable ColorUtils;
        final SingleObserver<? super T> IsEnabledMessageCompanion;

        Delay(SequentialDisposable sequentialDisposable, SingleObserver<? super T> singleObserver) {
            this.ColorUtils = sequentialDisposable;
            this.IsEnabledMessageCompanion = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            DisposableHelper.ColorUtilsCompanion(this.ColorUtils, SingleDelay.this.FlutterError.scheduleDirect(new OnSuccess(t), SingleDelay.this.IsEnabledMessage, SingleDelay.this.IsEnabledMessageCompanion));
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            DisposableHelper.ColorUtilsCompanion(this.ColorUtils, SingleDelay.this.FlutterError.scheduleDirect(new OnError(th), SingleDelay.this.ColorUtilsCompanion ? SingleDelay.this.IsEnabledMessage : 0L, SingleDelay.this.IsEnabledMessageCompanion));
        }

        final class OnSuccess implements Runnable {
            private final T ColorUtils;

            OnSuccess(T t) {
                this.ColorUtils = t;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Delay.this.IsEnabledMessageCompanion.onSuccess(this.ColorUtils);
            }
        }

        final class OnError implements Runnable {
            private final Throwable FlutterError;

            OnError(Throwable th) {
                this.FlutterError = th;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Delay.this.IsEnabledMessageCompanion.onError(this.FlutterError);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.ColorUtils, disposable);
        }
    }
}
