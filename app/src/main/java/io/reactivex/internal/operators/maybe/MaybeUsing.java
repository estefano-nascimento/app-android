package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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
public final class MaybeUsing<T, D> extends Maybe<T> {
    final boolean ColorUtils;
    final Function<? super D, ? extends MaybeSource<? extends T>> FlutterError;
    final Callable<? extends D> IsEnabledMessage;
    final Consumer<? super D> IsEnabledMessageCompanion;

    public MaybeUsing(Callable<? extends D> callable, Function<? super D, ? extends MaybeSource<? extends T>> function, Consumer<? super D> consumer, boolean z) {
        this.IsEnabledMessage = callable;
        this.FlutterError = function;
        this.IsEnabledMessageCompanion = consumer;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        try {
            D dCall = this.IsEnabledMessage.call();
            try {
                ((MaybeSource) ObjectHelper.ColorUtils(this.FlutterError.apply(dCall), "The sourceSupplier returned a null MaybeSource")).subscribe(new UsingObserver(maybeObserver, dCall, this.IsEnabledMessageCompanion, this.ColorUtils));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                if (this.ColorUtils) {
                    try {
                        this.IsEnabledMessageCompanion.accept(dCall);
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        EmptyDisposable.IsEnabledMessageCompanion(new CompositeException(th, th2), maybeObserver);
                        return;
                    }
                }
                EmptyDisposable.IsEnabledMessageCompanion(th, maybeObserver);
                if (this.ColorUtils) {
                    return;
                }
                try {
                    this.IsEnabledMessageCompanion.accept(dCall);
                } catch (Throwable th3) {
                    Exceptions.ColorUtils(th3);
                    RxJavaPlugins.IsEnabledMessageCompanion(th3);
                }
            }
        } catch (Throwable th4) {
            Exceptions.ColorUtils(th4);
            EmptyDisposable.IsEnabledMessageCompanion(th4, maybeObserver);
        }
    }

    static final class UsingObserver<T, D> extends AtomicReference<Object> implements MaybeObserver<T>, Disposable {
        final Consumer<? super D> ColorUtils;
        Disposable FlutterError;
        final MaybeObserver<? super T> IsEnabledMessage;
        final boolean IsEnabledMessageCompanion;

        UsingObserver(MaybeObserver<? super T> maybeObserver, D d, Consumer<? super D> consumer, boolean z) {
            super(d);
            this.IsEnabledMessage = maybeObserver;
            this.ColorUtils = consumer;
            this.IsEnabledMessageCompanion = z;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError.dispose();
            this.FlutterError = DisposableHelper.DISPOSED;
            IsEnabledMessageCompanion();
        }

        private void IsEnabledMessageCompanion() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.ColorUtils.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.isDisposed();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.FlutterError = DisposableHelper.DISPOSED;
            if (this.IsEnabledMessageCompanion) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.ColorUtils.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.IsEnabledMessage.onError(th);
                    return;
                }
            }
            this.IsEnabledMessage.onSuccess(t);
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.FlutterError = DisposableHelper.DISPOSED;
            if (this.IsEnabledMessageCompanion) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.ColorUtils.accept(andSet);
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.IsEnabledMessage.onError(th);
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.FlutterError = DisposableHelper.DISPOSED;
            if (this.IsEnabledMessageCompanion) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.ColorUtils.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.IsEnabledMessage.onError(th);
                    return;
                }
            }
            this.IsEnabledMessage.onComplete();
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            IsEnabledMessageCompanion();
        }
    }
}
