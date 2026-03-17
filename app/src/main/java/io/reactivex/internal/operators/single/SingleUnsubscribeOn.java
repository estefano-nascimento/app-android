package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleUnsubscribeOn<T> extends Single<T> {
    final Scheduler ColorUtilsCompanion;
    final SingleSource<T> IsEnabledMessageCompanion;

    public SingleUnsubscribeOn(SingleSource<T> singleSource, Scheduler scheduler) {
        this.IsEnabledMessageCompanion = singleSource;
        this.ColorUtilsCompanion = scheduler;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.IsEnabledMessageCompanion.subscribe(new UnsubscribeOnSingleObserver(singleObserver, this.ColorUtilsCompanion));
    }

    static final class UnsubscribeOnSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable, Runnable {
        Disposable FlutterError;
        final Scheduler IsEnabledMessage;
        final SingleObserver<? super T> IsEnabledMessageCompanion;

        UnsubscribeOnSingleObserver(SingleObserver<? super T> singleObserver, Scheduler scheduler) {
            this.IsEnabledMessageCompanion = singleObserver;
            this.IsEnabledMessage = scheduler;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            Disposable andSet = getAndSet(DisposableHelper.DISPOSED);
            if (andSet != DisposableHelper.DISPOSED) {
                this.FlutterError = andSet;
                this.IsEnabledMessage.scheduleDirect(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.FlutterError.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessageCompanion.onSuccess(t);
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }
    }
}
