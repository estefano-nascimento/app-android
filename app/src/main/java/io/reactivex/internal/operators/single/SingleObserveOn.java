package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleObserveOn<T> extends Single<T> {
    final SingleSource<T> ColorUtilsCompanion;
    final Scheduler IsEnabledMessage;

    public SingleObserveOn(SingleSource<T> singleSource, Scheduler scheduler) {
        this.ColorUtilsCompanion = singleSource;
        this.IsEnabledMessage = scheduler;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.ColorUtilsCompanion.subscribe(new ObserveOnSingleObserver(singleObserver, this.IsEnabledMessage));
    }

    static final class ObserveOnSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable, Runnable {
        final Scheduler ColorUtils;
        final SingleObserver<? super T> ColorUtilsCompanion;
        Throwable FlutterError;
        T IsEnabledMessage;

        ObserveOnSingleObserver(SingleObserver<? super T> singleObserver, Scheduler scheduler) {
            this.ColorUtilsCompanion = singleObserver;
            this.ColorUtils = scheduler;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessage = t;
            DisposableHelper.ColorUtilsCompanion(this, this.ColorUtils.scheduleDirect(this));
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.FlutterError = th;
            DisposableHelper.ColorUtilsCompanion(this, this.ColorUtils.scheduleDirect(this));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th = this.FlutterError;
            if (th != null) {
                this.ColorUtilsCompanion.onError(th);
            } else {
                this.ColorUtilsCompanion.onSuccess(this.IsEnabledMessage);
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
