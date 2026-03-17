package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleSubscribeOn<T> extends Single<T> {
    final Scheduler ColorUtils;
    final SingleSource<? extends T> FlutterError;

    public SingleSubscribeOn(SingleSource<? extends T> singleSource, Scheduler scheduler) {
        this.FlutterError = singleSource;
        this.ColorUtils = scheduler;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(singleObserver, this.FlutterError);
        singleObserver.onSubscribe(subscribeOnObserver);
        DisposableHelper.ColorUtilsCompanion(subscribeOnObserver.FlutterError, this.ColorUtils.scheduleDirect(subscribeOnObserver));
    }

    static final class SubscribeOnObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable, Runnable {
        final SingleSource<? extends T> ColorUtils;
        final SingleObserver<? super T> ColorUtilsCompanion;
        final SequentialDisposable FlutterError = new SequentialDisposable();

        SubscribeOnObserver(SingleObserver<? super T> singleObserver, SingleSource<? extends T> singleSource) {
            this.ColorUtilsCompanion = singleObserver;
            this.ColorUtils = singleSource;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.ColorUtilsCompanion.onSuccess(t);
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
            this.FlutterError.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.ColorUtils.subscribe(this);
        }
    }
}
