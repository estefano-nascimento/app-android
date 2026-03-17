package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeDoFinally<T> extends AbstractMaybeWithUpstream<T, T> {
    final Action FlutterError;

    public MaybeDoFinally(MaybeSource<T> maybeSource, Action action) {
        super(maybeSource);
        this.FlutterError = action;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessage.subscribe(new DoFinallyObserver(maybeObserver, this.FlutterError));
    }

    static final class DoFinallyObserver<T> extends AtomicInteger implements MaybeObserver<T>, Disposable {
        Disposable ColorUtils;
        final Action ColorUtilsCompanion;
        final MaybeObserver<? super T> IsEnabledMessage;

        DoFinallyObserver(MaybeObserver<? super T> maybeObserver, Action action) {
            this.IsEnabledMessage = maybeObserver;
            this.ColorUtilsCompanion = action;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessage.onSuccess(t);
            if (compareAndSet(0, 1)) {
                try {
                    this.ColorUtilsCompanion.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
            if (compareAndSet(0, 1)) {
                try {
                    this.ColorUtilsCompanion.run();
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(th2);
                }
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
            if (compareAndSet(0, 1)) {
                try {
                    this.ColorUtilsCompanion.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.dispose();
            if (compareAndSet(0, 1)) {
                try {
                    this.ColorUtilsCompanion.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }
    }
}
