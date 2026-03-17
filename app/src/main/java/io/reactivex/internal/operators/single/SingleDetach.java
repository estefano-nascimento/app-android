package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleDetach<T> extends Single<T> {
    final SingleSource<T> IsEnabledMessageCompanion;

    public SingleDetach(SingleSource<T> singleSource) {
        this.IsEnabledMessageCompanion = singleSource;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.IsEnabledMessageCompanion.subscribe(new DetachSingleObserver(singleObserver));
    }

    static final class DetachSingleObserver<T> implements SingleObserver<T>, Disposable {
        Disposable ColorUtils;
        SingleObserver<? super T> ColorUtilsCompanion;

        DetachSingleObserver(SingleObserver<? super T> singleObserver) {
            this.ColorUtilsCompanion = singleObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = null;
            this.ColorUtils.dispose();
            this.ColorUtils = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.ColorUtils = DisposableHelper.DISPOSED;
            SingleObserver<? super T> singleObserver = this.ColorUtilsCompanion;
            if (singleObserver != null) {
                this.ColorUtilsCompanion = null;
                singleObserver.onSuccess(t);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.ColorUtils = DisposableHelper.DISPOSED;
            SingleObserver<? super T> singleObserver = this.ColorUtilsCompanion;
            if (singleObserver != null) {
                this.ColorUtilsCompanion = null;
                singleObserver.onError(th);
            }
        }
    }
}
