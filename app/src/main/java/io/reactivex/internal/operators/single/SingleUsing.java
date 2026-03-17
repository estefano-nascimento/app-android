package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleUsing<T, U> extends Single<T> {
    final Callable<U> ColorUtils;
    final boolean FlutterError;
    final Consumer<? super U> IsEnabledMessage;
    final Function<? super U, ? extends SingleSource<? extends T>> IsEnabledMessageCompanion;

    public SingleUsing(Callable<U> callable, Function<? super U, ? extends SingleSource<? extends T>> function, Consumer<? super U> consumer, boolean z) {
        this.ColorUtils = callable;
        this.IsEnabledMessageCompanion = function;
        this.IsEnabledMessage = consumer;
        this.FlutterError = z;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        try {
            U uCall = this.ColorUtils.call();
            try {
                ((SingleSource) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(uCall), "The singleFunction returned a null SingleSource")).subscribe(new UsingSingleObserver(singleObserver, uCall, this.FlutterError, this.IsEnabledMessage));
            } catch (Throwable th) {
                th = th;
                Exceptions.ColorUtils(th);
                if (this.FlutterError) {
                    try {
                        this.IsEnabledMessage.accept(uCall);
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        th = new CompositeException(th, th2);
                    }
                }
                EmptyDisposable.FlutterError(th, singleObserver);
                if (this.FlutterError) {
                    return;
                }
                try {
                    this.IsEnabledMessage.accept(uCall);
                } catch (Throwable th3) {
                    Exceptions.ColorUtils(th3);
                    RxJavaPlugins.IsEnabledMessageCompanion(th3);
                }
            }
        } catch (Throwable th4) {
            Exceptions.ColorUtils(th4);
            EmptyDisposable.FlutterError(th4, singleObserver);
        }
    }

    static final class UsingSingleObserver<T, U> extends AtomicReference<Object> implements SingleObserver<T>, Disposable {
        final boolean ColorUtils;
        Disposable ColorUtilsCompanion;
        final Consumer<? super U> FlutterError;
        final SingleObserver<? super T> IsEnabledMessage;

        UsingSingleObserver(SingleObserver<? super T> singleObserver, U u, boolean z, Consumer<? super U> consumer) {
            super(u);
            this.IsEnabledMessage = singleObserver;
            this.ColorUtils = z;
            this.FlutterError = consumer;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.dispose();
            this.ColorUtilsCompanion = DisposableHelper.DISPOSED;
            FlutterError();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion.isDisposed();
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.ColorUtilsCompanion = DisposableHelper.DISPOSED;
            if (this.ColorUtils) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.FlutterError.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.IsEnabledMessage.onError(th);
                    return;
                }
            }
            this.IsEnabledMessage.onSuccess(t);
            if (this.ColorUtils) {
                return;
            }
            FlutterError();
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion = DisposableHelper.DISPOSED;
            if (this.ColorUtils) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.FlutterError.accept(andSet);
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.IsEnabledMessage.onError(th);
            if (this.ColorUtils) {
                return;
            }
            FlutterError();
        }

        private void FlutterError() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.FlutterError.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }
    }
}
