package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleDoFinally<T> extends Single<T> {
    final SingleSource<T> ColorUtils;
    final Action ColorUtilsCompanion;

    public SingleDoFinally(SingleSource<T> singleSource, Action action) {
        this.ColorUtils = singleSource;
        this.ColorUtilsCompanion = action;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.ColorUtils.subscribe(new DoFinallyObserver(singleObserver, this.ColorUtilsCompanion));
    }

    static final class DoFinallyObserver<T> extends AtomicInteger implements SingleObserver<T>, Disposable {
        final SingleObserver<? super T> ColorUtils;
        Disposable ColorUtilsCompanion;
        final Action FlutterError;

        DoFinallyObserver(SingleObserver<? super T> singleObserver, Action action) {
            this.ColorUtils = singleObserver;
            this.FlutterError = action;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.ColorUtils.onSuccess(t);
            if (compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.ColorUtils.onError(th);
            if (compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(th2);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.dispose();
            if (compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion.isDisposed();
        }
    }
}
