package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybePeek<T> extends AbstractMaybeWithUpstream<T, T> {
    final Action ColorUtils;
    final Consumer<? super Throwable> ColorUtilsCompanion;
    final Action FlutterError;
    final Action IsEnabledMessageCompanion;
    final Consumer<? super Disposable> ToggleMessage;
    final Consumer<? super T> ToggleMessageCompanion;

    public MaybePeek(MaybeSource<T> maybeSource, Consumer<? super Disposable> consumer, Consumer<? super T> consumer2, Consumer<? super Throwable> consumer3, Action action, Action action2, Action action3) {
        super(maybeSource);
        this.ToggleMessage = consumer;
        this.ToggleMessageCompanion = consumer2;
        this.ColorUtilsCompanion = consumer3;
        this.ColorUtils = action;
        this.FlutterError = action2;
        this.IsEnabledMessageCompanion = action3;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessage.subscribe(new MaybePeekObserver(maybeObserver, this));
    }

    static final class MaybePeekObserver<T> implements MaybeObserver<T>, Disposable {
        final MaybePeek<T> ColorUtilsCompanion;
        Disposable FlutterError;
        final MaybeObserver<? super T> IsEnabledMessage;

        MaybePeekObserver(MaybeObserver<? super T> maybeObserver, MaybePeek<T> maybePeek) {
            this.IsEnabledMessage = maybeObserver;
            this.ColorUtilsCompanion = maybePeek;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            try {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion.run();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
            this.FlutterError.dispose();
            this.FlutterError = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.isDisposed();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                try {
                    this.ColorUtilsCompanion.ToggleMessage.accept(disposable);
                    this.FlutterError = disposable;
                    this.IsEnabledMessage.onSubscribe(this);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    disposable.dispose();
                    this.FlutterError = DisposableHelper.DISPOSED;
                    EmptyDisposable.IsEnabledMessageCompanion(th, this.IsEnabledMessage);
                }
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            if (this.FlutterError == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                this.ColorUtilsCompanion.ToggleMessageCompanion.accept(t);
                this.FlutterError = DisposableHelper.DISPOSED;
                this.IsEnabledMessage.onSuccess(t);
                try {
                    this.ColorUtilsCompanion.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                FlutterError(th2);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            if (this.FlutterError == DisposableHelper.DISPOSED) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                FlutterError(th);
            }
        }

        private void FlutterError(Throwable th) {
            try {
                this.ColorUtilsCompanion.ColorUtilsCompanion.accept(th);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                th = new CompositeException(th, th2);
            }
            this.FlutterError = DisposableHelper.DISPOSED;
            this.IsEnabledMessage.onError(th);
            try {
                this.ColorUtilsCompanion.FlutterError.run();
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                RxJavaPlugins.IsEnabledMessageCompanion(th3);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            if (this.FlutterError == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                this.ColorUtilsCompanion.ColorUtils.run();
                this.FlutterError = DisposableHelper.DISPOSED;
                this.IsEnabledMessage.onComplete();
                try {
                    this.ColorUtilsCompanion.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                FlutterError(th2);
            }
        }
    }
}
