package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletablePeek extends Completable {
    final Action ColorUtils;
    final Action ColorUtilsCompanion;
    final Consumer<? super Disposable> FlutterError;
    final Consumer<? super Throwable> IsEnabledMessage;
    final Action IsEnabledMessageCompanion;
    final Action Messages_gKt;
    final CompletableSource ToggleMessage;

    public CompletablePeek(CompletableSource completableSource, Consumer<? super Disposable> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2, Action action3, Action action4) {
        this.ToggleMessage = completableSource;
        this.FlutterError = consumer;
        this.IsEnabledMessage = consumer2;
        this.IsEnabledMessageCompanion = action;
        this.Messages_gKt = action2;
        this.ColorUtilsCompanion = action3;
        this.ColorUtils = action4;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.ToggleMessage.subscribe(new CompletableObserverImplementation(completableObserver));
    }

    final class CompletableObserverImplementation implements CompletableObserver, Disposable {
        Disposable ColorUtils;
        final CompletableObserver IsEnabledMessageCompanion;

        CompletableObserverImplementation(CompletableObserver completableObserver) {
            this.IsEnabledMessageCompanion = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            try {
                CompletablePeek.this.FlutterError.accept(disposable);
                if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                    this.ColorUtils = disposable;
                    this.IsEnabledMessageCompanion.onSubscribe(this);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                disposable.dispose();
                this.ColorUtils = DisposableHelper.DISPOSED;
                EmptyDisposable.IsEnabledMessageCompanion(th, this.IsEnabledMessageCompanion);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            if (this.ColorUtils == DisposableHelper.DISPOSED) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            try {
                CompletablePeek.this.IsEnabledMessage.accept(th);
                CompletablePeek.this.Messages_gKt.run();
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                th = new CompositeException(th, th2);
            }
            this.IsEnabledMessageCompanion.onError(th);
            try {
                CompletablePeek.this.ColorUtilsCompanion.run();
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                RxJavaPlugins.IsEnabledMessageCompanion(th3);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            if (this.ColorUtils == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                CompletablePeek.this.IsEnabledMessageCompanion.run();
                CompletablePeek.this.Messages_gKt.run();
                this.IsEnabledMessageCompanion.onComplete();
                try {
                    CompletablePeek.this.ColorUtilsCompanion.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.IsEnabledMessageCompanion.onError(th2);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            try {
                CompletablePeek.this.ColorUtils.run();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
            this.ColorUtils.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }
    }
}
