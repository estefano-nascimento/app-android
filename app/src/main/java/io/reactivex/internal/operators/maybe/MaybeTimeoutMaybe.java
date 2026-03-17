package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeTimeoutMaybe<T, U> extends AbstractMaybeWithUpstream<T, T> {
    final MaybeSource<U> ColorUtilsCompanion;
    final MaybeSource<? extends T> IsEnabledMessageCompanion;

    public MaybeTimeoutMaybe(MaybeSource<T> maybeSource, MaybeSource<U> maybeSource2, MaybeSource<? extends T> maybeSource3) {
        super(maybeSource);
        this.ColorUtilsCompanion = maybeSource2;
        this.IsEnabledMessageCompanion = maybeSource3;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        TimeoutMainMaybeObserver timeoutMainMaybeObserver = new TimeoutMainMaybeObserver(maybeObserver, this.IsEnabledMessageCompanion);
        maybeObserver.onSubscribe(timeoutMainMaybeObserver);
        this.ColorUtilsCompanion.subscribe(timeoutMainMaybeObserver.FlutterError);
        this.IsEnabledMessage.subscribe(timeoutMainMaybeObserver);
    }

    static final class TimeoutMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {
        final TimeoutFallbackMaybeObserver<T> ColorUtilsCompanion;
        final TimeoutOtherMaybeObserver<T, U> FlutterError = new TimeoutOtherMaybeObserver<>(this);
        final MaybeObserver<? super T> IsEnabledMessage;
        final MaybeSource<? extends T> IsEnabledMessageCompanion;

        TimeoutMainMaybeObserver(MaybeObserver<? super T> maybeObserver, MaybeSource<? extends T> maybeSource) {
            this.IsEnabledMessage = maybeObserver;
            this.IsEnabledMessageCompanion = maybeSource;
            this.ColorUtilsCompanion = maybeSource != null ? new TimeoutFallbackMaybeObserver<>(maybeObserver) : null;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            TimeoutFallbackMaybeObserver<T> timeoutFallbackMaybeObserver = this.ColorUtilsCompanion;
            if (timeoutFallbackMaybeObserver != null) {
                DisposableHelper.IsEnabledMessage(timeoutFallbackMaybeObserver);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.IsEnabledMessage.onSuccess(t);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.IsEnabledMessage.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.IsEnabledMessage.onComplete();
            }
        }

        public final void ColorUtilsCompanion() {
            if (DisposableHelper.IsEnabledMessage(this)) {
                MaybeSource<? extends T> maybeSource = this.IsEnabledMessageCompanion;
                if (maybeSource == null) {
                    this.IsEnabledMessage.onError(new TimeoutException());
                } else {
                    maybeSource.subscribe(this.ColorUtilsCompanion);
                }
            }
        }
    }

    static final class TimeoutOtherMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<Object> {
        final TimeoutMainMaybeObserver<T, U> IsEnabledMessageCompanion;

        TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver<T, U> timeoutMainMaybeObserver) {
            this.IsEnabledMessageCompanion = timeoutMainMaybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(Object obj) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            TimeoutMainMaybeObserver<T, U> timeoutMainMaybeObserver = this.IsEnabledMessageCompanion;
            if (DisposableHelper.IsEnabledMessage(timeoutMainMaybeObserver)) {
                timeoutMainMaybeObserver.IsEnabledMessage.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }

    static final class TimeoutFallbackMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
        final MaybeObserver<? super T> IsEnabledMessageCompanion;

        TimeoutFallbackMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.IsEnabledMessageCompanion = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessageCompanion.onSuccess(t);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessageCompanion.onComplete();
        }
    }
}
