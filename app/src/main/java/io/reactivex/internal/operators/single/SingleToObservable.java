package io.reactivex.internal.operators.single;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleToObservable<T> extends Observable<T> {
    final SingleSource<? extends T> IsEnabledMessage;

    public SingleToObservable(SingleSource<? extends T> singleSource) {
        this.IsEnabledMessage = singleSource;
    }

    public static <T> SingleObserver<T> FlutterError(Observer<? super T> observer) {
        return new SingleToObservableObserver(observer);
    }

    static final class SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements SingleObserver<T> {
        Disposable IsEnabledMessageCompanion;

        SingleToObservableObserver(Observer<? super T> observer) {
            super(observer);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            IsEnabledMessageCompanion(t);
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            ColorUtilsCompanion(th);
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
        public final void dispose() {
            super.dispose();
            this.IsEnabledMessageCompanion.dispose();
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.IsEnabledMessage.subscribe(new SingleToObservableObserver(observer));
    }
}
