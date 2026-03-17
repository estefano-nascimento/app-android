package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleDoOnTerminate<T> extends Single<T> {
    final SingleSource<T> ColorUtils;
    final Action FlutterError;

    public SingleDoOnTerminate(SingleSource<T> singleSource, Action action) {
        this.ColorUtils = singleSource;
        this.FlutterError = action;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.ColorUtils.subscribe(new DoOnTerminate(singleObserver));
    }

    final class DoOnTerminate implements SingleObserver<T> {
        final SingleObserver<? super T> FlutterError;

        DoOnTerminate(SingleObserver<? super T> singleObserver) {
            this.FlutterError = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            this.FlutterError.onSubscribe(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            try {
                SingleDoOnTerminate.this.FlutterError.run();
                this.FlutterError.onSuccess(t);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            try {
                SingleDoOnTerminate.this.FlutterError.run();
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                th = new CompositeException(th, th2);
            }
            this.FlutterError.onError(th);
        }
    }
}
