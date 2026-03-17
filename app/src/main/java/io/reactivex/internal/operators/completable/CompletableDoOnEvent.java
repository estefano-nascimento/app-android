package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableDoOnEvent extends Completable {
    final Consumer<? super Throwable> ColorUtilsCompanion;
    final CompletableSource FlutterError;

    public CompletableDoOnEvent(CompletableSource completableSource, Consumer<? super Throwable> consumer) {
        this.FlutterError = completableSource;
        this.ColorUtilsCompanion = consumer;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.FlutterError.subscribe(new DoOnEvent(completableObserver));
    }

    final class DoOnEvent implements CompletableObserver {
        private final CompletableObserver ColorUtils;

        DoOnEvent(CompletableObserver completableObserver) {
            this.ColorUtils = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            try {
                CompletableDoOnEvent.this.ColorUtilsCompanion.accept(null);
                this.ColorUtils.onComplete();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtils.onError(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            try {
                CompletableDoOnEvent.this.ColorUtilsCompanion.accept(th);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                th = new CompositeException(th, th2);
            }
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            this.ColorUtils.onSubscribe(disposable);
        }
    }
}
