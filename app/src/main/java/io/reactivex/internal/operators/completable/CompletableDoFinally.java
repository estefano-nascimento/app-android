package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableDoFinally extends Completable {
    final Action ColorUtils;
    final CompletableSource IsEnabledMessageCompanion;

    public CompletableDoFinally(CompletableSource completableSource, Action action) {
        this.IsEnabledMessageCompanion = completableSource;
        this.ColorUtils = action;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.IsEnabledMessageCompanion.subscribe(new DoFinallyObserver(completableObserver, this.ColorUtils));
    }

    static final class DoFinallyObserver extends AtomicInteger implements CompletableObserver, Disposable {
        Disposable ColorUtils;
        final Action FlutterError;
        final CompletableObserver IsEnabledMessageCompanion;

        DoFinallyObserver(CompletableObserver completableObserver, Action action) {
            this.IsEnabledMessageCompanion = completableObserver;
            this.FlutterError = action;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
            if (compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(th2);
                }
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.IsEnabledMessageCompanion.onComplete();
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
        public final void dispose() {
            this.ColorUtils.dispose();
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
            return this.ColorUtils.isDisposed();
        }
    }
}
