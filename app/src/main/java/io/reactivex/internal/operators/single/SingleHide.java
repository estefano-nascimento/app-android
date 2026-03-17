package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleHide<T> extends Single<T> {
    final SingleSource<? extends T> ColorUtilsCompanion;

    public SingleHide(SingleSource<? extends T> singleSource) {
        this.ColorUtilsCompanion = singleSource;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.ColorUtilsCompanion.subscribe(new HideSingleObserver(singleObserver));
    }

    static final class HideSingleObserver<T> implements SingleObserver<T>, Disposable {
        final SingleObserver<? super T> IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        HideSingleObserver(SingleObserver<? super T> singleObserver) {
            this.IsEnabledMessage = singleObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessage.onSuccess(t);
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
        }
    }
}
