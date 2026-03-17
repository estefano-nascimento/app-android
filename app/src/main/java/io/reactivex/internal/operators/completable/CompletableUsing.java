package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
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
public final class CompletableUsing<R> extends Completable {
    final boolean ColorUtils;
    final Consumer<? super R> ColorUtilsCompanion;
    final Callable<R> FlutterError;
    final Function<? super R, ? extends CompletableSource> IsEnabledMessageCompanion;

    public CompletableUsing(Callable<R> callable, Function<? super R, ? extends CompletableSource> function, Consumer<? super R> consumer, boolean z) {
        this.FlutterError = callable;
        this.IsEnabledMessageCompanion = function;
        this.ColorUtilsCompanion = consumer;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        try {
            R rCall = this.FlutterError.call();
            try {
                ((CompletableSource) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(rCall), "The completableFunction returned a null CompletableSource")).subscribe(new UsingObserver(completableObserver, rCall, this.ColorUtilsCompanion, this.ColorUtils));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                if (this.ColorUtils) {
                    try {
                        this.ColorUtilsCompanion.accept(rCall);
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        EmptyDisposable.IsEnabledMessageCompanion(new CompositeException(th, th2), completableObserver);
                        return;
                    }
                }
                EmptyDisposable.IsEnabledMessageCompanion(th, completableObserver);
                if (this.ColorUtils) {
                    return;
                }
                try {
                    this.ColorUtilsCompanion.accept(rCall);
                } catch (Throwable th3) {
                    Exceptions.ColorUtils(th3);
                    RxJavaPlugins.IsEnabledMessageCompanion(th3);
                }
            }
        } catch (Throwable th4) {
            Exceptions.ColorUtils(th4);
            EmptyDisposable.IsEnabledMessageCompanion(th4, completableObserver);
        }
    }

    static final class UsingObserver<R> extends AtomicReference<Object> implements CompletableObserver, Disposable {
        final boolean ColorUtils;
        final CompletableObserver ColorUtilsCompanion;
        final Consumer<? super R> FlutterError;
        Disposable IsEnabledMessage;

        UsingObserver(CompletableObserver completableObserver, R r, Consumer<? super R> consumer, boolean z) {
            super(r);
            this.ColorUtilsCompanion = completableObserver;
            this.FlutterError = consumer;
            this.ColorUtils = z;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage.dispose();
            this.IsEnabledMessage = DisposableHelper.DISPOSED;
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

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage.isDisposed();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessage = DisposableHelper.DISPOSED;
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
            this.ColorUtilsCompanion.onError(th);
            if (this.ColorUtils) {
                return;
            }
            FlutterError();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.IsEnabledMessage = DisposableHelper.DISPOSED;
            if (this.ColorUtils) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.FlutterError.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.ColorUtilsCompanion.onError(th);
                    return;
                }
            }
            this.ColorUtilsCompanion.onComplete();
            if (this.ColorUtils) {
                return;
            }
            FlutterError();
        }
    }
}
